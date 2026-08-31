package com.parikshapro.library.ui.student.pages.allocations.seats.forms

import com.parikshapro.library.data.remote.api.branch.student.allocations.dto.STSeatRemoveDto
import com.parikshapro.library.data.remote.api.branch.student.allocations.dto.STSeatRequestDto
import com.parikshapro.library.types.branch.student.STTenantRM
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.utils.UtilDate.fromIsoToDateOrNull
import com.parikshapro.library.utils.UtilDate.toIsoStringOrNull
import timber.log.Timber
import java.util.Date

/**
 * Created by Niraj Agent on 27-08-2026
 */
data class STSeatAllocationFormState(
    val studentId: Int? = null,
    val tenantId: String? = null,
    val officeId: Int? = null,
    val selectedShiftIds: List<Int> = emptyList(),
    val seatNumber: Int? = null,
    val validFrom: Date? = null,
    val validTo: Date? = null,
    val autoDeallocation: Boolean? = null,

    val initialOfficeId: Int? = null,
    val initialSeatNumber: Int? = null,
    val initialShiftIds: List<Int> = emptyList(),
    val initialShiftToSeat: List<Pair<Int, Int>> = emptyList(),

    val isEnabled: Boolean = false,
    val submissionSuccess: Boolean = false
) {
    fun isValid(): Boolean {
        return studentId != null &&
                tenantId != null &&
                officeId != null &&
                selectedShiftIds.isNotEmpty() &&
                seatNumber != null &&
                validFrom != null
    }

    fun isModified(currentTenant: STTenantRM?): Boolean {
        val currentSeat = currentTenant?.seatAllocation
        return currentSeat?.let {
            officeId != it.office?.id ||
                    selectedShiftIds.toSet() != initialShiftIds.toSet() ||
                    seatNumber != it.seatNumber ||
                    it.validFrom.fromIsoToDateOrNull()?.time != validFrom?.time ||
                    it.validTo.fromIsoToDateOrNull()?.time != validTo?.time
        } ?: true
    }

    fun bind(tenant: STTenantRM, studentId: Int? = null): STSeatAllocationFormState {
        val seat = tenant.seatAllocation
        val shiftIds = tenant.seatAllocation?.office?.shifts?.mapNotNull { it.id } ?: emptyList()
        val seatNumber = seat?.seatNumber
        
        Timber.d("bind: tenantId=${tenant.tenantId}, officeId=${seat?.office?.id}, seatNumber=$seatNumber, shifts=$shiftIds")
        
        return copy(
            studentId = studentId ?: tenant.seatAllocation?.studentId,
            tenantId = tenant.tenantId,
            officeId = seat?.office?.id,
            seatNumber = seatNumber,
            validFrom = seat?.validFrom.fromIsoToDateOrNull() ?: Date(),
            validTo = seat?.validTo.fromIsoToDateOrNull(),
            initialOfficeId = seat?.office?.id,
            initialSeatNumber = seatNumber,
            initialShiftIds = shiftIds,
            selectedShiftIds = shiftIds,
            initialShiftToSeat = if (seatNumber != null && seatNumber > 0) shiftIds.map { it to seatNumber } else emptyList()
        )
    }

    fun bindOffice(office: OfficeRM?): STSeatAllocationFormState {
        if (office?.id == officeId) return this
        val newSelectedShiftIds = selectedShiftIds.filter { office?.shiftIds?.contains(it) ?: false }
        
        Timber.d("bindOffice: newOfficeId=${office?.id}, newShifts=$newSelectedShiftIds")
        
        return copy(
            officeId = office?.id,
            seatNumber = null,
            selectedShiftIds = newSelectedShiftIds
        )
    }

    fun toBookDto(): STSeatRequestDto {
        return STSeatRequestDto(
            tenantId = tenantId,
            studentId = studentId,
            requestedOfficeId = officeId,
            requestedSeatNumber = seatNumber,
            requestedShiftId = selectedShiftIds.joinToString(","),
            validFrom = validFrom?.toIsoStringOrNull()?.substringBefore("T"),
            validTo = validTo?.toIsoStringOrNull()?.substringBefore("T")
        )
    }

    fun toChangeDto(): STSeatRequestDto {
        return STSeatRequestDto(
            tenantId = tenantId,
            studentId = studentId,
            requestedOfficeId = officeId,
            requestedSeatNumber = seatNumber,
            requestedShiftId = selectedShiftIds.joinToString(","),
            validFrom = validFrom?.toIsoStringOrNull()?.substringBefore("T"),
            validTo = validTo?.toIsoStringOrNull()?.substringBefore("T")
        )
    }

    fun toRemoveDto(): STSeatRemoveDto {
        return STSeatRemoveDto(
            tenantId = tenantId,
            studentId = studentId
        )
    }

    fun setSelections(selectedShiftToSeats: List<Pair<Int, Int>>): STSeatAllocationFormState {
        Timber.d("setSelections: $selectedShiftToSeats")
        val seatNum = selectedShiftToSeats.firstOrNull()?.second
        if (seatNum == null) {
            return copy(
                selectedShiftIds = emptyList(),
                seatNumber = null
            )
        }
        return copy(
            selectedShiftIds = selectedShiftToSeats.filter { it.second == seatNum }
                .map { it.first },
            seatNumber = seatNum
        )
    }

    fun resetSeatSelections(): STSeatAllocationFormState {
        var result = this
        if (initialOfficeId != null) {
            result = copy(
                officeId = initialOfficeId,
                seatNumber = null,
                selectedShiftIds = emptyList()
            )
        }
        return result.setSelections(initialShiftToSeat)
    }

    fun getShiftsWithSeatSelections(): List<Pair<Int, Int>> {
        val seatNum = seatNumber ?: return emptyList()
        return selectedShiftIds.map { it to seatNum }
    }
}
