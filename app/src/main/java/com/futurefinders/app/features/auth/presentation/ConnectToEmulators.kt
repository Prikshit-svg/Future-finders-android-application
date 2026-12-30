package com.futurefinders.app.features.auth.presentation

import android.content.Context
import android.content.pm.ApplicationInfo
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.functions.FirebaseFunctions

private  const val USE_Emulators=false
fun connectToEmulators(context: Context){
    val debuggable=context.applicationInfo.flags and ApplicationInfo.FLAG_DEBUGGABLE!=0
if (!USE_Emulators||!debuggable) return
    val host = "127.0.0.1"
    FirebaseAuth.getInstance().useEmulator(host, 9099)
    FirebaseFirestore.getInstance().useEmulator(host, 8080)
    FirebaseFunctions.getInstance("asia-south1").useEmulator(host, 5001)
}