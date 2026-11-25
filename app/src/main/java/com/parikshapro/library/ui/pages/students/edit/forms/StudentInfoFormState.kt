package com.parikshapro.library.ui.pages.students.edit.forms

import android.net.Uri
import com.parikshapro.library.data.remote.api.parts.students.dto.StudentEditDto
import com.parikshapro.library.types.branch.student.STProfileRM
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.utils.UtilDate.fromIsoToDateOrNull
import com.parikshapro.library.utils.UtilDate.readableDate
import com.parikshapro.library.utils.UtilDate.toIsoStringOrNull
import java.util.Date


/**
 * Created by Niraj on 15/07/2025
 */
data class StudentInfoFormState(
    val firstName: String = "",
    val middleName: String = "",
    val lastName: String = "",
    val emailId: String = "",
    val contact: String = "",
    val contactCode: String = "+91",
    val whatsAppContact: String = "",
    val whatsAppContactFromServer: String = "",

    val whatsAppContactCode: String = "+91",
    val sameAsContact: Boolean = true,

    val gender: String = "",
    val bloodGroup: String = "",
    val registrationDate: Date? = null,
    val exam: String = "",
    val educationalQualification: String = "",

    val photoPath: String? = null,
    val avatarUri: Uri? = null,
    val avatarSynced: Boolean = false,

    val isEnabled: Boolean = false,
    val submissionSuccess: Boolean = false
) {

    fun toggleSameAsContact(isSameAsContact: Boolean): StudentInfoFormState {

        return copy(
            sameAsContact = isSameAsContact,
            whatsAppContact = if (isSameAsContact) contact else whatsAppContactFromServer,

            )

    }


    fun isValid(): Boolean {
        return firstName.isNotBlank() &&
                contact.isNotBlank() &&
                gender.isNotBlank() &&
//                exam.isNotBlank() &&
                registrationDate != null
        // TODO add registrationDate validation
    }

    fun isModified(student: StudentRM?): Boolean {
        return student?.let {
            firstName != (it.firstName ?: "") ||
                    middleName != (it.middleName ?: "") ||
                    lastName != (it.lastName ?: "") ||
                    emailId != (it.emailId ?: "") ||
                    contact != (it.contact ?: "") ||
                    whatsAppContact != (it.whatsAppContact ?: "") ||
                    sameAsContact != it.sameAsContact() ||
                    gender != (it.gender ?: "") ||
                    bloodGroup != (it.bloodGroup ?: "") ||
                    it.registrationDate.fromIsoToDateOrNull()?.time != registrationDate?.time ||
                    exam != (it.exam ?: "") ||
                    educationalQualification != (it.educationalQualification ?: "") ||
                    photoPath != it.photoPath ||
                    avatarUri != null && !avatarSynced
        } ?: true
    }

    fun isModified(profile: STProfileRM?): Boolean {
        return profile?.let {
            firstName != (it.firstName ?: "") ||
                    middleName != (it.middleName ?: "") ||
                    lastName != (it.lastName ?: "") ||
                    emailId != (it.emailId ?: "") ||
                    contact != (it.contact ?: "") ||
                    whatsAppContact != (it.whatsAppContact ?: "") ||
                    sameAsContact != (it.whatsAppContact == it.contact && it.contact?.isNotBlank() == true) ||
                    gender != (it.gender ?: "") ||
                    bloodGroup != (it.bloodGroup ?: "") ||
                    it.registrationDate.fromIsoToDateOrNull()?.time != registrationDate?.time ||
                    exam != (it.exam ?: "") ||
                    educationalQualification != (it.educationalQualification ?: "") ||
                    photoPath != it.photoPath ||
                    avatarUri != null && !avatarSynced
        } ?: true
    }

    fun bind(student: StudentRM): StudentInfoFormState {
        return copy(
            firstName = student.firstName,
            middleName = student.middleName.orEmpty(),
            lastName = student.lastName.orEmpty(),
            emailId = student.emailId.orEmpty(),
            contact = student.contact.orEmpty(),
            whatsAppContact = student.whatsAppContact.orEmpty(),
            whatsAppContactFromServer = student.whatsAppContact.orEmpty(),
            sameAsContact = student.sameAsContact(),
            gender = student.gender.orEmpty(),
            bloodGroup = student.bloodGroup.orEmpty(),
            registrationDate = student.registrationDate.fromIsoToDateOrNull(),
            exam = student.exam.orEmpty(),
            educationalQualification = student.educationalQualification.orEmpty(),
            photoPath = student.photoPath,

            )
    }

    fun bind(profile: STProfileRM): StudentInfoFormState {
        return copy(
            firstName = profile.firstName.orEmpty(),
            middleName = profile.middleName.orEmpty(),
            lastName = profile.lastName.orEmpty(),
            emailId = profile.emailId.orEmpty(),
            contact = profile.contact.orEmpty(),
            whatsAppContact = profile.whatsAppContact.orEmpty(),
            whatsAppContactFromServer = profile.whatsAppContact.orEmpty(),
            sameAsContact = profile.whatsAppContact == profile.contact && profile.contact?.isNotBlank() == true,
            gender = profile.gender.orEmpty(),
            bloodGroup = profile.bloodGroup.orEmpty(),
            registrationDate = profile.registrationDate.fromIsoToDateOrNull(),
            exam = profile.exam.orEmpty(),
            educationalQualification = profile.educationalQualification.orEmpty(),
            photoPath = profile.photoPath,
        )
    }

    fun toDto(student: StudentRM?): StudentEditDto {
        return StudentEditDto.fromStudent(student).copy(
            firstName = firstName.trimEnd(),
            middleName = middleName.trimEnd().ifBlank { null },
            lastName = lastName.trimEnd(),
            emailId = emailId.trimEnd().ifBlank { null },
            contact = contact,
            whatsAppContact = if (sameAsContact) contact else whatsAppContact.ifBlank { "" },
            gender = gender.ifBlank { null },
            bloodGroup = bloodGroup.ifBlank { null },
            registrationDate = registrationDate?.toIsoStringOrNull(),
            exam = exam.trimEnd().ifBlank { null },
            educationalQualification = educationalQualification.trimEnd().ifBlank { null },
            photoPath = photoPath
        )
    }

    fun toRM(profile: STProfileRM?): STProfileRM {
        return (profile ?: STProfileRM(firstName = firstName)).copy(
            firstName = firstName.trimEnd(),
            middleName = middleName.trimEnd().ifBlank { null },
            lastName = lastName.trimEnd(),
            emailId = emailId.trimEnd().ifBlank { null },
            contact = contact,
            whatsAppContact = if (sameAsContact) contact else whatsAppContact.ifBlank { "" },
            gender = gender.ifBlank { null },
            bloodGroup = bloodGroup.ifBlank { null },
            registrationDate = registrationDate?.toIsoStringOrNull(),
            exam = exam.trimEnd().ifBlank { null },
            educationalQualification = educationalQualification.trimEnd().ifBlank { null },
            photoPath = photoPath
        )
    }

//    fun toModifiedDto(student: StudentRM?): StudentEditDto {
//        return StudentEditDto(
//            firstName = if (student == null || firstName != student.firstName) firstName else null,
//            middleName = if (student == null || middleName != (student.middleName
//                    ?: "")
//            ) middleName.ifBlank { null } else null,
//            lastName = if (student == null || lastName != (student.lastName
//                    ?: "")
//            ) lastName else null,
//            emailId = if (student == null || emailId != (student.emailId
//                    ?: "")
//            ) emailId.ifBlank { null } else null,
//            contact = if (student == null || contact != (student.contact ?: "")) contact else null,
//            whatsAppContact = if (student == null || !sameAsContact || whatsAppContact != (student.whatsAppContact
//                    ?: "")
//            ) {
//                if (sameAsContact) contact else whatsAppContact.ifBlank { null }
//            } else null,
//            gender = if (student == null || gender != (student.gender
//                    ?: "")
//            ) gender.ifBlank { null } else null,
//            bloodGroup = if (student == null || bloodGroup != (student.bloodGroup
//                    ?: "")
//            ) bloodGroup.ifBlank { null } else null,
//            registrationDate = if (student == null || student.registrationDate.fromIsoToDateOrNull()?.time != registrationDate?.time)
//                registrationDate?.toIsoStringOrNull()
//            else null,
//            exam = if (student == null || exam != (student.exam
//                    ?: "")
//            ) exam.ifBlank { null } else null,
//            educationalQualification = if (student == null || educationalQualification != (student.educationalQualification
//                    ?: "")
//            ) educationalQualification.ifBlank { null } else null,
//            photoPath = if (student == null || photoPath != student.photoPath) photoPath else null
//        )
//    }


}