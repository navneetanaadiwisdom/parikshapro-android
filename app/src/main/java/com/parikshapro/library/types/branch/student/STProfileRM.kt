package com.parikshapro.library.types.branch.student

import android.os.Parcelable
import com.parikshapro.library.data.DataConstants
import com.squareup.moshi.JsonClass
import kotlinx.parcelize.Parcelize

/**
 * Created by Niraj Agent on 16-09-2026
 */
@Parcelize
@JsonClass(generateAdapter = true)
data class STProfileRM(
    val id: Int? = null,
    val userId: Int? = null,
    val firstName: String? = null,
    val middleName: String? = null,
    val lastName: String? = null,
    val emailId: String? = null,
    val contact: String? = null,
    val gender: String? = null,
    val whatsAppContact: String? = null,
    val photoPath: String? = null,
    val signaturePath: String? = null,
    val govtIdPath: String? = null,
    val address: String? = null,
    val city: String? = null,
    val state: String? = null,
    val country: String? = null,
    val zipcode: String? = null,
    val exam: String? = null,
    val guardianName: String? = null,
    val relation: String? = null,
    val educationalQualification: String? = null,
    val bloodGroup: String? = null,
    val guardianEmergencyContact: String? = null,
    val status: String? = null,
    val registrationDate: String? = null
) : Parcelable {

    fun getFullName(): String {
        return listOfNotNull(
            firstName?.takeIf { it.isNotBlank() },
            middleName?.takeIf { it.isNotBlank() },
            lastName?.takeIf { it.isNotBlank() }
        ).joinToString(" ")
    }

    fun getContactInfo(): String {
        return listOfNotNull(
            contact?.takeIf { it.isNotBlank() },
            emailId?.takeIf { it.isNotBlank() }
        ).joinToString(", ")
    }
}
