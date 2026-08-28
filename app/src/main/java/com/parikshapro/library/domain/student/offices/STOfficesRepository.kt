package com.parikshapro.library.domain.student.offices

import com.parikshapro.library.data.remote.api.branch.student.offices.STOfficesApi
import com.parikshapro.library.data.remote.api.parts.offices.dto.OfficeGetAllDto
import com.parikshapro.library.data.remote.base.ApiResult
import com.parikshapro.library.domain.base.DomainResult
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Created by Niraj Agent on 27-08-2026
 */
@Singleton
class STOfficesRepository @Inject constructor(
    private val officesApi: STOfficesApi
) {

    suspend fun getOfficesByTenantId(
        tenantId: String,
        page: Int? = null,
        size: Int? = null
    ): DomainResult<OfficeGetAllDto> {
        val apiResult = officesApi.getOfficesByTenantId(tenantId, page, size)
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
