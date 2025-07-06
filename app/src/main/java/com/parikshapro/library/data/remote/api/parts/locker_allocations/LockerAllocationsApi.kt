package com.parikshapro.library.data.remote.api.parts.locker_allocations

import com.parikshapro.library.data.remote.api.parts.locker_allocations.dto.LockerAllocationCheckDto
import com.parikshapro.library.data.remote.api.parts.seat_allocations.SeatAllocationsApiPoint
import com.parikshapro.library.data.remote.api.parts.seat_allocations.dto.SeatAllocationCheckDto
import com.parikshapro.library.data.remote.base.handleApi
import com.squareup.moshi.Moshi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject


/**
 * Created by Niraj on 6/07/2025
 */
class LockerAllocationsApi @Inject constructor(
    val apiPoint: LockerAllocationsApiPoint

) {

    suspend fun check(officeId: Int, editDto: LockerAllocationCheckDto) =
        withContext(Dispatchers.IO) {
            return@withContext handleApi { apiPoint.check(officeId, editDto) }
        }

}