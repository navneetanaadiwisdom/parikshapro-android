package com.parikshapro.library.domain.parts.students

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.remote.api.parts.locker_allocations.dto.LockerAllocationCheckDto
import com.parikshapro.library.data.remote.api.parts.offices.dto.OfficeEditDto
import com.parikshapro.library.data.remote.api.parts.seat_allocations.dto.SeatAllocationCheckDto
import com.parikshapro.library.data.remote.api.parts.shifts.dto.ShiftEditDto
import com.parikshapro.library.data.remote.api.parts.students.StudentsApi
import com.parikshapro.library.data.remote.api.parts.students.dto.StudentEditDto
import com.parikshapro.library.data.remote.api.parts.students.paging.StudentsPagingSource
import com.parikshapro.library.data.remote.base.ApiResult
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.types.students.StudentRM
import kotlinx.coroutines.flow.Flow
import okhttp3.ResponseBody
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.collections.set


/**
 * Created by Niraj on 8/07/2025
 */
@Singleton
class StudentsRepository @Inject constructor(
    private val studentsApi: StudentsApi,
//    private val mPreferenceStorage: PreferenceStorage,

) {


    private val studentCache = mutableMapOf<Int, StudentRM>()

    fun clearAll() {
        studentCache.clear()
    }

    suspend fun create(editDto: StudentEditDto): DomainResult<StudentRM> {

        val apiResult = studentsApi.create(editDto)

        when (apiResult) {
            is ApiResult.Success -> {
                return byId(apiResult.data.id)
            }

            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
            }

            is ApiResult.Message -> {
                return DomainResult.Failure(Throwable("${apiResult.message}"))
            }
        }

        return DomainResult.Failure(Throwable("Something went wrong. Please Try After Sometime!"))


    }

    suspend fun update(id: Int, updateDto: StudentEditDto): DomainResult<StudentRM> {
        val apiResult = studentsApi.update(id, updateDto)

        when (apiResult) {
            is ApiResult.Success -> {
                return byId(id)
            }

            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
            }

            is ApiResult.Message -> {
                return DomainResult.Failure(Throwable("${apiResult.message}"))
            }
        }

        return DomainResult.Failure(Throwable("Something went wrong. Please Try After Sometime!"))


    }

    suspend fun delete(id: Int): DomainResult<Boolean> {

        val apiResult = studentsApi.delete(id)

        when (apiResult) {
            is ApiResult.Success -> {
                if (apiResult.data) {
                    studentCache.remove(id)
                }
                return DomainResult.Success(apiResult.data)
            }

            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
            }

            is ApiResult.Message -> {
                return DomainResult.Failure(Throwable("${apiResult.message}"))
            }
        }

        return DomainResult.Failure(Throwable("Something went wrong. Please Try After Sometime!"))

    }

    suspend fun byId(id: Int, isLocalFirst: Boolean = false): DomainResult<StudentRM> {
        Timber.d("byId")

        if (isLocalFirst) {
            studentCache[id]?.let {
                return DomainResult.Success(it)
            }
        }

        val apiResult = studentsApi.getById(id)
        when (apiResult) {
            is ApiResult.Success -> {
                val office = apiResult.data;
                studentCache[id] = office
                return DomainResult.Success(office)
            }

            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
            }

            is ApiResult.Message -> {
                return DomainResult.Failure(Throwable("${apiResult.message}"))
            }
        }

        return DomainResult.Failure(Throwable("Something went wrong. Please Try After Sometime!"))

    }

    suspend fun rejoin(id: Int, student: StudentRM): DomainResult<Boolean> {
        val apiResult = studentsApi.rejoin(id, student)

        when (apiResult) {
            is ApiResult.Success -> {
                 byId(id)
                return DomainResult.Success(apiResult.data)
            }

            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
            }

            is ApiResult.Message -> {
                return DomainResult.Failure(Throwable("${apiResult.message}"))
            }
        }

        return DomainResult.Failure(Throwable("Something went wrong. Please Try After Sometime!"))


    }


//    suspend fun

    fun searchAllPager(
        searchTerm: String? = null,

        status: String = DataConstants.Student.STATUS_ACTIVE,
        shiftIds: String? = null,
        officeId: Int? = null,

        seatNumber: Int? = null,
        lockerNumber: Int? = null,
        createdFrom: String? = null,
        createdTo: String? = null
    ): Flow<PagingData<StudentRM>> {
        return Pager(
            config = PagingConfig(
                pageSize = StudentsPagingSource.PAGE_SIZE
            ),
            pagingSourceFactory = {
                StudentsPagingSource(
                    studentsApi, searchTerm = searchTerm,
                    status = status,
                    shiftIds = shiftIds, officeId = officeId,
                    seatNumber = seatNumber,
                    lockerNumber = lockerNumber,
                    createdFrom = createdFrom,
                    createdTo = createdTo
                )
            }
        ).flow
    }

    suspend fun getUnallocated(): DomainResult<List<StudentRM>> {
        val apiResult = studentsApi.getUnallocated()

        when (apiResult) {
            is ApiResult.Success -> {
                return DomainResult.Success(apiResult.data)
            }

            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
            }

            is ApiResult.Message -> {
                return DomainResult.Failure(Throwable("${apiResult.message}"))
            }
        }

        return DomainResult.Failure(Throwable("Something went wrong. Please Try After Sometime!"))


    }

    suspend fun getLockerUnallocated(): DomainResult<List<StudentRM>> {
        val apiResult = studentsApi.getLockerUnallocated()

        when (apiResult) {
            is ApiResult.Success -> {
                return DomainResult.Success(apiResult.data)
            }

            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
            }

            is ApiResult.Message -> {
                return DomainResult.Failure(Throwable("${apiResult.message}"))
            }
        }

        return DomainResult.Failure(Throwable("Something went wrong. Please Try After Sometime!"))


    }

    suspend fun downloadExcel(): DomainResult<ResponseBody> {
        val apiResult = studentsApi.downloadExcel()

        when (apiResult) {
            is ApiResult.Success -> {
                return DomainResult.Success(apiResult.data)
            }

            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
            }

            is ApiResult.Message -> {
                return DomainResult.Failure(Throwable("${apiResult.message}"))
            }
        }

        return DomainResult.Failure(Throwable("Something went wrong. Please Try After Sometime!"))


    }
}