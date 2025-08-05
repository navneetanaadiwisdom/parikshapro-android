package com.parikshapro.library.ui.pages.offices.edit.forms

import com.parikshapro.library.data.remote.api.parts.offices.dto.OfficeEditDto
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.shifts.ShiftRM
import timber.log.Timber


/**
 * Created by Niraj on 30/06/2025
 */
data class OfficeInfoFormState(
    val name: String = "", // "off1",
    val officeManager: String = "", // "off1M",
    val totalSeats: Int? = null,
    val registrationFee: Double? = null,

    val selectedShiftIds: Set<Int> = emptySet(),
    val shifts: List<ShiftRM> = emptyList(),

    val lockerEnabled: Boolean = false,
    val totalLocker: Int? = null,
    val lockerFee: Double? = null,

    val usernameError: String? = null,
    val isEnabled: Boolean = false,
    val submissionSuccess: Boolean = false
) {

    fun isValid(): Boolean {
        return name.isNotBlank() && officeManager.isNotBlank() && totalSeats != null && registrationFee != null
    }

    fun isModified(office: OfficeRM?): Boolean {
        Timber.d("#100 isModified ${lockerEnabled} ${office?.lockerFee} ${office?.totalLocker}")
        return office?.let { it ->
            name != (it.name ?: "") ||
                    officeManager != (it.officeManager ?: "") ||
                    totalSeats != it.totalSeat ||
                    registrationFee != it.registrationFee ||
                    lockerFee != it.lockerFee ||
                    totalLocker != it.totalLocker ||
                    (lockerEnabled && (it.lockerFee == null || it.totalLocker == null)) ||
                    (!lockerEnabled && (it.lockerFee != null || it.totalLocker != null))

//                                ||
//                                state.selectedShiftIds != office.shiftIds.toSet()
        } ?: true
    }

    fun bind(office: OfficeRM): OfficeInfoFormState {
        return copy(
            name = office.name ?: "",
            totalSeats = office.totalSeat,
            registrationFee = office.registrationFee,
            officeManager = office.officeManager ?: "",
//            selectedShiftIds = office.shiftIds?.toSet() ?: setOf(),
//            shifts = office.shifts ?: listOf(),
            lockerEnabled = office.lockerFee != null || office.totalLocker != null,
            totalLocker = office.totalLocker,
            lockerFee = office.lockerFee
        )
    }

    fun toDto(): OfficeEditDto {

        return OfficeEditDto(
            name = name.trimEnd().ifBlank { null },
            totalSeat = totalSeats,
            registrationFee = registrationFee,
            officeManager = officeManager.trimEnd().ifBlank { null },
            exClearTotalLocker = !lockerEnabled,
            totalLocker = totalLocker,
            lockerFee = lockerFee,


            )
    }
}