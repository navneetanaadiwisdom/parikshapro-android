package com.parikshapro.library.data.dummy

import com.parikshapro.library.types.locker.LockerAllocationRM
import com.parikshapro.library.types.seats.SeatAllocationRM
import com.parikshapro.library.types.students.StudentRM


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
        officeId = 92,
        seatAllocation = SeatAllocationRM(
            seatAllocationId = 753,
            studentId = 962,
            officeId = 92,
            shiftId = "204",
            seatNumber = 4,
            validTo = null,
            validFrom = null,
            isActive = true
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
        officeId = 92,
        seatAllocation = null,
        lockerAllocation = null
    )

}