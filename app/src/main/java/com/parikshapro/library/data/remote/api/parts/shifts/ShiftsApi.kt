package com.parikshapro.library.data.remote.api.parts.shifts

import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.remote.api.parts.offices.OfficesApiPoint
import com.parikshapro.library.data.remote.api.parts.offices.dto.OfficeEditDto
import com.parikshapro.library.data.remote.api.parts.shifts.dto.ShiftEditDto
import com.parikshapro.library.data.remote.base.handleApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject


/**
 * Created by Niraj on 25/06/2025
 */
class ShiftsApi @Inject constructor(
    val apiPoint: ShiftsApiPoint

) {



    suspend fun  create(  editDto: ShiftEditDto) = withContext(Dispatchers.IO) {
        return@withContext handleApi {  apiPoint.create(editDto)  }
    }

    suspend fun  update( id: Int, editDto: ShiftEditDto) = withContext(Dispatchers.IO) {
        return@withContext handleApi {  apiPoint.update(id, editDto)  }
    }

    suspend fun  delete( id: Int, officeId: Int) = withContext(Dispatchers.IO) {
        return@withContext handleApi {  apiPoint.delete(id, officeId)  }
    }

    suspend fun  getById( id: Int) = withContext(Dispatchers.IO) {
        return@withContext handleApi {  apiPoint.byId(id)  }
    }
    suspend fun getAll(
        officeId: Int,
        size: Int = DataConstants.Pagination.PAGE_SIZE,
        page: Int = 0
    ) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.getAll(officeId, size, page ) }
    }

}