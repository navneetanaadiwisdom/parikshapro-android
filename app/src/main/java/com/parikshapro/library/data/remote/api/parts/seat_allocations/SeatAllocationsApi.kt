package com.parikshapro.library.data.remote.api.parts.seat_allocations

import com.parikshapro.library.data.remote.api.parts.offices.OfficesApiPoint
import com.parikshapro.library.data.remote.api.parts.offices.dto.OfficeEditDto
import com.parikshapro.library.data.remote.api.parts.seat_allocations.dto.SeatAllocationCheckDto
import com.parikshapro.library.data.remote.api.parts.seat_allocations.dto.SeatAllocationEditDto
import com.parikshapro.library.data.remote.api.parts.seat_allocations.dto.SeatAvailabilityReqDto
import com.parikshapro.library.data.remote.api.parts.shifts.dto.ShiftEditDto
import com.parikshapro.library.data.remote.base.handleApi
import com.squareup.moshi.Moshi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.Response
import retrofit2.http.Query
import javax.inject.Inject


/**
 * Created by Niraj on 6/07/2025
 */
class SeatAllocationsApi @Inject constructor(
    val apiPoint: SeatAllocationsApiPoint,
    private val moshi: Moshi

) {

    suspend fun getById(id: Int) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.byId(id) }
    }

    suspend fun create(editDto: SeatAllocationEditDto) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.create(editDto) }
    }

    suspend fun update(id: Int, editDto: SeatAllocationEditDto) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.update(id, editDto) }
    }


    suspend fun delete(id: Int) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.delete(id) }
    }

    suspend fun getAllocations() = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.getAllocations() }
    }

    suspend fun check(officeId: Int, editDto: SeatAllocationCheckDto) =
        withContext(Dispatchers.IO) {
            return@withContext handleApi {
                apiPoint.check(
                    officeId,
                    editDto.toJsonMap(moshi) ?: mapOf()
                )
            }
        }

    suspend fun checkAvailability(reqDto: SeatAvailabilityReqDto) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.checkAvailability(reqDto) }
    }

    suspend fun isAssigned(
        officeId: Int, shiftId: Int,
    ) = withContext(Dispatchers.IO) {
        return@withContext handleApi {
            apiPoint.isAssigned(officeId, shiftId)
        }
    }
}

