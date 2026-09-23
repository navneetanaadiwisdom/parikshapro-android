package com.parikshapro.library.ui.owner.pages.allocations.seats.edit.forms

import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.remote.api.parts.seat_allocations.dto.SeatAllocationEditDto
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.seats.SeatAllocationRM
import com.parikshapro.library.types.branch.owner.OWSeatRequestRM
import com.parikshapro.library.utils.UtilDate.fromIsoToDateOrNull
import com.parikshapro.library.utils.UtilDate.toIsoStringOrNull
import java.util.Date

/**
 * Created by Niraj Agent on 28-08-2026
 */
data class OWSeatAllocationFormState(
    val studentId: Int? = null,
    val officeId: Int? = null,
    val selectedShiftIds: List<Int> = emptyList(),
    val seatNumber: Int? = null,
    val validFrom: Date? = null,
    val validTo: Date? = null,
    val autoDeallocation: Boolean? = null,

    val initialAllocationId: Int? = null,
    val initialStudentId: Int? = null,
    val initialOfficeId: Int? = null,
    val initialShiftToSeat: List<Pair<Int, Int>> = emptyList(),

    val isEnabled: Boolean = false,
    val isDeleteEnabled: Boolean = false,
    val submissionSuccess: Boolean = false
) {
    fun setInitialArgs(
        selectedShiftIds: List<Int> = emptyList(),
        seatNumber: Int
    ): OWSeatAllocationFormState {
        return copy(
            selectedShiftIds = selectedShiftIds,
            seatNumber = seatNumber,
            initialShiftToSeat = selectedShiftIds.map { id ->
                id to seatNumber
            }
        )
    }

    fun setInitialStudentIdArg(studentId: Int): OWSeatAllocationFormState {
        return copy(
            initialStudentId = studentId,
            studentId = studentId
        )
    }

    fun setInitialOfficeIdArg(officeId: Int): OWSeatAllocationFormState {
        return copy(
            initialOfficeId = officeId,
            officeId = officeId
        )
    }

    fun isValid(): Boolean {
        return studentId != null &&
                officeId != null &&
                selectedShiftIds.isNotEmpty() &&
                seatNumber != null
    }

    fun isForDelete(): Boolean {
        return initialAllocationId != null &&
                (selectedShiftIds.isEmpty() || seatNumber == null)
    }

    fun canResetShiftSeatToInitial(): Boolean {
        var needToChange = false
        if (selectedShiftIds.size != initialShiftToSeat.size) {
            needToChange = true
        }
        if (initialOfficeId != null && initialOfficeId != officeId) {
            needToChange = true
        }
        for (pair in initialShiftToSeat) {
            if (seatNumber != pair.second) {
                needToChange = true
            }
            if (!selectedShiftIds.any { it == pair.first }) {
                needToChange = true
            }
        }
        return needToChange
    }

    fun isModified(seat: SeatAllocationRM?): Boolean {
        return seat?.let {
            studentId != initialStudentId ||
                    officeId != it.officeId ||
                    selectedShiftIds.toSet() != it.shiftId?.split(",")
                ?.mapNotNull { it1 -> it1.toIntOrNull() }?.toSet() ||
                    seatNumber != it.seatNumber ||
                    it.validFrom.fromIsoToDateOrNull()?.time != validFrom?.time ||
                    it.validTo.fromIsoToDateOrNull()?.time != validTo?.time ||
                    it.autoDeallocation != autoDeallocation
        } ?: true
    }

    fun bind(seat: SeatAllocationRM): OWSeatAllocationFormState {
        return copy(
            initialAllocationId = seat.seatAllocationId,
            initialStudentId = seat.studentId,
            studentId = seat.studentId,
            officeId = seat.officeId,
            selectedShiftIds = seat.getShiftIds(),
            seatNumber = seat.seatNumber,
            validFrom = seat.validFrom.fromIsoToDateOrNull(),
            validTo = seat.validTo.fromIsoToDateOrNull(),
            autoDeallocation = seat.autoDeallocation,
            initialShiftToSeat = if (seat.shiftId != null && seat.seatNumber > 0)
                seat.shiftId.split(",").mapNotNull { id ->
                    id.toIntOrNull()?.let { it to seat.seatNumber }
                } else emptyList()
        )
    }

    fun bindRequest(request: OWSeatRequestRM): OWSeatAllocationFormState {
        val resolvedStudentId = request.studentId ?: studentId
        val isRemove = request.requestType == DataConstants.SeatAllocationRequest.TYPE_REMOVE

        val officeId = if (isRemove) officeId else (request.requestedOfficeId ?: request.currentOfficeId ?: officeId)
        val seatNumber = if (isRemove) null else (request.requestedSeatNumber ?: request.currentSeatNumber ?: seatNumber)

        val reqShifts = request.getRequestedShiftIds()
        val currShifts = request.getCurrentShiftIds()
        val shiftIds = if (isRemove) emptyList()
                       else if (reqShifts.isNotEmpty()) reqShifts
                       else if (currShifts.isNotEmpty()) currShifts
                       else selectedShiftIds

        return copy(
            studentId = resolvedStudentId,
            initialStudentId = initialStudentId ?: resolvedStudentId,
            officeId = officeId,
            seatNumber = seatNumber,
            selectedShiftIds = shiftIds,
            validFrom = request.validFrom.fromIsoToDateOrNull() ?: validFrom,
            validTo = request.validTo.fromIsoToDateOrNull() ?: validTo,
            initialOfficeId = initialOfficeId ?: officeId,
            initialShiftToSeat = if (seatNumber != null && seatNumber > 0)
                shiftIds.map { id -> id to seatNumber }
            else initialShiftToSeat
        )
    }

    fun bindOffice(office: OfficeRM?): OWSeatAllocationFormState {
        if (office?.id == officeId) {
            return this
        }
        val newSelectedShiftIds = selectedShiftIds.filter { office?.shiftIds?.contains(it) ?: false }
        return copy(
            officeId = office?.id,
            seatNumber = null,
            selectedShiftIds = newSelectedShiftIds
        )
    }

    fun toDto(): SeatAllocationEditDto? {
        if (!isValid()) return null
        return SeatAllocationEditDto(
            studentId = studentId!!,
            officeId = officeId!!,
            shiftId = selectedShiftIds.joinToString(","),
            seatNumber = seatNumber!!,
            validFrom = validFrom?.toIsoStringOrNull(),
            validTo = validTo?.toIsoStringOrNull(),
            autoDeallocation = autoDeallocation
        )
    }

    fun resetSeatSelections(): OWSeatAllocationFormState {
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

    fun setSelections(selectedShiftToSeats: List<Pair<Int, Int>>): OWSeatAllocationFormState {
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

    fun getShiftsWithSeatSelections(): List<Pair<Int, Int>> {
        if (seatNumber == null) return emptyList()
        return selectedShiftIds.map { it to seatNumber }
    }

    fun toggleAutoDeallocation(autoDeallocation: Boolean): OWSeatAllocationFormState {
        return copy(autoDeallocation = autoDeallocation)
    }

    fun setValidTo(validTo: Date?): OWSeatAllocationFormState {
        return copy(
            validTo = validTo,
            autoDeallocation = if (validTo == null) false else autoDeallocation
        )
    }
}
