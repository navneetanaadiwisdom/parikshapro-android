package com.parikshapro.library.data.remote.api.parts.auth

import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.DataConstants.Auth.ROLE_STUDENT
import com.parikshapro.library.data.remote.api.parts.auth.dto.ResetPasswordDto
import com.parikshapro.library.data.remote.api.parts.auth.dto.TenantCreateDto
import com.parikshapro.library.data.remote.api.parts.auth.dto.UserGoogleLoginDto
import com.parikshapro.library.data.remote.api.parts.auth.dto.UserSignupDto
import com.parikshapro.library.data.remote.base.handleApi
import com.parikshapro.library.data.remote.base.handleApiForHeaders
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

/**
 * Created by Niraj on 9/06/2025
 */
class AuthApi @Inject constructor(
    val apiPoint: AuthApiPoint

) {


    suspend fun validateTenant(tenantId: String) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.validateTenant(tenantId) }

//        headerKeys = listOf(
//                DataConstants.Authorization.HEADER_X_LIBRARY_TENANT
//            )
    }

    suspend fun createTenant(tenantId: String) = withContext(Dispatchers.IO) {
        return@withContext handleApiForHeaders(
            headerKeys = listOf(
                DataConstants.Authorization.HEADER_X_LIBRARY_TENANT
            )
        ) { apiPoint.createTenant(TenantCreateDto(tenantId)) }
    }

    suspend fun googleLogin(idToken: String, role: String?) = withContext(Dispatchers.IO) {
        return@withContext handleApi{
            if(role == ROLE_STUDENT){

                apiPoint.googleLoginByStudent(UserGoogleLoginDto(idToken = idToken, role))
            }else {

                apiPoint.googleLoginByTenant(UserGoogleLoginDto(idToken = idToken, role))
            } }
    }

    suspend fun loginOwner(username: String, password: String) = withContext(Dispatchers.IO) {
        return@withContext handleApiForHeaders(
            headerKeys = listOf(
                DataConstants.Authorization.HEADER_X_AUTH_TOKEN,
                DataConstants.Authorization.HEADER_X_LIBRARY_TENANT
            )
        ) { apiPoint.loginOwner(username, password) }
    }

    suspend fun loginStudent(username: String, password: String) = withContext(Dispatchers.IO) {
        return@withContext handleApiForHeaders(
            headerKeys = listOf(
                DataConstants.Authorization.HEADER_X_AUTH_TOKEN
            )
        ) { apiPoint.loginStudent(username, password) }
    }

    suspend fun signupOwner(body: UserSignupDto) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.signupOwner(body) }
    }

    suspend fun signupStudent(body: UserSignupDto) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.signupStudent(body) }
    }

    suspend fun signupResendCodeOwner(username: String) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.signupResendCodeOwner(username) }
    }

    suspend fun signupResendCodeStudent(username: String) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.signupResendCodeStudent(username) }
    }

    suspend fun userActivateOwner(code: String) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.userActivateOwner(code) }
    }

    suspend fun userActivateStudent(code: String) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.userActivateStudent(code) }
    }

    suspend fun forgotPassword( username: String
    ) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.forgotPassword(username) }
    }

    suspend fun forgotPasswordResendCode( username: String
    )= withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.forgotPasswordResendCode(username) }
    }

    suspend fun resetPassword(
        body: ResetPasswordDto
    ) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.resetPassword(body.username,
            body.password, body.randomToken) }
    }

    suspend fun forgotPasswordStudent(username: String) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.forgotPasswordStudent(username) }
    }

    suspend fun forgotPasswordResendCodeStudent(username: String) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.forgotPasswordResendCodeStudent(username) }
    }

    suspend fun resetPasswordStudent(body: ResetPasswordDto) = withContext(Dispatchers.IO) {
        return@withContext handleApi {
            apiPoint.resetPasswordStudent(
                body.username,
                body.password,
                body.randomToken
            )
        }
    }

}
