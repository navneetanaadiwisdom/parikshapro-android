package com.parikshapro.library.ui.owner.pages.allocations.lockers.edit.forms

import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.remote.api.parts.locker_allocations.dto.LockerAllocationEditDto
import com.parikshapro.library.types.branch.owner.OWLockerRequestRM
import com.parikshapro.library.types.locker.LockerAllocationRM
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.utils.UtilDate.fromIsoToDateOrNull
import com.parikshapro.library.utils.UtilDate.toIsoStringOrNull
import timber.log.Timber
import java.util.Date

/**
 * Created by Niraj Agent on 01-09-2026
 */
data class OWLockerAllocationFormState(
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
    fun setInitialArgs(lockerNumber: Int): OWLockerAllocationFormState {
        return copy(
            lockerNumber = lockerNumber,
            initialLocker = lockerNumber
        )
    }

    fun setInitialStudentIdArg(studentId: Int): OWLockerAllocationFormState {
        return copy(
            initialStudentId = studentId,
            studentId = studentId
        )
    }

    fun setInitialOfficeIdArg(officeId: Int): OWLockerAllocationFormState {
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
        return initialAllocationId != null && (lockerNumber == null)
    }

    fun canResetLockerToInitial(): Boolean {
        return lockerNumber != initialLocker || (initialOfficeId != null && initialOfficeId != officeId)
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

    fun bind(locker: LockerAllocationRM): OWLockerAllocationFormState {
        return copy(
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

    fun bindRequest(request: OWLockerRequestRM): OWLockerAllocationFormState {
        val resolvedStudentId = request.studentId ?: studentId
        val isRemove = request.requestType == DataConstants.LockerAllocationRequest.TYPE_REMOVE

        val officeId = if (isRemove) officeId else (request.requestedOfficeId ?: request.currentOfficeId ?: officeId)
        val lockerNumber = if (isRemove) null else (request.requestedLockerNumber ?: request.currentLockerNumber ?: lockerNumber)

        return copy(
            studentId = resolvedStudentId,
            initialStudentId = initialStudentId ?: resolvedStudentId,
            officeId = officeId,
            lockerNumber = lockerNumber,
            validFrom = request.validFrom.fromIsoToDateOrNull() ?: validFrom,
            validTo = request.validTo.fromIsoToDateOrNull() ?: validTo,
            initialOfficeId = initialOfficeId ?: officeId,
            initialLocker = lockerNumber ?: initialLocker
        )
    }

    fun bindOffice(office: OfficeRM?): OWLockerAllocationFormState {
        if (office?.id == officeId) return this
        return copy(
            officeId = office?.id,
            lockerNumber = null
        )
    }

    fun toDto(): LockerAllocationEditDto? {
        if (!isValid()) return null
        return LockerAllocationEditDto(
            studentId = studentId!!,
            officeId = officeId!!,
            lockerNumber = lockerNumber!!,
            validFrom = validFrom?.toIsoStringOrNull(),
            validTo = validTo?.toIsoStringOrNull(),
        )
    }

    fun resetLockerSelections(): OWLockerAllocationFormState {
        var result = this
        if (initialOfficeId != null) {
            result = copy(
                officeId = initialOfficeId,
                lockerNumber = null
            )
        }
        return result.setSelections(initialLocker)
    }

    fun setSelections(selectedLocker: Int?): OWLockerAllocationFormState {
        return copy(lockerNumber = selectedLocker)
    }

    fun getLockerSelections(): Int? = lockerNumber
}
