package com.parikshapro.library.data.remote.api.parts.students

import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.remote.api.parts.shifts.dto.ShiftEditDto
import com.parikshapro.library.data.remote.api.parts.students.dto.StudentGetAllQueryDto
import com.parikshapro.library.data.remote.base.handleApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject


/**
 * Created by Niraj on 8/07/2025
 */
class StudentsApi @Inject constructor(
    val apiPoint: StudentsApiPoint

) {
    suspend fun  getById( id: Int) = withContext(Dispatchers.IO) {
        return@withContext handleApi {  apiPoint.byId(id)  }
    }

    suspend fun searchAll(
        status: String = "ACTIVE",
        size: Int = DataConstants.Pagination.PAGE_SIZE,
        page: Int = 0
    ) = withContext(Dispatchers.IO) {
        return@withContext handleApi {
            apiPoint.searchAll(
                StudentGetAllQueryDto(
                    status = "ACTIVE", size, page
                )
            )
        }
    }


}