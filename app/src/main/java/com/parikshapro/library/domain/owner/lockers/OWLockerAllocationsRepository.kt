package com.parikshapro.library.domain.owner.lockers

import com.parikshapro.library.data.dummy.DummyDataLockerAllocation
import com.parikshapro.library.data.dummy.branch.owner.OWDummyDataLockerAllocation
import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.data.remote.api.parts.locker_allocations.dto.LockerAllocationEditDto
import com.parikshapro.library.data.remote.api.parts.locker_allocations.dto.LockerAvailabilityReqDto
import com.parikshapro.library.data.remote.api.parts.locker_allocations.dto.LockerAvailabilityResDto
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.parts.lockers.LockerAllocationsRepository
import com.parikshapro.library.types.locker.LockerAllocationRM
import kotlinx.coroutines.flow.first
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Created by Niraj Agent on 01-09-2026
 */
@Singleton
class OWLockerAllocationsRepository @Inject constructor(
    private val lockerAllocationsRepository: LockerAllocationsRepository,
    private val preferenceStorage: PreferenceStorage
) {

    private val mockLockerAllocationsByOfficeCache = mutableMapOf<Int, List<LockerAllocationRM>>()

    /**
     * Fetches all locker allocations for a specific office.
     * Supports mock mode by returning empty or dummy data if enabled.
     */
    suspend fun getAllocations(officeId: Int?, isLocalFirst: Boolean = false): DomainResult<List<LockerAllocationRM>> {
        val isMock = preferenceStorage.isMockMode.first() ?: true
        return if (isMock) {
            if (mockLockerAllocationsByOfficeCache.isEmpty()) {
                mockLockerAllocationsByOfficeCache.putAll(
                    OWDummyDataLockerAllocation.ALLOCATIONS.groupBy { it.officeId }
                )
            }
            val resultList = officeId?.let { mockLockerAllocationsByOfficeCache[it] ?: emptyList() }
                ?: mockLockerAllocationsByOfficeCache.values.flatten()
            DomainResult.Success(resultList)
        } else {
            lockerAllocationsRepository.getAllocations(officeId, isLocalFirst)
        }
    }

    /**
     * Fetches a single locker allocation by ID.
     */
    suspend fun byId(id: Int): DomainResult<LockerAllocationRM> {
        val isMock = preferenceStorage.isMockMode.first() ?: true
        return if (isMock) {
            val dummy = mockLockerAllocationsByOfficeCache.values.flatten().find { it.lockerAllocationId == id }
                ?: OWDummyDataLockerAllocation.ALLOCATIONS.find { it.lockerAllocationId == id }
                ?: DummyDataLockerAllocation.ALLOCATION.copy(lockerAllocationId = id)
            DomainResult.Success(dummy)
        } else {
            lockerAllocationsRepository.byId(id)
        }
    }

    suspend fun create(createDto: LockerAllocationEditDto): DomainResult<LockerAllocationRM> {
        val isMock = preferenceStorage.isMockMode.first() ?: true
        return if (isMock) {
            val result = LockerAllocationRM(
                lockerAllocationId = (1000..9999).random(),
                studentId = createDto.studentId,
                officeId = createDto.officeId,
                lockerNumber = createDto.lockerNumber,
                validFrom = createDto.validFrom,
                validTo = createDto.validTo,
                isActive = true
            )
            attachMockAllocation(result)
            DomainResult.Success(result)
        } else {
            lockerAllocationsRepository.create(createDto)
        }
    }

    suspend fun update(id: Int, updateDto: LockerAllocationEditDto): DomainResult<LockerAllocationRM> {
        val isMock = preferenceStorage.isMockMode.first() ?: true
        return if (isMock) {
            val result = LockerAllocationRM(
                lockerAllocationId = id,
                studentId = updateDto.studentId,
                officeId = updateDto.officeId,
                lockerNumber = updateDto.lockerNumber,
                validFrom = updateDto.validFrom,
                validTo = updateDto.validTo,
                isActive = true
            )
            attachMockAllocation(result)
            DomainResult.Success(result)
        } else {
            lockerAllocationsRepository.update(id, updateDto)
        }
    }

    suspend fun delete(id: Int): DomainResult<Boolean> {
        val isMock = preferenceStorage.isMockMode.first() ?: true
        return if (isMock) {
            detachMockAllocation(id)
            DomainResult.Success(true)
        } else {
            lockerAllocationsRepository.delete(id)
        }
    }

    private fun attachMockAllocation(allocation: LockerAllocationRM) {
        val officeId = allocation.officeId
        val currentList = mockLockerAllocationsByOfficeCache[officeId]?.toMutableList() ?: mutableListOf()
        val index = currentList.indexOfFirst { it.lockerAllocationId == allocation.lockerAllocationId }
        if (index >= 0) {
            currentList[index] = allocation
        } else {
            currentList.add(allocation)
        }
        mockLockerAllocationsByOfficeCache[officeId] = currentList
    }

    private fun detachMockAllocation(allocationId: Int) {
        val officeEntry = mockLockerAllocationsByOfficeCache.entries.find { entry ->
            entry.value.any { it.lockerAllocationId == allocationId }
        }
        officeEntry?.let { entry ->
            val updatedList = entry.value.filterNot { it.lockerAllocationId == allocationId }
            if (updatedList.isEmpty()) {
                mockLockerAllocationsByOfficeCache.remove(entry.key)
            } else {
                mockLockerAllocationsByOfficeCache[entry.key] = updatedList
            }
        }
    }

    suspend fun checkAvailability(reqDto: LockerAvailabilityReqDto): DomainResult<LockerAvailabilityResDto> {
        val isMock = preferenceStorage.isMockMode.first() ?: true
        return if (isMock) {
            DomainResult.Success(LockerAvailabilityResDto(availability = true))
        } else {
            lockerAllocationsRepository.checkAvailability(reqDto)
        }
    }
}
