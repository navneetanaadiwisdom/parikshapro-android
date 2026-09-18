package com.parikshapro.library.ui.pages.students.edit.forms

import android.net.Uri
import com.parikshapro.library.data.remote.api.parts.students.dto.StudentEditDto
import com.parikshapro.library.types.branch.student.STProfileRM
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.utils.UtilDate.fromIsoToDateOrNull
import com.parikshapro.library.utils.UtilDate.toIsoStringOrNull
import java.util.Date


/**
 * Created by Niraj on 17-07-2025
 */
data class StudentDocumentFormState(

    val signaturePath: String? = null,
    val govtIdPath: String? = null,


    val signatureUri: Uri? = null,
    val signatureSynced: Boolean = false,


    val govtIdUri: Uri? = null,
    val govtIdSynced: Boolean = false,

    val isEnabled: Boolean = false,
    val submissionSuccess: Boolean = false
) {


    fun isValid(): Boolean {
        return true
    }

    fun isModified(student: StudentRM?): Boolean {
        return student?.let {
            signatureUri != null && !signatureSynced ||
                    govtIdUri != null && !govtIdSynced
        } ?: true
    }

    fun isModified(profile: STProfileRM?): Boolean {
        return profile?.let {
            signatureUri != null && !signatureSynced ||
                    govtIdUri != null && !govtIdSynced
        } ?: true
    }

    fun bind(student: StudentRM): StudentDocumentFormState {
        return copy(
            signaturePath = student.signaturePath,
            govtIdPath = student.govtIdPath

        )
    }

    fun bind(profile: STProfileRM): StudentDocumentFormState {
        return copy(
            signaturePath = profile.signaturePath,
            govtIdPath = profile.govtIdPath
        )
    }

    fun toDto(student: StudentRM?): StudentEditDto {
        return StudentEditDto.fromStudent(student).copy(

            govtIdPath = govtIdPath,

            signaturePath = signaturePath,

            )
    }

    fun toRM(profile: STProfileRM?): STProfileRM {
        return (profile ?: STProfileRM(firstName = "")).copy(
            govtIdPath = govtIdPath,
            signaturePath = signaturePath,
        )
    }
}