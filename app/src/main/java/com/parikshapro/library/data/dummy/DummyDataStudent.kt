package com.parikshapro.library.data.dummy

import com.parikshapro.library.types.locker.LockerAllocationRM
import com.parikshapro.library.types.seats.SeatAllocationRM
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.ui.pages.offices.edit.forms.OfficeAddressFormState
import com.parikshapro.library.ui.pages.offices.edit.forms.OfficeInfoFormState
import com.parikshapro.library.ui.pages.students.edit.forms.StudentAddressFormState
import com.parikshapro.library.ui.pages.students.edit.forms.StudentDocumentFormState
import com.parikshapro.library.ui.pages.students.edit.forms.StudentInfoFormState
import java.util.Date


/**
 * Created by Niraj on 9/07/2025
 */
object DummyDataStudent {


    val STUDENT = StudentRM(
        id = 962,
        firstName = "Ankit",
        middleName = "Kumar",
        lastName = "Singh",
        emailId = "ankit.singh@example.com",
        contact = "9876543210",
        gender = "MALE",
        whatsAppContact = "9876543210",
        photoPath = "lib123/library/user/photo/images/1126/08-Jul-2025/138_lotuses-6496702_1280.jpg",
        signaturePath = null,
        govtIdPath = null,
        address = "123, Library Street",
        city = "Patna",
        state = "Bihar",
        country = "India",
        zipcode = "800001",
        registrationDate = "2025-06-02T18:30:00.000+0000",
        exam = "BA",
        guardianName = "Rakesh Singh",
        relation = "Father",
        educationalQualification = "BA",
        bloodGroup = "A+",
        guardianEmergencyContact = "9876543210",
        status = "NEW",
//        officeId = 92,
        seatAllocation = SeatAllocationRM(
            seatAllocationId = 753,
            studentId = 962,
            officeId = 92,
            shiftId = "204",
            seatNumber = 4,
            validTo = null,
            validFrom = null,
            isActive = true,
            autoDeallocation = false
        ),
        lockerAllocation = LockerAllocationRM(
            lockerAllocationId = 90,
            studentId = 962,
            officeId = 92,
            lockerNumber = 1,
            validTo = null,
            validFrom = null,
            isActive = true
        )
    )

    val STUDENT_LOCKER_ALLOCATION = StudentRM(
        id = 962,
        firstName = "Ankit",
        middleName = "Kumar",
        lastName = "Singh",
        emailId = "ankit.singh@example.com",
        contact = "9876543210",
        gender = "MALE",
        whatsAppContact = "9876543210",
        photoPath = "lib123/library/user/photo/images/1126/08-Jul-2025/138_lotuses-6496702_1280.jpg",
        signaturePath = null,
        govtIdPath = null,
        address = "123, Library Street",
        city = "Patna",
        state = "Bihar",
        country = "India",
        zipcode = "800001",
        registrationDate = "2025-06-02T18:30:00.000+0000",
        exam = "BA",
        guardianName = "Rakesh Singh",
        relation = "Father",
        educationalQualification = "BA",
        bloodGroup = "A+",
        guardianEmergencyContact = "9876543210",
        status = "NEW",
//        officeId = 92,
        seatAllocation = null,
        lockerAllocation = LockerAllocationRM(
            lockerAllocationId = 90,
            studentId = 962,
            officeId = 92,
            lockerNumber = 1,
            validTo = null,
            validFrom = null,
            isActive = true
        )
    )

    val STUDENT_NO_ALLOCATION = StudentRM(
        id = 962,
        firstName = "Ankit",
        middleName = "Kumar",
        lastName = "Singh",
        emailId = "ankit.singh@example.com",
        contact = "9876543210",
        gender = "MALE",
        whatsAppContact = "9876543210",
        photoPath = "lib123/library/user/photo/images/1126/08-Jul-2025/138_lotuses-6496702_1280.jpg",
        signaturePath = null,
        govtIdPath = null,
        address = "123, Library Street",
        city = "Patna",
        state = "Bihar",
        country = "India",
        zipcode = "800001",
        registrationDate = "2025-06-02T18:30:00.000+0000",
        exam = "BA",
        guardianName = "Rakesh Singh",
        relation = "Father",
        educationalQualification = "BA",
        bloodGroup = "A+",
        guardianEmergencyContact = "9876543210",
        status = "NEW",
//        officeId = 92,
        seatAllocation = null,
        lockerAllocation = null
    )


    val FORM_INFO = StudentInfoFormState(

        firstName = "Sonu",
        middleName = "",
        lastName = "Nigam",
        emailId = "nigam@gmail.com",
        contact = "9840283946",
        contactCode = "+91",
        whatsAppContact = "9840283946",
        whatsAppContactCode =  "+91",
        sameAsContact = true,
        gender = "Male",
        registrationDate = Date(), // current date
        exam = "CAT",
        photoPath = null,
        isEnabled = true,
        submissionSuccess = false
    )

    val FORM_ADDRESS = StudentAddressFormState(
        address = "Patna city",
        city = "patna",
        state = "Bihar",
        zipcode = "800008",
        country = "India",
        usernameError = null,
        isEnabled = true,
        submissionSuccess = false
    )

    val FORM_DOCUMENT = StudentDocumentFormState(
        signaturePath = "lib123/library/user/signature/images/1126/17-Jul-2025/913_lotuses-6496702_1280.jpg",
        isEnabled = true,
        submissionSuccess = false
    )

    val STUDENTS = listOf(STUDENT, STUDENT_LOCKER_ALLOCATION, STUDENT_NO_ALLOCATION)

}