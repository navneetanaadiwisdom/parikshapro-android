package com.parikshapro.library.data.remote.api.parts.students

import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.remote.api.parts.offices.dto.OfficeEditDto
import com.parikshapro.library.data.remote.api.parts.shifts.dto.ShiftEditDto
import com.parikshapro.library.data.remote.api.parts.students.dto.StudentEditDto
import com.parikshapro.library.data.remote.api.parts.students.dto.StudentGetAllQueryDto
import com.parikshapro.library.data.remote.base.handleApi
import com.squareup.moshi.Moshi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject


/**
 * Created by Niraj on 8/07/2025
 */
class StudentsApi @Inject constructor(
    val apiPoint: StudentsApiPoint,
    private val moshi: Moshi

) {
    suspend fun getById(id: Int) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.byId(id) }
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

    suspend fun update(id: Int, editDto: StudentEditDto) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.update(id, editDto.toJsonMap(moshi) ?: mapOf()) }
    }

    suspend fun getUnallocated() = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.getUnallocated() }
    }


}