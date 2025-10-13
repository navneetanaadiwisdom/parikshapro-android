package com.parikshapro.library.domain.parts.auth

import android.app.Activity
import android.content.Intent
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.data.remote.api.parts.auth.AuthApi
import com.parikshapro.library.data.remote.api.parts.auth.dto.ResetPasswordDto
import com.parikshapro.library.data.remote.api.parts.auth.dto.UserSignupDto
import com.parikshapro.library.data.remote.base.ApiResult

import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.providers.google.GoogleCredentialSignInResult
import com.parikshapro.library.providers.google.GoogleSignInLegacy
import com.parikshapro.library.providers.google.GoogleSignInProvider
import com.parikshapro.library.types.tenants.TenantRM
import com.parikshapro.library.types.users.AuthGoogleUserRM
import com.parikshapro.library.types.users.AuthUserRM
import kotlinx.coroutines.flow.first
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton

/**
 *Created by Niraj on 9/06/2025
 */
@Singleton
class AuthRepository @Inject constructor(
    private val authApi: AuthApi,
    private val mPreferenceStorage: PreferenceStorage,

    private var googleSignInProvider: GoogleSignInProvider,
    private var googleSignInLegacy: GoogleSignInLegacy

    ) {

    var mTenant: TenantRM? = null
        private set


    var mUser: AuthUserRM? = null
        private set


    var mSignupDto: UserSignupDto? = null
        private set

    suspend fun validateTenant(tenantId: String): DomainResult<TenantRM> {

        val apiResult = authApi.validateTenant(
            tenantId
        )
        if (apiResult is ApiResult.Success) {
            Timber.d("apiResult.data: ${apiResult.data} ${apiResult.headers}")

            mPreferenceStorage.setTenantId(apiResult.data.tenantId)
            mTenant = apiResult.data

            return DomainResult.Success(apiResult.data)
        } else if (apiResult is ApiResult.Exception) {
            apiResult.throwable.printStackTrace()
        } else if (apiResult is ApiResult.Message) {
            return DomainResult.Failure(Throwable("${apiResult.message}"))
        }

        return DomainResult.Failure(Throwable("Something went wrong. Please Try After Sometime!"))

    }


    suspend fun createTenant(tenantId: String): DomainResult<TenantRM> {

        val apiResult = authApi.createTenant(
            tenantId
        )
        if (apiResult is ApiResult.Success) {
            Timber.d("apiResult.data: ${apiResult.data} ${apiResult.headers}")

            mPreferenceStorage.setTenantId(apiResult.data.tenantId)
            mTenant = apiResult.data

            return DomainResult.Success(apiResult.data)
        } else if (apiResult is ApiResult.Exception) {
            apiResult.throwable.printStackTrace()
        } else if (apiResult is ApiResult.Message) {
            return DomainResult.Failure(Throwable("${apiResult.message}"))
        }

        return DomainResult.Failure(Throwable("Something went wrong. Please Try After Sometime!"))

    }

    suspend fun login(username: String,
                      password: String,
                      signInType: Int = DataConstants.Authorization.SIGN_IN_TYPE_DEFAULT): DomainResult<AuthUserRM> {

        val apiResult = authApi.login(
            username, password
        )
        if (apiResult is ApiResult.Success) {
            Timber.d("apiResult.data: ${apiResult.data} ${apiResult.headers}")

//            mPreferenceStorage.setTenantId(apiResult.data.tenantId)
            mPreferenceStorage.setUserId(apiResult.data.id)
            mPreferenceStorage.setUserDetailId(apiResult.data.userDetailId)
            mPreferenceStorage.setUsername(apiResult.data.username)
            mPreferenceStorage.setPassword(password)
            mPreferenceStorage.setSignInType(signInType)

            var authToken =
                apiResult.headers?.firstOrNull { e -> e.first == DataConstants.Authorization.HEADER_X_AUTH_TOKEN }?.second

            if (authToken?.isNotBlank() == true) {
                mPreferenceStorage.setAccessToken(accessToken = authToken)
                Timber.d("login: ${authToken}")
            }
            mUser = apiResult.data
            mSignupDto = null

            return DomainResult.Success(apiResult.data)
        } else if (apiResult is ApiResult.Exception) {
            apiResult.throwable.printStackTrace()
        } else if (apiResult is ApiResult.Message) {
            return DomainResult.Failure(Throwable("${apiResult.message}"))
        }

        return DomainResult.Failure(Throwable("Something went wrong. Please Try After Sometime!"))

    }

    suspend fun googleLogin(idToken: String): DomainResult<AuthGoogleUserRM> {

        val apiResult = authApi.googleLogin(
            idToken
        )
        if (apiResult is ApiResult.Success) {
            Timber.d("apiResult.data: ${apiResult.data} ${apiResult.headers}")

//            mPreferenceStorage.setTenantId(apiResult.data.tenantId)


            return DomainResult.Success(apiResult.data)
        } else if (apiResult is ApiResult.Exception) {
            apiResult.throwable.printStackTrace()
        } else if (apiResult is ApiResult.Message) {
            return DomainResult.Failure(Throwable("${apiResult.message}"))
        }

        return DomainResult.Failure(Throwable("Something went wrong. Please Try After Sometime!"))

    }

    suspend fun signup(reqDto: UserSignupDto): DomainResult<Boolean> {

        val apiResult = authApi.signup(
            reqDto
        )
        when (apiResult) {
            is ApiResult.Success -> {
                Timber.d("apiResult.data: ${apiResult.data} ${apiResult.headers}")

                //            mPreferenceStorage.setTenantId(apiResult.data.tenantId)
                mSignupDto = reqDto


                return DomainResult.Success(apiResult.data)
            }

            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
            }

            is ApiResult.Message -> {
                return DomainResult.Failure(Throwable("${apiResult.message}"))
            }
        }

        return DomainResult.Failure(Throwable("Something went wrong. Please Try After Sometime!"))

    }



     suspend fun  signupResendCode(username: String): DomainResult<Boolean> {

        val apiResult = authApi.signupResendCode(username)
        when (apiResult) {
            is ApiResult.Success -> {
//                Timber.d("apiResult.data: ${apiResult.data} ${apiResult.headers}")
                 return DomainResult.Success(apiResult.data)
            }

            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
            }

            is ApiResult.Message -> {
                return DomainResult.Failure(Throwable("${apiResult.message}"))
            }
        }

        return DomainResult.Failure(Throwable("Something went wrong. Please Try After Sometime!"))

    }

    private suspend fun signupUserActivate(otpCode: String): DomainResult<Boolean> {

        val apiResult = authApi.userActivate(
            otpCode
        )
        when (apiResult) {
            is ApiResult.Success -> {
                Timber.d("apiResult.data: ${apiResult.data} ${apiResult.headers}")

                //            mPreferenceStorage.setTenantId(apiResult.data.tenantId)


                return DomainResult.Success(apiResult.data)
            }

            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
            }

            is ApiResult.Message -> {
                return DomainResult.Failure(Throwable("${apiResult.message}"))
            }
        }

        return DomainResult.Failure(Throwable("Something went wrong. Please Try After Sometime!"))

    }


    suspend fun signupUserActivateAndLogin(otpCode: String): DomainResult<AuthUserRM> {

        val activateResult = signupUserActivate(otpCode)

//        if(activateResult is DomainResult.Success && )

        if (activateResult is DomainResult.Failure) {
            return DomainResult.Failure(
                activateResult.throwable
            )
        }

        if(activateResult is DomainResult.Success  && !activateResult.value){
            return DomainResult.Failure(Throwable("Code not verified"))
        }

        val signupDto = mSignupDto
        if(signupDto==null || signupDto.username==null || signupDto.password == null){
            return DomainResult.Failure(Throwable("unable to login"))
        }

        return login(username = signupDto.username, password = signupDto.password)

//        return DomainResult.Failure(Throwable("Something went wrong. Please Try After Sometime!"))

    }


    suspend fun forgotPassword(username: String): DomainResult<Boolean> {

        val apiResult = authApi.forgotPassword(username

        )
        when (apiResult) {
            is ApiResult.Success -> {
//                Timber.d("apiResult.data: ${apiResult.data} ${apiResult.headers}")

                //            mPreferenceStorage.setTenantId(apiResult.data.tenantId)

//                return login(username = reqDto.username, password = reqDto.password)
                return DomainResult.Success(apiResult.data)
            }

            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
            }

            is ApiResult.Message -> {
                return DomainResult.Failure(Throwable("${apiResult.message}"))
            }
        }

        return DomainResult.Failure(Throwable("Something went wrong. Please Try After Sometime!"))

    }

    suspend fun forgotPasswordResendCode(username: String): DomainResult<Boolean> {

        val apiResult = authApi.forgotPasswordResendCode(username

        )
        when (apiResult) {
            is ApiResult.Success -> {
//                Timber.d("apiResult.data: ${apiResult.data} ${apiResult.headers}")

                //            mPreferenceStorage.setTenantId(apiResult.data.tenantId)

//                return login(username = reqDto.username, password = reqDto.password)
                return DomainResult.Success(apiResult.data)
            }

            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
            }

            is ApiResult.Message -> {
                return DomainResult.Failure(Throwable("${apiResult.message}"))
            }
        }

        return DomainResult.Failure(Throwable("Something went wrong. Please Try After Sometime!"))

    }


    suspend fun resetPassword(reqDto: ResetPasswordDto): DomainResult<AuthUserRM> {

        val apiResult = authApi.resetPassword(
            reqDto
        )
        when (apiResult) {
            is ApiResult.Success -> {
                Timber.d("apiResult.data: ${apiResult.data} ${apiResult.headers}")

                //            mPreferenceStorage.setTenantId(apiResult.data.tenantId)

                return login(username = reqDto.username, password = reqDto.password)
//                return DomainResult.Success(apiResult.data)
            }

            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
            }

            is ApiResult.Message -> {
                return DomainResult.Failure(Throwable("${apiResult.message}"))
            }
        }

        return DomainResult.Failure(Throwable("Something went wrong. Please Try After Sometime!"))

    }

    /* **************************************************************************************
     *                                         google
     */

    fun getGoogleLegacySignInIntent() = googleSignInLegacy.getSignInIntent()


    suspend fun handleGoogleLegacySignInResult(data: Intent?): String? {
        val idToken = googleSignInLegacy.handleSignInResult(data)
        if (!idToken.isNullOrEmpty()) {
            // send to server
            Timber.d("Signed in!")
//            loginWithGoogleIdToken(
//                idToken,
//                signInType = DataConstants.Authorization.SIGN_IN_TYPE_GOOGLE_LEGACY
//            )
            return idToken
//            uiState = uiState.copy(message = "Signed in!")
        } else {
            Timber.d("Google sign-in failed")
//            uiState = uiState.copy(error = "Google sign-in failed")

        }

        return null
    }

    suspend fun launchGoogleCredentialManager(context: Activity): GoogleCredentialSignInResult {
//        viewModelScope.launch {
        return googleSignInProvider.launchCredentialManager(context)
//        }

    }


    suspend fun hasAccount(
    ): Boolean {
        val accessToken = mPreferenceStorage.accessToken.first()
        val password = mPreferenceStorage.password.first()


//        Timber.d("hasAccount refreshToken: $refreshToken")
        return accessToken != null && password != null


    }

    suspend fun logout(
    ): Boolean {
//        box.removeAllObjects()
        val signInType = mPreferenceStorage.signInType.first()
        if(signInType == DataConstants.Authorization.SIGN_IN_TYPE_GOOGLE_LEGACY){
            Timber.d("#logout -- legacy")
            googleSignInLegacy.signOut()
        } else if(signInType == DataConstants.Authorization.SIGN_IN_TYPE_GOOGLE_CREDENTIAL){
            googleSignInProvider.signOut()
        }
        mPreferenceStorage.clearAll()
//        App.instance?.storage?.clearPreferences()

        mTenant = null
        mUser = null
        return true

    }

    suspend fun getTenantId(
    ): String? {
        val tenantId = mPreferenceStorage.tenantId.first()


//        Timber.d("hasAccount refreshToken: $refreshToken")
        return tenantId


    }


//    suspend fun createTenant(tenantId: String) = withContext(Dispatchers.IO) {
//        return@withContext handleApiForHeaders(
//            headerKeys = listOf(
//                DataConstants.Authorization.HEADER_X_LIBRARY_TENANT
//            )
//        ) { apiPoint.createTenant(tenantId) }
//    }
//
//    suspend fun login(username: String, password: String) = withContext(Dispatchers.IO) {
//        return@withContext handleApiForHeaders(
//            headerKeys = listOf(
//                DataConstants.Authorization.HEADER_X_AUTH_TOKEN,
//                DataConstants.Authorization.HEADER_X_LIBRARY_TENANT
//            )
//        ) { apiPoint.login(username, password) }
//    }
//
//    suspend fun signup(body: UserSignupDto) = withContext(Dispatchers.IO) {
//        return@withContext handleApi { apiPoint.signup(body) }
//    }
//
//    suspend fun userActivate(code: String) = withContext(Dispatchers.IO) {
//        return@withContext handleApi { apiPoint.userActivate(code) }
//    }
//
//
//    suspend fun hasAccount(
//    ): Boolean
//
//    suspend fun logout(
//    ): Boolean
}