package com.parikshapro.library.data.remote.api.branch.student.offices

import com.parikshapro.library.data.remote.base.handleApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

/**
 * Created by Niraj Agent on 27-08-2026
 */
class STOfficesApi @Inject constructor(
    private val apiPoint: STOfficesApiPoint
) {

    suspend fun getOfficesByTenantId(tenantId: String, page: Int? = null, size: Int? = null) =
        withContext(Dispatchers.IO) {
            return@withContext handleApi { apiPoint.getOfficesByTenantId(tenantId, page, size) }
        }

    suspend fun getLibraryUpi(tenantId: String) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.getLibraryUpi(tenantId) }
    }

    suspend fun getPaymentSetting(officeId: Int, paymentType: String) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.getPaymentSetting(officeId, paymentType) }
    }

    suspend fun getOfficeById(tenantId: String, officeId: Int) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.getOfficeById(tenantId, officeId) }
    }

}
