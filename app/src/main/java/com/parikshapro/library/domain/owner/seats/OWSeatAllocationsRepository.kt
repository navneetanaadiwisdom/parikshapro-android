package com.parikshapro.library.domain.owner.seats

import com.parikshapro.library.data.dummy.DummyDataSeatAllocation
import com.parikshapro.library.data.dummy.branch.owner.OWDummyDataSeatAllocation
import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.data.remote.api.parts.seat_allocations.dto.SeatAllocationEditDto
import com.parikshapro.library.data.remote.api.parts.seat_allocations.dto.SeatAvailabilityReqDto
import com.parikshapro.library.data.remote.api.parts.seat_allocations.dto.SeatAvailabilityResDto
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.parts.seats.SeatAllocationsRepository
import com.parikshapro.library.types.seats.SeatAllocationRM
import kotlinx.coroutines.flow.first
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Created by Niraj Agent on 31-08-2026
 */
@Singleton
class OWSeatAllocationsRepository @Inject constructor(
    private val seatAllocationsRepository: SeatAllocationsRepository,
    private val preferenceStorage: PreferenceStorage
) {

    private val mockSeatAllocationsByOfficeCache = mutableMapOf<Int, List<SeatAllocationRM>>()

    /**
     * Fetches all seat allocations for a specific office.
     * Supports mock mode by returning empty or dummy data if enabled.
     */
    suspend fun getAllocations(officeId: Int?, isLocalFirst: Boolean = false): DomainResult<List<SeatAllocationRM>> {
        val isMock = preferenceStorage.isMockMode.first() ?: true
        return if (isMock) {
            if (mockSeatAllocationsByOfficeCache.isEmpty()) {
                mockSeatAllocationsByOfficeCache.putAll(
                    OWDummyDataSeatAllocation.ALLOCATIONS.groupBy { it.officeId }
                )
            }
            val resultList = officeId?.let { mockSeatAllocationsByOfficeCache[it] ?: emptyList() }
                ?: mockSeatAllocationsByOfficeCache.values.flatten()
            DomainResult.Success(resultList)
        } else {
            seatAllocationsRepository.getAllocations(officeId, isLocalFirst)
        }
    }

    /**
     * Fetches a single seat allocation by ID.
     */
    suspend fun byId(id: Int): DomainResult<SeatAllocationRM> {
        val isMock = preferenceStorage.isMockMode.first() ?: true
        return if (isMock) {
            val dummy = mockSeatAllocationsByOfficeCache.values.flatten().find { it.seatAllocationId == id }
                ?: OWDummyDataSeatAllocation.ALLOCATIONS.find { it.seatAllocationId == id }
                ?: DummyDataSeatAllocation.ALLOCATION.copy(seatAllocationId = id)
            DomainResult.Success(dummy)
        } else {
            seatAllocationsRepository.byId(id)
        }
    }

    suspend fun create(createDto: SeatAllocationEditDto): DomainResult<SeatAllocationRM> {
        val isMock = preferenceStorage.isMockMode.first() ?: true
        return if (isMock) {
            val result = SeatAllocationRM(
                seatAllocationId = (1000..9999).random(),
                studentId = createDto.studentId,
                officeId = createDto.officeId,
                shiftId = createDto.shiftId,
                seatNumber = createDto.seatNumber,
                validFrom = createDto.validFrom,
                validTo = createDto.validTo,
                isActive = true,
                autoDeallocation = createDto.autoDeallocation ?: false
            )
            attachMockAllocation(result)
            DomainResult.Success(result)
        } else {
            seatAllocationsRepository.create(createDto)
        }
    }

    suspend fun update(id: Int, updateDto: SeatAllocationEditDto): DomainResult<SeatAllocationRM> {
        val isMock = preferenceStorage.isMockMode.first() ?: true
        return if (isMock) {
            val result = SeatAllocationRM(
                seatAllocationId = id,
                studentId = updateDto.studentId,
                officeId = updateDto.officeId,
                shiftId = updateDto.shiftId,
                seatNumber = updateDto.seatNumber,
                validFrom = updateDto.validFrom,
                validTo = updateDto.validTo,
                isActive = true,
                autoDeallocation = updateDto.autoDeallocation ?: false
            )
            attachMockAllocation(result)
            DomainResult.Success(result)
        } else {
            seatAllocationsRepository.update(id, updateDto)
        }
    }

    suspend fun delete(id: Int): DomainResult<Boolean> {
        val isMock = preferenceStorage.isMockMode.first() ?: true
        return if (isMock) {
            detachMockAllocation(id)
            DomainResult.Success(true)
        } else {
            seatAllocationsRepository.delete(id)
        }
    }

    private fun attachMockAllocation(allocation: SeatAllocationRM) {
        val officeId = allocation.officeId
        val currentList = mockSeatAllocationsByOfficeCache[officeId]?.toMutableList() ?: mutableListOf()
        val index = currentList.indexOfFirst { it.seatAllocationId == allocation.seatAllocationId }
        if (index >= 0) {
            currentList[index] = allocation
        } else {
            currentList.add(allocation)
        }
        mockSeatAllocationsByOfficeCache[officeId] = currentList
    }

    private fun detachMockAllocation(allocationId: Int) {
        val officeEntry = mockSeatAllocationsByOfficeCache.entries.find { entry ->
            entry.value.any { it.seatAllocationId == allocationId }
        }
        officeEntry?.let { entry ->
            val updatedList = entry.value.filterNot { it.seatAllocationId == allocationId }
            if (updatedList.isEmpty()) {
                mockSeatAllocationsByOfficeCache.remove(entry.key)
            } else {
                mockSeatAllocationsByOfficeCache[entry.key] = updatedList
            }
        }
    }

    suspend fun checkAvailability(reqDto: SeatAvailabilityReqDto): DomainResult<SeatAvailabilityResDto> {
        val isMock = preferenceStorage.isMockMode.first() ?: true
        return if (isMock) {
            DomainResult.Success(SeatAvailabilityResDto(availability = true))
        } else {
            seatAllocationsRepository.checkAvailability(reqDto)
        }
    }

    suspend fun isAssigned(officeId: Int, shiftId: Int): DomainResult<Boolean> {
        val isMock = preferenceStorage.isMockMode.first() ?: true
        return if (isMock) {
            DomainResult.Success(false)
        } else {
            seatAllocationsRepository.isAssigned(officeId, shiftId)
        }
    }
}
