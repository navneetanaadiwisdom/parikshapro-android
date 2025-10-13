package com.parikshapro.library.domain.parts.seats

import com.parikshapro.library.data.remote.api.parts.seat_allocations.SeatAllocationsApi
import com.parikshapro.library.data.remote.api.parts.seat_allocations.dto.SeatAllocationEditDto
import com.parikshapro.library.data.remote.api.parts.seat_allocations.dto.SeatAvailabilityReqDto
import com.parikshapro.library.data.remote.api.parts.seat_allocations.dto.SeatAvailabilityResDto
import com.parikshapro.library.data.remote.base.ApiResult
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.types.seats.SeatAllocationRM
import com.parikshapro.library.types.shifts.ShiftRM
import javax.inject.Inject
import javax.inject.Singleton


/**
 * Created by Niraj on 22-07-2025
 */
@Singleton
class SeatAllocationsRepository  @Inject constructor(
    private val seatAllocationsApi: SeatAllocationsApi,
//    private val mPreferenceStorage: PreferenceStorage,

) {


    private val seatAllocationsByOfficeCache = mutableMapOf<Int, List<SeatAllocationRM>>()
    fun clearAll() {
        seatAllocationsByOfficeCache.clear()
    }
    suspend fun byId( id: Int): DomainResult<SeatAllocationRM> {
        val apiResult = seatAllocationsApi.getById(id)
        when (apiResult) {
            is ApiResult.Success -> {
                attachAllocation(apiResult.data)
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

    suspend fun create( createDto: SeatAllocationEditDto): DomainResult<SeatAllocationRM> {

        val apiResult = seatAllocationsApi.create(createDto)
        when (apiResult) {
            is ApiResult.Success -> {
                attachAllocation(apiResult.data)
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


    suspend fun update(id: Int, updateDto: SeatAllocationEditDto): DomainResult<SeatAllocationRM> {

        val apiResult = seatAllocationsApi.update(id, updateDto)

        when (apiResult) {
            is ApiResult.Success -> {
                attachAllocation(apiResult.data)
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


    suspend fun delete(id: Int): DomainResult<Boolean> {

        val apiResult = seatAllocationsApi.delete(id)

        when (apiResult) {
            is ApiResult.Success -> {
                if(apiResult.data) {
                    detachAllocation(id)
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



    suspend fun checkAvailability(reqDto: SeatAvailabilityReqDto): DomainResult<SeatAvailabilityResDto> {

        val apiResult = seatAllocationsApi.checkAvailability(reqDto)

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



    suspend fun getAllocations(officeId: Int?,  isLocalFirst: Boolean = false): DomainResult<List<SeatAllocationRM>> {

        // Check cache if local-first is enabled
        if (isLocalFirst && seatAllocationsByOfficeCache.isNotEmpty()) {
            val cachedList = officeId?.let { seatAllocationsByOfficeCache[it]?:emptyList() } ?: seatAllocationsByOfficeCache.values.flatten()
            if (cachedList.isNotEmpty()) {
                return DomainResult.Success(cachedList)
            }
        }

        val apiResult = seatAllocationsApi.getAllocations()

        when (apiResult) {
            is ApiResult.Success -> {

                val seatAllocations = apiResult.data;
                seatAllocationsByOfficeCache.clear()
                seatAllocationsByOfficeCache.putAll(
                    seatAllocations.groupBy { it.officeId }
                )
                val resultList = officeId?.let { seatAllocationsByOfficeCache[it]?:emptyList() } ?: apiResult.data

                // map here


                return DomainResult.Success(resultList)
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


    private fun attachAllocation(allocation: SeatAllocationRM ){
        val officeId = allocation.officeId
        val currentList = seatAllocationsByOfficeCache[officeId]?.toMutableList() ?: mutableListOf()

        // Find if allocation exists (by seatAllocationId)
        val index = currentList.indexOfFirst { it.seatAllocationId == allocation.seatAllocationId }
        if (index >= 0) {
            // Update existing allocation
            currentList[index] = allocation
        } else {
            // Add new allocation
            currentList.add(allocation)
        }

        // Update the cache
        seatAllocationsByOfficeCache[officeId] = currentList

    }


    private fun detachAllocation(allocationId: Int) {
        // Find the office list that contains this allocation
        val officeEntry = seatAllocationsByOfficeCache.entries.find { entry ->
            entry.value.any { it.seatAllocationId == allocationId }
        }

        officeEntry?.let { entry ->
            val updatedList = entry.value.filterNot { it.seatAllocationId == allocationId }
            if (updatedList.isEmpty()) {
                // Remove the office key if no allocations are left
                seatAllocationsByOfficeCache.remove(entry.key)
            } else {
                // Update the list for the office
                seatAllocationsByOfficeCache[entry.key] = updatedList
            }
        }
    }


    suspend fun isAssigned(officeId: Int, shiftId: Int): DomainResult<Boolean> {

        val apiResult = seatAllocationsApi.isAssigned(officeId, shiftId)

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