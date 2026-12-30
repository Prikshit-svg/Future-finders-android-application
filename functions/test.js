// Run while the emulators are running: node test.js
// Touches the emulators only, never your real project.
process.env.FIREBASE_AUTH_EMULATOR_HOST = "127.0.0.1:9099";
process.env.FIRESTORE_EMULATOR_HOST = "127.0.0.1:8080";

const { initializeApp } = require("firebase-admin/app");
const { getAuth } = require("firebase-admin/auth");
const { getFirestore } = require("firebase-admin/firestore");

const PROJECT = "future-finders-app-1fa15";
const PASSWORD = "Test@12345";
const URL_FN = `http://127.0.0.1:5001/${PROJECT}/asia-south1/createFacultyAccount`;

initializeApp({ projectId: PROJECT });

async function seed(email, role) {
  let user;
  try {
    user = await getAuth().getUserByEmail(email);
  } catch {
    user = await getAuth().createUser({ email, password: PASSWORD, emailVerified: true });
  }
  if (role) await getAuth().setCustomUserClaims(user.uid, { role });
  await getFirestore().doc(`users/${user.uid}`)
    .set({ uid: user.uid, email, role: role || "student", isActive: true });
}

async function signIn(email) {
  const res = await fetch(
    "http://127.0.0.1:9099/identitytoolkit.googleapis.com/v1/accounts:signInWithPassword?key=fake",
    {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ email, password: PASSWORD, returnSecureToken: true }),
    });
  return (await res.json()).idToken;
}

async function call(label, expected, token, data) {
  const headers = { "Content-Type": "application/json" };
  if (token) headers.Authorization = `Bearer ${token}`;
  const res = await fetch(URL_FN, { method: "POST", headers, body: JSON.stringify({ data }) });
  console.log(`${res.status === expected ? "PASS" : "FAIL"} ${label} (got ${res.status})`);
}

async function main() {
  await seed("admin@test.com", "admin");
  await seed("student@test.com");
  const admin = await signIn("admin@test.com");
  const student = await signIn("student@test.com");
  const data = { email: `f${Date.now()}@test.com`, name: "Test Faculty", department: "CSE" };

  await call("signed out is rejected", 401, null, data);
  await call("student is rejected", 403, student, data);
  await call("admin creates faculty", 200, admin, data);
  await call("duplicate is rejected", 409, admin, data);
  await call("bad input is rejected", 400, admin, { email: "x" });
}

main().catch((e) => { console.error(e); process.exit(1); });
