package com.parikshapro.library.domain.parts.permission

import com.parikshapro.library.data.remote.api.parts.permission.PermissionApi
import com.parikshapro.library.data.remote.api.parts.permission.dto.ClientOtpDto
import com.parikshapro.library.data.remote.base.ApiResult
import com.parikshapro.library.domain.base.DomainResult
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Created by Niraj on 04-03-2025
 */
@Singleton
class PermissionRepository @Inject constructor(
    private val permissionApi: PermissionApi
) {
    suspend fun requestPermission(body: ClientOtpDto): DomainResult<ClientOtpDto> {
        val apiResult = permissionApi.requestPermission(body)

        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }

    suspend fun verifyPermission(otp: String, id: Int): DomainResult<Boolean> {
        val apiResult = permissionApi.verifyPermission(otp, id)

        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }
}
