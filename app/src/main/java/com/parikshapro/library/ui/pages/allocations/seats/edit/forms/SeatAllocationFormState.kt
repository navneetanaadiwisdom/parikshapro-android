package com.parikshapro.library.ui.pages.allocations.seats.edit.forms

import com.parikshapro.library.data.remote.api.parts.seat_allocations.dto.SeatAllocationEditDto
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.seats.SeatAllocationRM
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.utils.UtilDate.fromIsoToDateOrNull
import com.parikshapro.library.utils.UtilDate.toIsoStringOrNull
import timber.log.Timber
import java.util.Date


/**
 * Created by Niraj on 22-07-2025
 */
data class SeatAllocationFormState(
//    val student: StudentRM? = null,
//    val office: OfficeRM? = null,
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
    ): SeatAllocationFormState {

        Timber.d("#allocation setInitialArgs: ${seatNumber}, ${selectedShiftIds}")
        return copy(
            selectedShiftIds = selectedShiftIds,
            seatNumber = seatNumber,
            initialShiftToSeat = selectedShiftIds.map { id ->
                id to seatNumber
            }
        )
    }

    fun setInitialStudentIdArg(studentId: Int): SeatAllocationFormState {
        return copy(
            initialStudentId = studentId,
            studentId = studentId
        )
    }

    fun setInitialOfficeIdArg(officeId: Int): SeatAllocationFormState {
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
        var needToChange = false;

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


        if (needToChange) {
            return true;
        }
        return false;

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

    fun bind(
        seat: SeatAllocationRM,
    ): SeatAllocationFormState {
        return copy(
//            student = student,
//            office = office,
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

    fun bindOffice(
        office: OfficeRM?
    ): SeatAllocationFormState {
        if (office?.id == officeId) {
            return this;
        }

        Timber.d("#allocation bindOffice selectedShiftIds: $selectedShiftIds")

        val newSelectedShiftIds =
            selectedShiftIds.filter { office?.shiftIds?.contains(it) ?: false }
        return copy(

            officeId = office?.id,
            seatNumber = if (office?.totalSeat != null && seatNumber != null && office.totalSeat > seatNumber) seatNumber else null,

            selectedShiftIds = newSelectedShiftIds,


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

    fun resetSeatSelections(): SeatAllocationFormState {

        var result = this;



        if (initialOfficeId != null) {
            result = copy(

                officeId = initialOfficeId,
                seatNumber = null,
                selectedShiftIds = emptyList(),


                )

        }
        return result.setSelections(initialShiftToSeat)
    }


    fun setSelections(selectedShiftToSeats: List<Pair<Int, Int>>): SeatAllocationFormState {

        Timber.d("setSelections : ${selectedShiftToSeats.toString()}")

        val seatNumber = selectedShiftToSeats.firstOrNull()?.second;
        if (seatNumber == null) {
            return copy(
                selectedShiftIds = emptyList(),
                seatNumber = null
            )
        }
        return copy(
            selectedShiftIds = selectedShiftToSeats.filter { it.second == seatNumber }
                .map { it.first },
            seatNumber = seatNumber
        )

    }

    fun getShiftsWithSeatSelections(): List<Pair<Int, Int>> {
        if (seatNumber == null) {
            return emptyList()
        }

        Timber.d("#allocation getShiftsWithSeatSelections: ${selectedShiftIds}")

        return selectedShiftIds.map { it to seatNumber }

    }

    fun toggleAutoDeallocation(autoDeallocation: Boolean): SeatAllocationFormState {
        return copy(
            autoDeallocation = autoDeallocation
        )
    }

    fun setValidTo(validTo: Date?): SeatAllocationFormState {
        return copy(
            validTo = validTo,
            autoDeallocation = if (validTo == null) false else autoDeallocation
        )
    }


}