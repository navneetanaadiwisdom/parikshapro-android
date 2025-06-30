package com.parikshapro.library.ui.pages.offices.edit.forms

import com.parikshapro.library.types.shifts.ShiftRM


/**
 * Created by Niraj on 30/06/2025
 */
data class OfficeInfoFormState(
    val name: String ="", // "off1",
    val officeManager: String ="", // "off1M",
    val totalSeats: Int? = null,
    val selectedShiftIds:  Set<Int> = emptySet(),
    val shifts: List<ShiftRM> = emptyList(),
    val usernameError: String? = null,
    val isEnabled: Boolean = false,
    val submissionSuccess: Boolean = false
) {
}