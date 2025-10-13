package com.parikshapro.library.providers.google

import android.app.Activity
import android.content.Context
import androidx.credentials.ClearCredentialStateRequest
import androidx.credentials.Credential
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import androidx.credentials.exceptions.ClearCredentialException
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.credentials.exceptions.GetCredentialException
import androidx.credentials.exceptions.CreateCredentialCancellationException
import androidx.credentials.exceptions.GetCredentialCancellationException
import androidx.credentials.exceptions.GetCredentialProviderConfigurationException
import androidx.credentials.exceptions.GetCredentialUnsupportedException
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential.Companion.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.parikshapro.library.R
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton


/**
 * Created by Niraj on 09-09-2025
 */


@Singleton
class GoogleSignInProvider @Inject constructor(
    @ApplicationContext var appContext: Context,
    private val appScope: CoroutineScope
) {
    private var auth: FirebaseAuth? = null

    // [START declare_credential_manager]
    private var credentialManager: CredentialManager? = null
    // [END declare_credential_manager]


    suspend fun launchCredentialManager(context: Activity) : GoogleCredentialSignInResult {
        if (auth == null) {
            auth = Firebase.auth
        }
        if (credentialManager == null) {
            // [START initialize_credential_manager]
            // Initialize Credential Manager
            credentialManager = CredentialManager.create(context.baseContext)
            // [END initialize_credential_manager]

        }

        Timber.d("context.getString(R.string.default_web_client_id): ${context.getString(R.string.default_web_client_id)}")
        // Instantiate a Google sign-in request
        val googleIdOption = GetGoogleIdOption.Builder()
            // Your server's client ID, not your Android client ID.
            .setServerClientId(context.getString(R.string.default_web_client_id))
            // Only show accounts previously used to sign in.
            .setFilterByAuthorizedAccounts(false)
            .setAutoSelectEnabled(false)
            .build()
//
//    // Create the Credential Manager request
        val request = GetCredentialRequest.Builder()
            .addCredentialOption(googleIdOption)
            .build()

        // [END create_credential_manager_request]

        if (credentialManager == null) {
            return GoogleCredentialSignInResult.Error("invalid credential");
        }
//        appScope.launch {
        try {
            // Launch Credential Manager UI
            val result = credentialManager!!.getCredential(
                context = context,
                request = request
            )

            // Extract credential from the result returned by Credential Manager
            return handleSignIn(result.credential)
        } catch (e: GetCredentialException) {

            Timber.e("Couldn't retrieve user's credentials: ${e.localizedMessage}")

            when (e) {
                is GetCredentialCancellationException -> {
                    // ✅ User cancelled the sign-in flow

                    return GoogleCredentialSignInResult.Cancelled;
                }
                is GetCredentialProviderConfigurationException -> {
                    // Provider misconfigured
                    Timber.e("Provider misconfigured")
                }
                is GetCredentialUnsupportedException -> {
                    // API not supported
                    Timber.e("API not supported")
                }
                else -> {
                    // Some other error
                    Timber.e("Some other error")

                }
            }
            return GoogleCredentialSignInResult.Error(e.localizedMessage);
        }
//        }

    }

    private fun handleSignIn(credential: Credential) : GoogleCredentialSignInResult{
        // Check if credential is of type Google ID
        if (credential is CustomCredential && credential.type == TYPE_GOOGLE_ID_TOKEN_CREDENTIAL) {
            Timber.d("Create Google ID Token")
            // Create Google ID Token
            val googleIdTokenCredential = GoogleIdTokenCredential.createFrom(credential.data)
            Timber.d("IdToken:")
            Timber.d(googleIdTokenCredential.idToken)
            if(googleIdTokenCredential.idToken.isNotBlank()){
                return  GoogleCredentialSignInResult.Success(idToken = googleIdTokenCredential.idToken)
            }

            // Sign in to Firebase with using the token
//            firebaseAuthWithGoogle(googleIdTokenCredential.idToken)
        } else {
            Timber.w("Credential is not of type Google ID!")
            return  GoogleCredentialSignInResult.Error(message = "Credential is not of type Google ID!")

        }
        return  GoogleCredentialSignInResult.Error(message = "Something went wrong. Please Try After Sometime!")


    }



    // [START sign_out]
     suspend fun signOut() {
        // Firebase sign out
//        auth.signOut()

        // When a user signs out, clear the current user credential state from all credential providers.
//        lifecycleScope.launch {
        try {
            val clearRequest = ClearCredentialStateRequest()
            credentialManager?.clearCredentialState(clearRequest)
            // TODO updateUI(null)
        } catch (e: ClearCredentialException) {
            Timber.e("Couldn't clear user credentials: ${e.localizedMessage}")
        }
//        }
    }
    // [END sign_out]


}

sealed class GoogleCredentialSignInResult {
    data class Success(val idToken: String) : GoogleCredentialSignInResult()
    object Cancelled : GoogleCredentialSignInResult()
    data class Error(val message: String?) : GoogleCredentialSignInResult()
}