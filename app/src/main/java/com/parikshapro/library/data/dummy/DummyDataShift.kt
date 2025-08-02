package com.parikshapro.library.data.dummy

import com.parikshapro.library.types.datetime.DateTimeEntity
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.ui.pages.offices.edit.forms.OfficeAddressFormState
import com.parikshapro.library.ui.pages.offices.edit.forms.OfficeInfoFormState
import com.parikshapro.library.ui.pages.shifts.edit.forms.ShiftFormState


/**
 * Created by Niraj on 7/07/2025
 */
object DummyDataShift {

    val FORM_EDIT = ShiftFormState(
        shiftName = "Evening",
        startTime = DateTimeEntity(hour = 12, 30),
        endTime = DateTimeEntity(hour = 19, 30),
        amountPerMonth = 1200.0,
        usernameError = null,
        isEnabled = true,
        submissionSuccess = false
    )

    val SHIFTS = listOf(
        ShiftRM(
            id = 204,
//            officeId = null,
            shiftName = "dsds",
            startTime = "06:53",
            endTime = "10:53",
            amountPerMonth = 400.00,
            isActive = true
        ),
        ShiftRM(
            id = 205,
//            officeId = null,
            shiftName = "ewd",
            startTime = "23:25",
            endTime = "17:25",
            amountPerMonth = 400.00,
            isActive = true
        )
    )

}