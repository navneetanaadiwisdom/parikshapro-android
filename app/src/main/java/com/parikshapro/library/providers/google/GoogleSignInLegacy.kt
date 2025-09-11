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
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInAccount
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.api.ApiException
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential.Companion.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.parikshapro.library.R
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton


/**
 * Created by Niraj on 09-09-2025
 */


@Singleton
class GoogleSignInLegacy  @Inject constructor(
    @ApplicationContext var appContext: Context,
    private val appScope: CoroutineScope
)  {
    private val googleSignInClient: GoogleSignInClient by lazy {
        val webClientId = appContext.getString(
            com.parikshapro.library.R.string.default_web_client_id
        )

        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestEmail()
            .requestIdToken(webClientId) // request Google ID token
            .build()

        GoogleSignIn.getClient(appContext, gso)
    }

    /**
     * Get sign-in intent. Launch it from ActivityResultLauncher in Compose/UI layer.
     */
    fun getSignInIntent() = googleSignInClient.signInIntent

    /**
     * Handle the result from the Google sign-in flow.
     * Returns the ID token string (or null if failure).
     */
    suspend fun handleSignInResult(data: android.content.Intent?): String? {
        val task = GoogleSignIn.getSignedInAccountFromIntent(data)
        return try {
            val account = task.getResult(ApiException::class.java)
            val idToken = account?.idToken
            Timber.d("Google ID Token: $idToken")
            idToken
        } catch (e: ApiException) {
            Timber.e(e, "Google sign-in failed: ${e.statusCode}")
            null
        }
    }



    suspend fun silentSignIn(): String? = withContext(Dispatchers.IO) {
        try {
            // Fast path: last signed in account (no network)
            val lastAccount: GoogleSignInAccount? = GoogleSignIn.getLastSignedInAccount(appContext)
            if (lastAccount != null) {
                Timber.d("Silent sign-in (fast) found account, idToken=${lastAccount.idToken}")
                // If idToken is null here, you may need to call silentSignIn() to request fresh token.
                if (!lastAccount.idToken.isNullOrEmpty()) return@withContext lastAccount.idToken
            }

            // Slow path: request silentSignIn task (may perform network)
            val silentTask = googleSignInClient.silentSignIn()
            val account = try {
                silentTask.await() // suspends until completed or throws
            } catch (e: Exception) {
                Timber.w(e, "silentSignIn task failed")
                null
            }

            if (account != null) {
                Timber.d("Silent sign-in (slow) succeeded, idToken=${account.idToken}")
                return@withContext account.idToken
            }

            // nothing available
            Timber.d("Silent sign-in: no account/token available")
            null
        } catch (e: Exception) {
            Timber.e(e, "silentSignIn exception")
            null
        }
    }


    /**
     * Sign out the currently signed-in user.
     */
    fun signOut() {
        appScope.launch(Dispatchers.IO) {
            try {
                googleSignInClient.signOut().await()      // clears last signed in account
                googleSignInClient.revokeAccess().await() // removes granted consent; forces chooser

//                googleSignInClient.signOut().await()
                Timber.d("Signed out from Google")
            } catch (e: Exception) {
                Timber.e(e, "Google sign out failed")
            }
        }
    }


}