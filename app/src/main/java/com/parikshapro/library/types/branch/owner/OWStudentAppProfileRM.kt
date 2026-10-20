package com.parikshapro.library.types.branch.owner

import android.os.Parcelable
import com.squareup.moshi.JsonClass
import kotlinx.parcelize.Parcelize

/**
 * Created by Niraj Agent on 20-10-2026
 */
@Parcelize
@JsonClass(generateAdapter = true)
data class OWStudentAppProfileRM(
    val id: Int? = null,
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
    val registrationDate: String? = null,
    val exam: String? = null,
    val guardianName: String? = null,
    val relation: String? = null,
    val educationalQualification: String? = null,
    val bloodGroup: String? = null,
    val guardianEmergencyContact: String? = null,
    val status: String? = null,
    val officeId: Int? = null
) : Parcelable
