package com.parikshapro.library.data.remote.api.parts.offices

import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.remote.api.parts.offices.dto.OfficeEditDto
import com.parikshapro.library.data.remote.api.parts.shifts.dto.ShiftEditDto
import com.parikshapro.library.data.remote.base.handleApi
import com.parikshapro.library.types.offices.OfficePaymentSettingRM
import com.squareup.moshi.Moshi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.Response
import retrofit2.http.Query
import javax.inject.Inject


/**
 * Created by Niraj on 24/06/2025
 */
class OfficesApi @Inject constructor(
    val apiPoint: OfficesApiPoint,
    private val moshi: Moshi

) {

    suspend fun  create(  editDto: OfficeEditDto) = withContext(Dispatchers.IO) {
        return@withContext handleApi {  apiPoint.create(editDto)  }
    }

    suspend fun update(id: Int, editDto: OfficeEditDto) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.updateRaw(id, editDto.toRequestBody(moshi)) }
    }

    /*suspend fun update(id: Int, editDto: OfficeEditDto) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.update(id, editDto.toJsonMap(moshi) ?: mapOf()) }
    }*/

    suspend fun  delete( id: Int) = withContext(Dispatchers.IO) {
        return@withContext handleApi {  apiPoint.delete(id)  }
    }

    suspend fun getById(id: Int) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.byId(id) }
    }

    suspend fun getAll(size: Int = DataConstants.Pagination.PAGE_SIZE, page: Int = 0) =
        withContext(Dispatchers.IO) {
            return@withContext handleApi { apiPoint.getAll(size, page) }
        }
    suspend fun getAllClientForTenant(tenantId: String) =
        withContext(Dispatchers.IO) {
            return@withContext handleApi { apiPoint.getAllClientForTenant(tenantId) }
        }
    suspend fun getPaymentSetting(
       officeId: Int,
        paymentType: String
    ) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.getPaymentSetting(officeId, paymentType) }
    }
}