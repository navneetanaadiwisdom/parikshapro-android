package com.parikshapro.library.domain.student.profile

import com.parikshapro.library.data.remote.api.branch.student.profile.STProfileApi
import com.parikshapro.library.data.remote.base.ApiResult
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.types.branch.student.STProfileRM
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Created by Niraj Agent on 16-09-2026
 */
@Singleton
class STProfileRepository @Inject constructor(
    private val profileApi: STProfileApi
) {

    suspend fun getProfile(): DomainResult<STProfileRM> {
        return when (val apiResult = profileApi.getProfile()) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Exception -> DomainResult.Failure(apiResult.throwable)
            is ApiResult.Message -> DomainResult.Failure(STProfileApiException(apiResult.code, apiResult.message))
        }
    }

    suspend fun updateProfile(profile: STProfileRM): DomainResult<STProfileRM> {
        return when (val apiResult = profileApi.updateProfile(profile)) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Exception -> DomainResult.Failure(apiResult.throwable)
            is ApiResult.Message -> DomainResult.Failure(STProfileApiException(apiResult.code, apiResult.message))
        }
    }
}

class STProfileApiException(val code: Int, message: String?) : Exception(message)
