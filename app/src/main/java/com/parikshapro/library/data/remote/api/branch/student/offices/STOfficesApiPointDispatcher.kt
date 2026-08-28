package com.parikshapro.library.data.remote.api.branch.student.offices

import com.parikshapro.library.BuildConfig
import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.data.remote.api.parts.offices.dto.OfficeGetAllDto
import kotlinx.coroutines.flow.first
import retrofit2.Response

/**
 * Created by Niraj Agent on 27-08-2026
 */
class STOfficesApiPointDispatcher(
    private val real: STOfficesApiPoint,
    private val mock: STOfficesApiPoint,
    private val preferenceStorage: PreferenceStorage
) : STOfficesApiPoint {

    private suspend fun isMock(): Boolean {
        return if (BuildConfig.DEBUG_OVERALL) {
            preferenceStorage.isMockMode.first() ?: true
        } else {
            false
        }
    }

    override suspend fun getOfficesByTenantId(
        tenantId: String,
        page: Int?,
        size: Int?
    ): Response<OfficeGetAllDto> {
        return if (isMock()) mock.getOfficesByTenantId(tenantId, page, size) else real.getOfficesByTenantId(tenantId, page, size)
    }
}
