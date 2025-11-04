package com.parikshapro.library.ui.pages.offices.edit.forms

import android.annotation.SuppressLint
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
    val registrationFee: Double? = 0.0,

    val selectedShiftIds: Set<Int> = emptySet(),
    val shifts: List<ShiftRM> = emptyList(),

    val lockerEnabled: Boolean = false,
    val totalLocker: Int? = null,
    val lockerFee: Double? = null,

    val office: OfficeRM? = null,
    val usernameError: String? = null,
    val isEnabled: Boolean = false,
    val submissionSuccess: Boolean = false
) {

    fun isValid(): Boolean {
        return name.isNotBlank() && officeManager.isNotBlank() && totalSeats != null && registrationFee != null
    }

    @SuppressLint("BinaryOperationInTimber")
    fun isModified(office: OfficeRM?): Boolean {

        office?.let { it ->
            Timber.d(
                "#100 isModified ${name != (it.name ?: "")} " +
                        "${officeManager != (it.officeManager ?: "")} " +
                        "${totalSeats != it.totalSeat}" +
                        "${registrationFee != it.registrationFee}" +
                        "${lockerFee != it.lockerFee}" +
                        "${totalLocker != it.totalLocker}" +
                        "${(lockerEnabled && (it.lockerFee == null || it.totalLocker == null))}" +
                        "${(!lockerEnabled && (it.lockerFee != null || it.totalLocker != null))}"
            )
        }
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
        } ?: false
    }

    fun bind(office: OfficeRM): OfficeInfoFormState {
        return copy(
            office = office,
            name = office.name ?: "",
            totalSeats = office.totalSeat,
            registrationFee = office.registrationFee ?: 0.0,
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

    fun resetDto(): OfficeInfoFormState {

        return if (this.office != null) {
            bind(this.office)
        } else {
            OfficeInfoFormState()
        }
    }
}