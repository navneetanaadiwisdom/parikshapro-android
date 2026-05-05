package com.parikshapro.library.types.students

import android.os.Parcelable
import com.squareup.moshi.JsonClass
import kotlinx.parcelize.Parcelize

/**
 * Created by Niraj on 8/07/2025
 */
@Parcelize
@JsonClass(generateAdapter = true)
data class StudentExportedRM(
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
    val registrationDate: String?,
    val exam: String?,
    val guardianName: String?,
    val relation: String?,
    val educationalQualification: String?,
    val bloodGroup: String?,
    val guardianEmergencyContact: String?,
    val status: String
) : Parcelable {

    fun getFullName(): String {
        return listOfNotNull(firstName, middleName?.takeIf { it.isNotBlank() }, lastName?.takeIf { it.isNotBlank() })
            .joinToString(" ")
    }

    fun getFirstAndLastName(): String {
        return listOfNotNull(firstName, lastName?.takeIf { it.isNotBlank() })
            .joinToString(" ")
    }

    fun sameAsContact(): Boolean {
        return whatsAppContact == contact && contact?.isNotBlank() == true
    }

    fun getContactInfo(): String {
        return listOfNotNull(contact, emailId?.takeIf { it.isNotBlank() })
            .joinToString(" ")
    }
}
