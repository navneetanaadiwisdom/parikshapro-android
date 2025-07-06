package com.parikshapro.library.data.remote.api.parts.seat_allocations

import com.parikshapro.library.data.remote.api.parts.offices.OfficesApiPoint
import com.parikshapro.library.data.remote.api.parts.offices.dto.OfficeEditDto
import com.parikshapro.library.data.remote.api.parts.seat_allocations.dto.SeatAllocationCheckDto
import com.parikshapro.library.data.remote.base.handleApi
import com.squareup.moshi.Moshi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject


/**
 * Created by Niraj on 6/07/2025
 */
class SeatAllocationsApi @Inject constructor(
    val apiPoint: SeatAllocationsApiPoint,
    private val moshi: Moshi

) {

    suspend fun  check( officeId: Int, editDto: SeatAllocationCheckDto) = withContext(Dispatchers.IO) {
        return@withContext handleApi {  apiPoint.check(officeId, editDto.toJsonMap(moshi)?:mapOf())  }
    }
}