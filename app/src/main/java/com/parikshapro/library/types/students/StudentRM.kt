package com.parikshapro.library.types.students

import android.os.Parcelable
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.types.locker.LockerAllocationRM
import com.parikshapro.library.types.seats.SeatAllocationRM
import com.squareup.moshi.JsonClass
import kotlinx.parcelize.Parcelize


/**
 * Created by Niraj on 8/07/2025
 */
@Parcelize
@JsonClass(generateAdapter = true)
data class StudentRM(
    val id: Int,
    val firstName: String,
    val middleName: String?,
    val lastName: String?,
    val emailId: String?,
    val contact: String?,
    val gender: String?,
    val whatsAppContact: String?,
    val photoPath: String?,
    val signaturePath: String?,
    val govtIdPath: String?,
    val address: String?,
    val city: String?,
    val state: String?,
    val country: String?,
    val zipcode: String?,
    val registrationDate: String?, // or LocalDateTime if you're parsing
    val exam: String?,
    val guardianName: String?,
    val relation: String?,
    val educationalQualification: String?,
    val bloodGroup: String?,
    val guardianEmergencyContact: String?,
    val status: String,
//    val officeId: Int?, // TODO always null
    val seatAllocation: SeatAllocationRM?,
    val lockerAllocation: LockerAllocationRM?
) : Parcelable {


    fun isDeleted(): Boolean {
        return  status == DataConstants.Student.STATUS_DELETED
    }
    fun getFullName(): String {
        return listOfNotNull(firstName, middleName?.takeIf { it.isNotBlank() }, lastName?.takeIf { it.isNotBlank() })
            .joinToString(" ")
    }

    fun getFirstAndLastName(): String {
        return listOfNotNull(firstName, lastName?.takeIf { it.isNotBlank() })
            .joinToString(" ")
    }

    fun sameAsContact(): Boolean{
        return whatsAppContact==contact && contact?.isNotBlank()== true
    }

    fun getContactInfo(): String {
        return listOfNotNull(contact, emailId?.takeIf { it.isNotBlank() })
            .joinToString(" ")
    }




}