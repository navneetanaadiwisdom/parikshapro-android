package com.parikshapro.library.types.branch.owner

import android.os.Parcelable
import com.parikshapro.library.types.students.StudentRM
import com.squareup.moshi.JsonClass
import kotlinx.parcelize.Parcelize

/**
 * Display-only student details for a join library request.
 * Intentionally omits any ID because [OWStudentAppProfileRM.id] is not a library [StudentRM.id].
 */
@Parcelize
data class OWJoinLibraryDisplayStudent(
    val firstName: String,
    val lastName: String? = null,
    val emailId: String? = null,
    val contact: String? = null,
    val photoPath: String? = null
) : Parcelable {
    fun getFirstAndLastName(): String {
        return listOfNotNull(
            firstName.takeIf { it.isNotBlank() },
            lastName?.takeIf { it.isNotBlank() }
        ).joinToString(" ")
    }

    fun getContactInfo(): String {
        return listOfNotNull(
            contact?.takeIf { it.isNotBlank() },
            emailId?.takeIf { it.isNotBlank() }
        ).joinToString(" ")
    }
}

/**
 * Created by Niraj Agent on 26-08-2026
 *
 * Represents a student's request to join a library from the admin perspective.
 */
@Parcelize
@JsonClass(generateAdapter = true)
data class OWJoinLibraryRequestRM(
    val id: Int? = null,
    val userId: Int? = null,
    val tenantId: String? = null,
    val status: String? = null,
    val firstName: String? = null,
    val lastName: String? = null,
    val emailId: String? = null,
    val contact: String? = null,
    val canCopyProfile: Boolean? = null,
    val studentAppProfile: OWStudentAppProfileRM? = null,
    val student: StudentRM? = null // Populated with library student details after approval
) : Parcelable {

    val displayStudent: OWJoinLibraryDisplayStudent?
        get() {
            student?.let {
                return OWJoinLibraryDisplayStudent(
                    firstName = it.firstName,
                    lastName = it.lastName,
                    emailId = it.emailId,
                    contact = it.contact,
                    photoPath = it.photoPath
                )
            }
            val profile = studentAppProfile
            val resolvedFirstName = profile?.firstName?.takeIf { it.isNotBlank() } ?: firstName
            val resolvedLastName = profile?.lastName?.takeIf { it.isNotBlank() } ?: lastName
            val resolvedEmail = profile?.emailId?.takeIf { it.isNotBlank() } ?: emailId
            val resolvedContact = profile?.contact?.takeIf { it.isNotBlank() } ?: contact
            val resolvedPhoto = profile?.photoPath?.takeIf { it.isNotBlank() }

            if (resolvedFirstName.isNullOrBlank() &&
                resolvedLastName.isNullOrBlank() &&
                resolvedEmail.isNullOrBlank() &&
                resolvedContact.isNullOrBlank() &&
                resolvedPhoto.isNullOrBlank()
            ) {
                return null
            }

            return OWJoinLibraryDisplayStudent(
                firstName = resolvedFirstName ?: "",
                lastName = resolvedLastName,
                emailId = resolvedEmail,
                contact = resolvedContact,
                photoPath = resolvedPhoto
            )
        }
}
