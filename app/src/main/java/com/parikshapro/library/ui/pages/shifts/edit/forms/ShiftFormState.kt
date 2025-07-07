package com.parikshapro.library.ui.pages.shifts.edit.forms

import com.parikshapro.library.types.datetime.DateTimeEntity
import com.parikshapro.library.types.shifts.ShiftRM


/**
 * Created by Niraj on 7/07/2025
 */
data class ShiftFormState(
    val shiftName: String ="", // "off1",
    val amountPerMonth: Double? = null,
    val startTime: DateTimeEntity? =null,
    val endTime: DateTimeEntity? =null,
    val shift: ShiftRM? = null,

    val usernameError: String? = null,
    val isEnabled: Boolean = false,
    val submissionSuccess: Boolean = false
) {

    /*
    {"id":204,"officeId":92,"shiftName":"dsds","startTime":"09:53","endTime":"04:53","amountPerMonth":400,"isActive":true}

     */
}