package com.parikshapro.library.ui.pages.allocations.locker.edit.forms

import com.parikshapro.library.data.remote.api.parts.locker_allocations.dto.LockerAllocationEditDto
import com.parikshapro.library.types.locker.LockerAllocationRM
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.payments.PaymentRM
import com.parikshapro.library.ui.pages.allocations.seats.edit.forms.SeatAllocationFormState
import com.parikshapro.library.utils.UtilDate.fromIsoToDateOrNull
import com.parikshapro.library.utils.UtilDate.toIsoStringOrNull

import timber.log.Timber
import java.util.Date


/**
 * Created by Niraj on 27-08-2025
 */
data class LockerAllocationFormState(
//    val student: StudentRM? = null,
//    val office: OfficeRM? = null,
    val studentId: Int? = null,
    val officeId: Int? = null,
    val lockerNumber: Int? = null,
    val validFrom: Date? = null,
    val validTo: Date? = null,
    val initialAllocationId: Int? = null,
    val initialStudentId: Int? = null,
    val initialOfficeId: Int? = null,
    val initialLocker: Int? = null,

    val isEnabled: Boolean = false,
    val isDeleteEnabled: Boolean = false,
    val submissionSuccess: Boolean = false
) {
    fun setInitialArgs(
        lockerNumber: Int
    ): LockerAllocationFormState {
        return copy(
            lockerNumber = lockerNumber,
            initialLocker = lockerNumber
        )
    }

    fun setInitialStudentIdArg(studentId: Int): LockerAllocationFormState {
        return copy(
            initialStudentId = studentId,
            studentId = studentId
        )
    }

    fun setInitialOfficeIdArg(officeId: Int): LockerAllocationFormState {
        return copy(
            initialOfficeId = officeId,
            officeId = officeId
        )
    }

    fun isValid(): Boolean {
        return studentId != null &&
                officeId != null &&
                lockerNumber != null
    }


    fun isForDelete(): Boolean {
        return initialAllocationId != null &&
                (lockerNumber == null)
    }

    fun canResetLockerToInitial(): Boolean {
        var needToChange = false;

        if (lockerNumber != initialLocker) {
            needToChange = true
        }
        if (initialOfficeId != null && initialOfficeId != officeId) {
            needToChange = true
        }
        if (needToChange) {
            return true;
        }
        return false;

    }


    fun isModified(locker: LockerAllocationRM?): Boolean {
        return locker?.let {
            studentId != initialStudentId ||
                    officeId != it.officeId ||
                    lockerNumber != it.lockerNumber ||
                    it.validFrom.fromIsoToDateOrNull()?.time != validFrom?.time ||
                    it.validTo.fromIsoToDateOrNull()?.time != validTo?.time
        } ?: true
    }

    fun bind(
        locker: LockerAllocationRM,
    ): LockerAllocationFormState {
        return copy(
//            student = student,
//            office = office,
            initialAllocationId = locker.lockerAllocationId,
            initialStudentId = locker.studentId,
            studentId = locker.studentId,
            officeId = locker.officeId,
            lockerNumber = locker.lockerNumber,
            initialLocker = locker.lockerNumber,
            validFrom = locker.validFrom.fromIsoToDateOrNull(),
            validTo = locker.validTo.fromIsoToDateOrNull(),
        )
    }

    fun bindOffice(
        office: OfficeRM?
    ): LockerAllocationFormState {
        if (office?.id == officeId) {
            return this;
        }
//        Timber.d("#allocation bindOffice")

        return copy(
            officeId = office?.id,
            lockerNumber = null,
        )
    }


    fun toDto(): LockerAllocationEditDto? {
        if (!isValid()) return null
        if (lockerNumber == null) return null;

        return LockerAllocationEditDto(
            studentId = studentId!!,
            officeId = officeId!!,

            lockerNumber = lockerNumber,

            validFrom = validFrom?.toIsoStringOrNull(),
            validTo = validTo?.toIsoStringOrNull(),
        )
    }

    fun resetLockerSelections(): LockerAllocationFormState {

        var result = this;

        if (initialOfficeId != null) {
            result = copy(
                officeId = initialOfficeId,
                lockerNumber = null
            )

        }
        return result.setSelections(initialLocker)
    }


    fun setSelections(selectedLocker: Int?): LockerAllocationFormState {

        Timber.d("setSelections : ${selectedLocker.toString()}")

        if (selectedLocker == null) {
            return copy(

                lockerNumber = null
            )
        }
        return copy(
            lockerNumber = selectedLocker
        )

    }

    fun getLockerSelections(): Int? {
        if (lockerNumber == null) {
            return null
        }

        return lockerNumber

    }
}