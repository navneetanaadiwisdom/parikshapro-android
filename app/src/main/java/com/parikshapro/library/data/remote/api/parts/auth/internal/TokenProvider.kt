package com.parikshapro.library.data.remote.api.parts.auth.internal

import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.data.remote.api.parts.auth.AuthApi
import com.parikshapro.library.data.remote.base.ApiResult
import com.parikshapro.library.types.auth.TenantAuth
import kotlinx.coroutines.flow.first
import javax.inject.Inject

/**
 *Created by Niraj on 8/06/2025
 */
class TokenProvider @Inject constructor(
    private val mPreferenceStorage: PreferenceStorage,

    private var authApi: AuthApi
) {


    suspend fun getValidTenantAuth(): TenantAuth? {
        val accessToken: String = mPreferenceStorage.accessToken.first() ?: return null
        val tenantId: String = mPreferenceStorage.tenantId.first() ?: return null

        return TenantAuth(
            accessToken, tenantId
        )
    }

    suspend fun getValidTenantId(): String? {
        val tenantId: String = mPreferenceStorage.tenantId.first() ?: return null

        return tenantId

    }

    suspend fun refreshAccessToken(): TenantAuth? {


        val username: String = mPreferenceStorage.username.first() ?: return null
        val password: String = mPreferenceStorage.password.first() ?: return null

        val tenantId: String = mPreferenceStorage.tenantId.first() ?: return null

        val response = authApi.login(
            username, password
        )

        if (response is ApiResult.Success) {
            var authToken =
                response.headers?.firstOrNull { e -> e.first == DataConstants.Authorization.HEADER_X_AUTH_TOKEN }?.second
            if (authToken == null) return null


            var tenantAuth = TenantAuth(authToken, tenantId)

            mPreferenceStorage.setAccessToken(authToken)
            return tenantAuth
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