package com.parikshapro.library.data.remote.api.parts.locker_allocations

import com.parikshapro.library.data.remote.api.parts.locker_allocations.dto.LockerAllocationCheckDto
import com.parikshapro.library.data.remote.api.parts.locker_allocations.dto.LockerAllocationEditDto
import com.parikshapro.library.data.remote.api.parts.locker_allocations.dto.LockerAvailabilityReqDto
import com.parikshapro.library.data.remote.api.parts.seat_allocations.dto.SeatAllocationEditDto
import com.parikshapro.library.data.remote.api.parts.seat_allocations.dto.SeatAvailabilityReqDto
import com.parikshapro.library.data.remote.base.handleApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject


/**
 * Created by Niraj on 6/07/2025
 */
class LockerAllocationsApi @Inject constructor(
    val apiPoint: LockerAllocationsApiPoint

) {
    suspend fun getById(id: Int) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.byId(id) }
    }

    suspend fun create(editDto: LockerAllocationEditDto) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.create(editDto) }
    }

    suspend fun update(id: Int, editDto: LockerAllocationEditDto) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.update(id, editDto) }
    }

    suspend fun delete(id: Int) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.delete(id) }
    }

    suspend fun check(officeId: Int, editDto: LockerAllocationCheckDto) =
        withContext(Dispatchers.IO) {
            return@withContext handleApi { apiPoint.check(officeId, editDto) }
        }

    suspend fun getAllocations() = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.getAllocations() }
    }

    suspend fun checkAvailability(reqDto: LockerAvailabilityReqDto) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.checkAvailability(reqDto) }
    }


}