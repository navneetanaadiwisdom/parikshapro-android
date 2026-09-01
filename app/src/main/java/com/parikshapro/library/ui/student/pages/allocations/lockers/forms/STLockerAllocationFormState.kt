package com.parikshapro.library.ui.student.pages.allocations.lockers.forms

import com.parikshapro.library.data.remote.api.branch.student.allocations.dto.STLockerRemoveDto
import com.parikshapro.library.data.remote.api.branch.student.allocations.dto.STLockerRequestDto
import com.parikshapro.library.types.branch.student.STTenantRM
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.utils.UtilDate.fromIsoToDateOrNull
import com.parikshapro.library.utils.UtilDate.toIsoStringOrNull
import timber.log.Timber
import java.util.Date

/**
 * Created by Niraj Agent on 01-09-2026
 */
data class STLockerAllocationFormState(
    val studentId: Int? = null,
    val tenantId: String? = null,
    val officeId: Int? = null,
    val lockerNumber: Int? = null,
    val validFrom: Date? = null,
    val validTo: Date? = null,

    val initialOfficeId: Int? = null,
    val initialLockerNumber: Int? = null,

    val isEnabled: Boolean = false,
    val submissionSuccess: Boolean = false
) {
    fun isValid(): Boolean {
        return studentId != null &&
                tenantId != null &&
                officeId != null &&
                lockerNumber != null &&
                validFrom != null
    }

    fun isModified(currentTenant: STTenantRM?): Boolean {
        val currentLocker = currentTenant?.lockerAllocation
        return currentLocker?.let {
            officeId != it.office?.id ||
                    lockerNumber != it.lockerNumber ||
                    it.validFrom.fromIsoToDateOrNull()?.time != validFrom?.time ||
                    it.validTo.fromIsoToDateOrNull()?.time != validTo?.time
        } ?: true
    }

    fun bind(tenant: STTenantRM, studentId: Int? = null): STLockerAllocationFormState {
        val locker = tenant.lockerAllocation
        val lockerNumber = locker?.lockerNumber
        
        Timber.d("bind: tenantId=${tenant.tenantId}, officeId=${locker?.office?.id}, lockerNumber=$lockerNumber")
        
        return copy(
            studentId = studentId ?: tenant.lockerAllocation?.studentId,
            tenantId = tenant.tenantId,
            officeId = locker?.office?.id,
            lockerNumber = lockerNumber,
            validFrom = locker?.validFrom.fromIsoToDateOrNull() ?: Date(),
            validTo = locker?.validTo.fromIsoToDateOrNull(),
            initialOfficeId = locker?.office?.id,
            initialLockerNumber = lockerNumber
        )
    }

    fun bindOffice(office: OfficeRM?): STLockerAllocationFormState {
        if (office?.id == officeId) return this
        
        Timber.d("bindOffice: newOfficeId=${office?.id}")
        
        return copy(
            officeId = office?.id,
            lockerNumber = null
        )
    }

    fun toBookDto(): STLockerRequestDto {
        return STLockerRequestDto(
            tenantId = tenantId,
            studentId = studentId,
            requestedOfficeId = officeId,
            requestedLockerNumber = lockerNumber,
            validFrom = validFrom?.toIsoStringOrNull()?.substringBefore("T"),
            validTo = validTo?.toIsoStringOrNull()?.substringBefore("T")
        )
    }

    fun toChangeDto(): STLockerRequestDto {
        return STLockerRequestDto(
            tenantId = tenantId,
            studentId = studentId,
            requestedOfficeId = officeId,
            requestedLockerNumber = lockerNumber,
            validFrom = validFrom?.toIsoStringOrNull()?.substringBefore("T"),
            validTo = validTo?.toIsoStringOrNull()?.substringBefore("T")
        )
    }

    fun toRemoveDto(): STLockerRemoveDto {
        return STLockerRemoveDto(
            tenantId = tenantId,
            studentId = studentId
        )
    }

    fun setLockerSelection(selectedLocker: Int?): STLockerAllocationFormState {
        Timber.d("setLockerSelection: $selectedLocker")
        return copy(
            lockerNumber = selectedLocker
        )
    }

    fun resetLockerSelections(): STLockerAllocationFormState {
        var result = this
        if (initialOfficeId != null) {
            result = copy(
                officeId = initialOfficeId,
                lockerNumber = initialLockerNumber
            )
        }
        return result
    }
}
