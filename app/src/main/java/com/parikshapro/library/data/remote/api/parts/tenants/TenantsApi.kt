package com.parikshapro.library.data.remote.api.parts.tenants

import com.parikshapro.library.data.remote.api.parts.tenants.dto.TenantEditDto
import com.parikshapro.library.data.remote.base.handleApi
import com.squareup.moshi.Moshi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

/**
 * Created by Niraj on 14-08-2025
 */
class TenantsApi @Inject constructor(
    val apiPoint: TenantsApiPoint,
    private val moshi: Moshi

) {



    suspend fun update(id: String, editDto: TenantEditDto) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.update(id, editDto) }
    }

//    suspend fun  delete( id: Int) = withContext(Dispatchers.IO) {
//        return@withContext handleApi {  apiPoint.delete(id)  }
//    }

    suspend fun getById(id: String) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.byId(id) }
    }
}