package com.parikshapro.library.data.dummy

import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.ui.pages.offices.edit.forms.OfficeAddressFormState
import com.parikshapro.library.ui.pages.offices.edit.forms.OfficeInfoFormState


/**
 * Created by Niraj on 2/07/2025
 */
object DummyDataOffice {


    val OFFICE =  OfficeRM(
        id = 92,
        name = "off1",
        address = "Patna city",
        city = "patna",
        state = "Bihar",
        zipcode = "800008",
        country = "India",
        officeManager = "off1M",
        totalSeat = 20,
        shiftIds = listOf(204, 205),
        isActive = true,
        shifts = listOf(
            ShiftRM(
                id = 204,
//                officeId = null,
                shiftName = "dsds",
                startTime = "09:53",
                endTime = "04:53",
                amountPerMonth = 500.00,
                isActive = true
            ),
            ShiftRM(
                id = 205,
//                officeId = null,
                shiftName = "ewd",
                startTime = "23:25",
                endTime = "17:25",
                amountPerMonth = 400.00,
                isActive = true
            )
        ),
        totalLocker = 32,
        lockerFee = 100.00,
        registrationFee = 100.00
    )


     val FORM_ADDRESS = OfficeAddressFormState(
        address = "Patna city",
        city = "patna",
        state = "Bihar",
        zipcode = "800008",
        country = "India",
        usernameError = null,
        isEnabled = true,
        submissionSuccess = false
    )

    val FORM_INFO = OfficeInfoFormState(

        name = "Common Library",
        officeManager = "Hari Sadu",
        totalSeats = 100,
        selectedShiftIds = setOf(204),
        lockerEnabled = true,
        shifts = listOf(
            ShiftRM(
                id = 204,
//                officeId = null,
                shiftName = "Morning",
                startTime = "08:00",
                endTime = "10:00",
                amountPerMonth = 500.0,
                isActive = true
            ),
            ShiftRM(
                id = 205,
//                officeId = null,
                shiftName = "Evening",
                startTime = "18:00",
                endTime = "23:00",
                amountPerMonth = 1000.0,
                isActive = true
            )
        ),
        usernameError = null,
        isEnabled = true,
        submissionSuccess = false
    )


}