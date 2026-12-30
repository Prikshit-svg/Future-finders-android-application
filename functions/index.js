const crypto = require("node:crypto");
const { onCall, HttpsError } = require("firebase-functions/v2/https");
const { initializeApp } = require("firebase-admin/app");
const { getAuth } = require("firebase-admin/auth");
const { getFirestore, FieldValue } = require("firebase-admin/firestore");

initializeApp();

// The real admin check. Hiding buttons in the app is not security.
async function requireActiveAdmin(auth) {
  if (!auth) {
    throw new HttpsError("unauthenticated", "Please sign in.");
  }
  if (auth.token.role !== "admin") {
    throw new HttpsError("permission-denied", "Admins only.");
  }
  const profile = await getFirestore().doc(`users/${auth.uid}`).get();
  if (profile.get("isActive") !== true) {
    throw new HttpsError("permission-denied", "Admin account is inactive.");
  }
}

function requiredText(value, label) {
  const text = typeof value === "string" ? value.trim() : "";
  if (!text || text.length > 100) {
    throw new HttpsError("invalid-argument", `Enter a valid ${label}.`);
  }
  return text;
}

exports.createFacultyAccount = onCall({ region: "asia-south1" }, async (request) => {
  await requireActiveAdmin(request.auth);

  const data = request.data || {};
  const email = requiredText(data.email, "email").toLowerCase();
  const name = requiredText(data.name, "name");
  const department = requiredText(data.department, "department");
  if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email)) {
    throw new HttpsError("invalid-argument", "Enter a valid email.");
  }

  let user;
  try {
    user = await getAuth().createUser({
      email,
      displayName: name,
      // Nobody ever sees this. Faculty set their own through the reset email.
      password: crypto.randomBytes(24).toString("base64url"),
    });
  } catch (e) {
    if (e.code === "auth/email-already-exists") {
      throw new HttpsError("already-exists", "This email already has an account.");
    }
    throw e;
  }

  try {
    await getAuth().setCustomUserClaims(user.uid, { role: "faculty" });

    const db = getFirestore();
    const createdAt = FieldValue.serverTimestamp();
    const batch = db.batch();
    batch.set(db.doc(`users/${user.uid}`), {
      uid: user.uid, email, role: "faculty", isActive: true, createdAt,
    });
    batch.set(db.doc(`faculty/${user.uid}`), {
      name, department, createdBy: request.auth.uid, createdAt,
    });
    batch.set(db.collection("adminLogs").doc(), {
      adminUid: request.auth.uid, action: "createFaculty", targetUid: user.uid, createdAt,
    });
    await batch.commit();
  } catch (e) {
    // Don't leave a half-created account that blocks a retry.
    await getAuth().deleteUser(user.uid);
    throw e;
  }

  return { uid: user.uid };
});
exports.assignCourse = onCall({ region: "asia-south1" }, async (request) => {
  await requireActiveAdmin(request.auth);

  const data = request.data || {};
  const email = requiredText(data.email, "email").toLowerCase();
  const course = requiredText(data.course, "course").toLowerCase();

  const db = getFirestore();
  const user = await getAuth().getUserByEmail(email).catch(() => null);
  const facultyRef = user && db.doc(`faculty/${user.uid}`);
  if (!facultyRef || !(await facultyRef.get()).exists) {
    throw new HttpsError("not-found", "No faculty member has this email.");
  }

  const batch = db.batch();
  batch.update(facultyRef, { assignedCourse: FieldValue.arrayUnion(course) });
  batch.set(db.collection("adminLogs").doc(), {
    adminUid: request.auth.uid,
    action: "assignCourse",
    targetUid: user.uid,
    course,
    createdAt: FieldValue.serverTimestamp(),
  });
  await batch.commit();
  return { uid: user.uid };
});
