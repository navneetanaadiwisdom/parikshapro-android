package com.parikshapro.library.types.branch.owner

import android.os.Parcelable
import com.parikshapro.library.types.students.StudentRM
import com.squareup.moshi.JsonClass
import kotlinx.parcelize.Parcelize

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
    val student: StudentRM? = null // Enriched with student details for the UI
) : Parcelable {

    fun toStudentRM(): StudentRM? {
        val profile = studentAppProfile

        val localId =profile?.id ?: userId ?: return null
        return StudentRM(
            id = localId,
            firstName = profile?.firstName?.takeIf { it.isNotBlank() } ?: firstName ?: "",
            middleName = profile?.middleName,
            lastName = profile?.lastName ?: lastName,
            emailId = profile?.emailId ?: emailId,
            contact = profile?.contact ?: contact,
            gender = profile?.gender,
            whatsAppContact = profile?.whatsAppContact ?: profile?.contact ?: contact,
            photoPath = profile?.photoPath,
            signaturePath = profile?.signaturePath,
            govtIdPath = profile?.govtIdPath,
            address = profile?.address,
            city = profile?.city,
            state = profile?.state,
            country = profile?.country,
            zipcode = profile?.zipcode,
            registrationDate = profile?.registrationDate,
            exam = profile?.exam,
            guardianName = profile?.guardianName,
            relation = profile?.relation,
            educationalQualification = profile?.educationalQualification,
            bloodGroup = profile?.bloodGroup,
            guardianEmergencyContact = profile?.guardianEmergencyContact,
            status = profile?.status ?: status ?: "PENDING",
            seatAllocation = null,
            lockerAllocation = null
        )
    }

    val displayStudent: StudentRM?
        get() = student ?: toStudentRM()
}
