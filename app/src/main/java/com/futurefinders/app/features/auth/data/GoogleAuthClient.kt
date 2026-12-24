package com.futurefinders.app.features.auth.data


import android.app.Activity
import androidx.credentials.CredentialManager
import android.content.Context
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import com.futurefinders.app.R
import com.futurefinders.app.features.auth.domain.User
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential

class GoogleAuthClient(
    private val context: Context
) {
private val credentialManager= CredentialManager.create(context)
    suspend fun getGoogleTokenId(
        activity: Activity
    ): User{
        val googleIdOption= GetGoogleIdOption.Builder()
            .setFilterByAuthorizedAccounts(false)
            .setServerClientId(
                context.getString(R.string.default_web_client_id)
            )
            .setAutoSelectEnabled(false)
            .build()
        val request= GetCredentialRequest.Builder()
            .addCredentialOption(googleIdOption)
            .build()
        val result= credentialManager.getCredential(
            activity,
            request
        )
        val credential=result.credential
        if (credential is CustomCredential && credential.type == GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL){
            val googleCredential =
                GoogleIdTokenCredential.createFrom(
                    credential.data
                )
return User(googleCredential.idToken,
    name = googleCredential.displayName,
    email = googleCredential.email
    )
        }
        throw IllegalStateException(
            "Unexpected credential type received."
        )
    }
}