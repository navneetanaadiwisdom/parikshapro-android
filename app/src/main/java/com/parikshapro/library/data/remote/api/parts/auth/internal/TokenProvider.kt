package com.parikshapro.library.data.remote.api.parts.auth.internal

import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.data.remote.api.parts.auth.AuthApi
import com.parikshapro.library.data.remote.base.ApiResult
import com.parikshapro.library.types.auth.AuthTokenEntity
import kotlinx.coroutines.flow.first
import javax.inject.Inject

/**
 *Created by Niraj on 8/06/2025
 */
class TokenProvider @Inject constructor(
    private val mPreferenceStorage: PreferenceStorage,

    private var authApi: AuthApi
) {


    suspend fun getValidTenantAuth(): AuthTokenEntity? {
        val accessToken: String = mPreferenceStorage.ownerAccessToken.first() ?: return null
        val tenantId: String = mPreferenceStorage.ownerTenantId.first() ?: return null

        return AuthTokenEntity(
            accessToken, tenantId
        )
    }

    suspend fun getValidStudentAuth(): AuthTokenEntity? {
        val accessToken: String = mPreferenceStorage.studentAccessToken.first() ?: return null
        return AuthTokenEntity(accessToken, null)
    }

    suspend fun getValidTenantId(): String? {
        val tenantId: String = mPreferenceStorage.ownerTenantId.first() ?: return null

        return tenantId

    }

    suspend fun refreshAccessToken(role: String): AuthTokenEntity? {

//        val role = mPreferenceStorage.currentActiveRole.first() ?: DataConstants.Auth.DEFAULT_ROLE

        if(role== DataConstants.Auth.ROLE_LIBRARY){
            return refreshAccessTokenOwner()
        }else if(role== DataConstants.Auth.ROLE_STUDENT){
            return refreshAccessTokenStudent()
        }

        return null
    }


    suspend fun refreshAccessTokenOwner(): AuthTokenEntity? {


        val username: String = mPreferenceStorage.ownerUsername.first() ?: return null
        val password: String = mPreferenceStorage.ownerPassword.first() ?: return null

        val tenantId: String = mPreferenceStorage.ownerTenantId.first() ?: return null

        val response = authApi.loginOwner(
            username, password
        )

        if (response is ApiResult.Success) {
            var authToken =
                response.headers?.firstOrNull { e -> e.first == DataConstants.Authorization.HEADER_X_AUTH_TOKEN }?.second
            if (authToken == null) return null


            var authTokenEntity = AuthTokenEntity(authToken, tenantId)

            mPreferenceStorage.ownerSetAccessToken(authToken)
            return authTokenEntity
        }

        return null
    }

    suspend fun refreshAccessTokenStudent(): AuthTokenEntity? {


        val username: String = mPreferenceStorage.studentUsername.first() ?: return null
        val password: String = mPreferenceStorage.studentPassword.first() ?: return null

//        val tenantId: String = mPreferenceStorage.ownerTenantId.first() ?: return null

        val response = authApi.loginStudent(
            username, password
        )

        if (response is ApiResult.Success) {
            var authToken =
                response.headers?.firstOrNull { e -> e.first == DataConstants.Authorization.HEADER_X_AUTH_TOKEN }?.second
            if (authToken == null) return null


            var authTokenEntity = AuthTokenEntity(authToken, null)

            mPreferenceStorage.studentSetAccessToken(authToken)
            return authTokenEntity
        }

        return null
    }

    /*suspend fun refreshAccessToken(): ApiResult<AuthRefreshTokenDto> {
        val refreshToken = mPreferenceStorage.refreshToken.first()
            ?: return ApiResult.Message<AuthRefreshTokenDto>(401, "Re-Authenticate")
        Timber.i( "refreshAccessToken 2" )

        val responseRefresh = authApi.refreshToken(
            AuthRefreshTokenReqDto(refreshToken)
        )

        if (responseRefresh is ApiResult.Success) {
            mPreferenceStorage.setAccessToken(responseRefresh.data.token)
            mPreferenceStorage.setAccessTokenExpire(responseRefresh.data.seconds)
        }
        return  responseRefresh
    }*/
}