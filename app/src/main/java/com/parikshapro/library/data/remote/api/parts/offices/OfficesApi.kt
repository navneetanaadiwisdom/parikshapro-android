package com.parikshapro.library.data.remote.api.parts.offices

import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.remote.api.parts.offices.dto.OfficeEditDto
import com.parikshapro.library.data.remote.base.handleApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject


/**
 * Created by Niraj on 24/06/2025
 */
class OfficesApi @Inject constructor(
    val apiPoint: OfficesApiPoint

) {


    suspend fun getAll(size: Int = DataConstants.Pagination.PAGE_SIZE, page: Int = 0) = withContext(Dispatchers.IO) {
        return@withContext handleApi(

        ) { apiPoint.getAll(size, page) }
    }

    suspend fun  getById( id: Int) = withContext(Dispatchers.IO) {
        return@withContext handleApi {  apiPoint.byId(id)  }
    }

    suspend fun  update( id: String, editDto: OfficeEditDto) = withContext(Dispatchers.IO) {
        return@withContext handleApi {  apiPoint.update(id, editDto)  }
    }


}