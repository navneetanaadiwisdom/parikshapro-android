package com.parikshapro.library.data.remote.api.parts.students

import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.remote.api.parts.offices.dto.OfficeEditDto
import com.parikshapro.library.data.remote.api.parts.shifts.dto.ShiftEditDto
import com.parikshapro.library.data.remote.api.parts.students.dto.StudentEditDto
import com.parikshapro.library.data.remote.api.parts.students.dto.StudentGetAllQueryDto
import com.parikshapro.library.data.remote.base.ApiResult
import com.parikshapro.library.data.remote.base.handleApi
import com.parikshapro.library.types.students.StudentExportedRM
import com.parikshapro.library.types.students.StudentRM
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

    suspend fun create(editDto: StudentEditDto) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.create(editDto) }
    }

    suspend fun update(id: Int, editDto: StudentEditDto) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.update(id, editDto.toRequestBody(moshi) ) }
    }

    suspend fun delete(id: Int) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.delete(id) }
    }

    suspend fun getById(id: Int) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.byId(id) }
    }

    suspend fun rejoin(id: Int, student: StudentRM) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.rejoin(id, student) }
    }

    suspend fun searchAll(
        status: String = "ACTIVE",
        size: Int = DataConstants.Pagination.PAGE_SIZE,
        page: Int = 0,
        searchTerm: String? = null,
        shiftIds: String? = null,
        officeId: Int? = null,
        seatNumber: Int? = null,
        lockerNumber: Int? = null,
        createdFrom: String? = null,
        createdTo: String? = null
    ) = withContext(Dispatchers.IO) {
        return@withContext handleApi {
            apiPoint.searchAll(
                StudentGetAllQueryDto(
                    status = status,
                    size,
                    page,
                    searchTerm,
                    shiftId = shiftIds,
                    officeId = officeId,
                    seatNumber = seatNumber,
                    lockerNumber = lockerNumber,

                    createdFrom = createdFrom,
                    createdTo = createdTo

                )
            )
        }
    }

    suspend fun getUnallocated() = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.getUnallocated() }
    }

    suspend fun getLockerUnallocated() = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.getLockerUnallocated() }
    }

    suspend fun downloadExcel(): ApiResult<List<StudentExportedRM>> = withContext(Dispatchers.IO) {
        handleApi { apiPoint.downloadExcel() }
    }


}