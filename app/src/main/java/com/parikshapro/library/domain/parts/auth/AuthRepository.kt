package com.parikshapro.library.domain.parts.auth

import android.app.Activity
import android.content.Intent
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.data.remote.api.internal.ApiMethodRequestCache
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
    private val apiMethodRequestCache: ApiMethodRequestCache,

    private var googleSignInProvider: GoogleSignInProvider,
    private var googleSignInLegacy: GoogleSignInLegacy

) {

    var mTenant: TenantRM? = null
        private set


//    var mUser: AuthUserRM? = null
//        private set


    var mSignupDto: UserSignupDto? = null
        private set


    suspend fun switchRole(role: String) {

        Timber.d("AuthRepository: switchRole: ${role}")
        mPreferenceStorage.setCurrentActiveRole(role)
        clearSharedRequestMarks()

    }

    private fun clearSharedRequestMarks() {
        apiMethodRequestCache.clear()
        Timber.d("Cleared shared API credential marks")
    }


    suspend fun validateTenant(tenantId: String): DomainResult<TenantRM> {

        val apiResult = authApi.validateTenant(
            tenantId
        )
        if (apiResult is ApiResult.Success) {
            Timber.d("apiResult.data: ${apiResult.data} ${apiResult.headers}")

            mPreferenceStorage.ownerSetTenantId(apiResult.data.tenantId)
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

            mPreferenceStorage.ownerSetTenantId(apiResult.data.tenantId)
            mTenant = apiResult.data

            return DomainResult.Success(apiResult.data)
        } else if (apiResult is ApiResult.Exception) {
            apiResult.throwable.printStackTrace()
        } else if (apiResult is ApiResult.Message) {
            return DomainResult.Failure(Throwable("${apiResult.message}"))
        }

        return DomainResult.Failure(Throwable("Something went wrong. Please Try After Sometime!"))

    }

    suspend fun login(
        username: String,
        password: String,
        signInType: Int = DataConstants.Authorization.SIGN_IN_TYPE_DEFAULT,
        role: String = DataConstants.Auth.DEFAULT_ROLE
    ): DomainResult<AuthUserRM> {
        Timber.d("AuthRepository login: ${role} ")

        if (role != DataConstants.Auth.ROLE_LIBRARY) {
            clearSharedRequestMarks()
        }

        val apiResult = if (role == DataConstants.Auth.ROLE_LIBRARY) authApi.loginOwner(
            username, password
        ) else authApi.loginStudent(
            username, password
        )
        if (apiResult is ApiResult.Success) {
            Timber.d("apiResult.data: ${apiResult.data} ${apiResult.headers}")

            if (role == DataConstants.Auth.ROLE_LIBRARY) {

                mPreferenceStorage.ownerSetUserId(apiResult.data.id)
                mPreferenceStorage.ownerSetUserDetailId(apiResult.data.userDetailId)
                mPreferenceStorage.ownerSetUsername(apiResult.data.username)
                mPreferenceStorage.ownerSetPassword(password)
                mPreferenceStorage.ownerSetSignInType(signInType)
                mPreferenceStorage.setCurrentActiveRole(DataConstants.Auth.ROLE_LIBRARY)

                val authToken =
                    apiResult.headers?.firstOrNull { e -> e.first == DataConstants.Authorization.HEADER_X_AUTH_TOKEN }?.second

                if (authToken?.isNotBlank() == true) {
                    mPreferenceStorage.ownerSetAccessToken(accessToken = authToken)
                    Timber.d("login: ${authToken}")
                }
            } else {

                mPreferenceStorage.studentSetUserId(apiResult.data.id)
                mPreferenceStorage.studentSetUserDetailId(apiResult.data.userDetailId)
                mPreferenceStorage.studentSetUsername(apiResult.data.username)
                mPreferenceStorage.studentSetEmailId(apiResult.data.emailId)
                mPreferenceStorage.studentSetPassword(password)
                mPreferenceStorage.studentSetSignInType(signInType)
                mPreferenceStorage.setCurrentActiveRole(DataConstants.Auth.ROLE_STUDENT)

                val authToken =
                    apiResult.headers?.firstOrNull { e -> e.first == DataConstants.Authorization.HEADER_X_AUTH_TOKEN }?.second

                if (authToken?.isNotBlank() == true) {
                    mPreferenceStorage.studentSetAccessToken(accessToken = authToken)
                    Timber.d("login: ${authToken}")
                }

            }
//            mUser = apiResult.data
            mSignupDto = null

            return DomainResult.Success(apiResult.data)
        } else if (apiResult is ApiResult.Exception) {
            apiResult.throwable.printStackTrace()
        } else if (apiResult is ApiResult.Message) {
            return DomainResult.Failure(Throwable("${apiResult.message}"))
        }

        return DomainResult.Failure(Throwable("Something went wrong. Please Try After Sometime!"))

    }

    suspend fun googleLogin(
        idToken: String,
        role: String = DataConstants.Auth.DEFAULT_ROLE
    ): DomainResult<AuthGoogleUserRM> {

        if (role == DataConstants.Auth.ROLE_STUDENT) {
            clearSharedRequestMarks()
        }

        val apiResult = authApi.googleLogin(
            idToken,
            if (role == DataConstants.Auth.ROLE_STUDENT) role else if(role == DataConstants.Auth.ROLE_LIBRARY) role else null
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

    suspend fun signup(
        reqDto: UserSignupDto,
        role: String = DataConstants.Auth.DEFAULT_ROLE
    ): DomainResult<Boolean> {
        Timber.d("AuthRepository signup: $role")

        val apiResult = if (role == DataConstants.Auth.ROLE_LIBRARY) {
            authApi.signupOwner(reqDto)
        } else {
            authApi.signupStudent(reqDto)
        }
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


    suspend fun signupResendCode(
        username: String,
        role: String = DataConstants.Auth.DEFAULT_ROLE
    ): DomainResult<Boolean> {
        Timber.d("AuthRepository signupResendCode: $role")

        val apiResult = if (role == DataConstants.Auth.ROLE_LIBRARY) {
            authApi.signupResendCodeOwner(username)
        } else {
            authApi.signupResendCodeStudent(username)
        }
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

    private suspend fun signupUserActivate(
        otpCode: String,
        role: String = DataConstants.Auth.DEFAULT_ROLE
    ): DomainResult<Boolean> {
        Timber.d("AuthRepository signupUserActivate: $role")

        val apiResult = if (role == DataConstants.Auth.ROLE_LIBRARY) {
            authApi.userActivateOwner(otpCode)
        } else {
            authApi.userActivateStudent(otpCode)
        }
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


    suspend fun signupUserActivateAndLogin(
        otpCode: String,
        role: String = DataConstants.Auth.DEFAULT_ROLE
    ): DomainResult<AuthUserRM> {
        val targetRole = if (role.isNotBlank()) role else (mSignupDto?.role ?: DataConstants.Auth.DEFAULT_ROLE)

        val activateResult = signupUserActivate(otpCode, targetRole)

//        if(activateResult is DomainResult.Success && )

        if (activateResult is DomainResult.Failure) {
            return DomainResult.Failure(
                activateResult.throwable
            )
        }

        if (activateResult is DomainResult.Success && !activateResult.value) {
            return DomainResult.Failure(Throwable("Code not verified"))
        }

        val signupDto = mSignupDto
        if (signupDto == null || signupDto.username == null || signupDto.password == null) {
            return DomainResult.Failure(Throwable("unable to login"))
        }

        Timber.d("signupUserActivateAndLogin .data: ${role} ${targetRole}")

        return login(username = signupDto.username, password = signupDto.password, role = targetRole)

//        return DomainResult.Failure(Throwable("Something went wrong. Please Try After Sometime!"))

    }


    suspend fun forgotPassword(username: String): DomainResult<Boolean> {

        val apiResult = authApi.forgotPassword(
            username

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

        val apiResult = authApi.forgotPasswordResendCode(
            username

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

    suspend fun forgotPasswordStudent(username: String): DomainResult<Boolean> {
        val apiResult = authApi.forgotPasswordStudent(username)
        when (apiResult) {
            is ApiResult.Success -> {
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

    suspend fun forgotPasswordResendCodeStudent(username: String): DomainResult<Boolean> {
        val apiResult = authApi.forgotPasswordResendCodeStudent(username)
        when (apiResult) {
            is ApiResult.Success -> {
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

    suspend fun resetPasswordStudent(reqDto: ResetPasswordDto): DomainResult<AuthUserRM> {
        val apiResult = authApi.resetPasswordStudent(reqDto)
        when (apiResult) {
            is ApiResult.Success -> {
                Timber.d("apiResult.data: ${apiResult.data} ${apiResult.headers}")
                return login(
                    username = reqDto.username,
                    password = reqDto.password,
                    role = DataConstants.Auth.ROLE_STUDENT
                )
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
        return googleSignInProvider.launchCredentialManager(context)

    }


    suspend fun hasOwnerAccount(
    ): Boolean {
        val accessToken = mPreferenceStorage.ownerAccessToken.first()
        val password = mPreferenceStorage.ownerPassword.first()

        Timber.d("hasOwnerAccount accessToken: $accessToken")
        return accessToken != null && password != null
    }

    suspend fun hasStudentAccount(
    ): Boolean {
        val accessToken = mPreferenceStorage.studentAccessToken.first()
        val password = mPreferenceStorage.studentPassword.first()

//        Timber.d("hasAccount refreshToken: $refreshToken")
        return accessToken != null && password != null
    }

    suspend fun getStudentUsername(): String? {
        return mPreferenceStorage.studentUsername.first()
    }

    suspend fun logout(
        role: String? = null
    ): Boolean {
//        box.removeAllObjects()

        val roleLocal = role ?: mPreferenceStorage.currentActiveRole.first();
        Timber.d("logout roleLocal: ${roleLocal} ")

        if (roleLocal == DataConstants.Auth.ROLE_STUDENT) {
            mPreferenceStorage.clearStudent()

            Timber.d("#logout -- ROLE_STUDENT")

        } else if (roleLocal == DataConstants.Auth.ROLE_LIBRARY) {
            mPreferenceStorage.clearOwner()
            Timber.d("#logout -- ROLE_LIBRARY")
            mTenant = null
        } else {
            Timber.d("#logout -- ROLE_LIBRARY, ROLE_STUDENT")
            mPreferenceStorage.clearAll()
            val signInType = mPreferenceStorage.ownerSignInType.first()
            if (signInType == DataConstants.Authorization.SIGN_IN_TYPE_GOOGLE_LEGACY) {
                Timber.d("#logout -- legacy")
                googleSignInLegacy.signOut()
            } else if (signInType == DataConstants.Authorization.SIGN_IN_TYPE_GOOGLE_CREDENTIAL) {
                googleSignInProvider.signOut()
            }
        }



//        val signInType = mPreferenceStorage.ownerSignInType.first()
//        if (signInType == DataConstants.Authorization.SIGN_IN_TYPE_GOOGLE_LEGACY) {
//            Timber.d("#logout -- legacy")
//            googleSignInLegacy.signOut()
//        } else if (signInType == DataConstants.Authorization.SIGN_IN_TYPE_GOOGLE_CREDENTIAL) {
//            googleSignInProvider.signOut()
//        }
//        App.instance?.storage?.clearPreferences()


//        mUser = null
        return true

    }

    suspend fun getTenantId(
    ): String? {
        val tenantId = mPreferenceStorage.ownerTenantId.first()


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