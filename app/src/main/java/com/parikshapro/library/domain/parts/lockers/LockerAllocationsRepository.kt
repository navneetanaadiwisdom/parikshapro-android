package com.parikshapro.library.domain.parts.lockers

import com.parikshapro.library.data.remote.api.parts.locker_allocations.LockerAllocationsApi
import com.parikshapro.library.data.remote.api.parts.locker_allocations.dto.LockerAllocationEditDto
import com.parikshapro.library.data.remote.api.parts.locker_allocations.dto.LockerAvailabilityReqDto
import com.parikshapro.library.data.remote.api.parts.locker_allocations.dto.LockerAvailabilityResDto
import com.parikshapro.library.data.remote.base.ApiResult
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.types.locker.LockerAllocationRM
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton


/**
 * Created by Niraj on 27-08-2025
 */
@Singleton
class LockerAllocationsRepository @Inject constructor(
    private val lockerAllocationsApi: LockerAllocationsApi,
//    private val mPreferenceStorage: PreferenceStorage,

) {


    private val lockerAllocationsByOfficeCache = mutableMapOf<Int, List<LockerAllocationRM>>()


    fun clearAll() {
        lockerAllocationsByOfficeCache.clear()
    }

    suspend fun byId( id: Int): DomainResult<LockerAllocationRM> {
        val apiResult = lockerAllocationsApi.getById(id)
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

    suspend fun create( createDto: LockerAllocationEditDto): DomainResult<LockerAllocationRM> {

        val apiResult = lockerAllocationsApi.create(createDto)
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


    suspend fun update(id: Int, updateDto: LockerAllocationEditDto): DomainResult<LockerAllocationRM> {

        val apiResult = lockerAllocationsApi.update(id, updateDto)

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

        val apiResult = lockerAllocationsApi.delete(id)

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



    suspend fun checkAvailability(reqDto: LockerAvailabilityReqDto): DomainResult<LockerAvailabilityResDto> {

        val apiResult = lockerAllocationsApi.checkAvailability(reqDto)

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



    suspend fun getAllocations(officeId: Int?,  isLocalFirst: Boolean = false): DomainResult<List<LockerAllocationRM>> {

        Timber.d("#allocation getAllocations: ${officeId}")
        // Check cache if local-first is enabled
        if (isLocalFirst && lockerAllocationsByOfficeCache.isNotEmpty()) {
            val cachedList = officeId?.let { lockerAllocationsByOfficeCache[it]?:emptyList() } ?: lockerAllocationsByOfficeCache.values.flatten()
            if (cachedList.isNotEmpty()) {
                return DomainResult.Success(cachedList)
            }
        }

        val apiResult = lockerAllocationsApi.getAllocations()

        when (apiResult) {
            is ApiResult.Success -> {

                val lockerAllocations = apiResult.data;
                lockerAllocationsByOfficeCache.clear()
                lockerAllocationsByOfficeCache.putAll(
                    lockerAllocations.groupBy { it.officeId }
                )
                val resultList = officeId?.let { lockerAllocationsByOfficeCache[it]?:emptyList() } ?: apiResult.data

                // map here

                Timber.d("#allocation getAllocations 2: ${officeId} ${lockerAllocationsByOfficeCache[officeId]}")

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


    private fun attachAllocation(allocation: LockerAllocationRM ){
        val officeId = allocation.officeId
        val currentList = lockerAllocationsByOfficeCache[officeId]?.toMutableList() ?: mutableListOf()

        // Find if allocation exists (by lockerAllocationId)
        val index = currentList.indexOfFirst { it.lockerAllocationId == allocation.lockerAllocationId }
        if (index >= 0) {
            // Update existing allocation
            currentList[index] = allocation
        } else {
            // Add new allocation
            currentList.add(allocation)
        }

        // Update the cache
        lockerAllocationsByOfficeCache[officeId] = currentList

    }


    private fun detachAllocation(allocationId: Int) {
        // Find the office list that contains this allocation
        val officeEntry = lockerAllocationsByOfficeCache.entries.find { entry ->
            entry.value.any { it.lockerAllocationId == allocationId }
        }

        officeEntry?.let { entry ->
            val updatedList = entry.value.filterNot { it.lockerAllocationId == allocationId }
            if (updatedList.isEmpty()) {
                // Remove the office key if no allocations are left
                lockerAllocationsByOfficeCache.remove(entry.key)
            } else {
                // Update the list for the office
                lockerAllocationsByOfficeCache[entry.key] = updatedList
            }
        }
    }






}