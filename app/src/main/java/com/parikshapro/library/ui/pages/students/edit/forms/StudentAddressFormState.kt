package com.parikshapro.library.ui.pages.students.edit.forms

import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.remote.api.parts.students.dto.StudentEditDto
import com.parikshapro.library.types.branch.student.STProfileRM
import com.parikshapro.library.types.students.StudentRM


/**
 * Created by Niraj on 16/07/2025
 */
data class StudentAddressFormState(
    val address: String = "", // "off1",
    val city: String = "",
    val state: String = "",
    val zipcode: String = "",
    val country: String = DataConstants.Common.INDIA_LABEL,


    val usernameError: String? = null,
    val isEnabled: Boolean = false,
    val submissionSuccess: Boolean = false
) {

    fun isValid(): Boolean {

//        return zipcode.isBlank() || zipcode.matches(Regex("^[1-9][0-9]{5}$"));
        return address.isNotBlank() && city.isNotBlank() && state.isNotBlank() && zipcode.isNotBlank() &&
                zipcode.matches(Regex("^[1-9][0-9]{5}$"))
    }

    fun isModified(student: StudentRM?): Boolean {

        return student?.let { it ->
            address != (it.address ?: "") ||
                    city != (it.city ?: "") ||
                    state != (it.state ?: "") ||
                    zipcode != (it.zipcode ?: "") ||
                    country != (it.country ?: "")

//                                ||
//                                state.selectedShiftIds != office.shiftIds.toSet()
        } ?: true
    }

    fun isModified(profile: STProfileRM?): Boolean {
        return profile?.let {
            address != (it.address ?: "") ||
                    city != (it.city ?: "") ||
                    state != (it.state ?: "") ||
                    zipcode != (it.zipcode ?: "") ||
                    country != (it.country ?: "")
        } ?: true
    }

    fun bind(student: StudentRM): StudentAddressFormState {
        return copy(
            address = student.address ?: "",
            city = student.city ?: "",
            state = student.state ?: "",
            zipcode = student.zipcode ?: "",
            country = student.country ?: DataConstants.Common.INDIA_LABEL
        )
    }

    fun bind(profile: STProfileRM): StudentAddressFormState {
        return copy(
            address = profile.address ?: "",
            city = profile.city ?: "",
            state = profile.state ?: "",
            zipcode = profile.zipcode ?: "",
            country = profile.country ?: DataConstants.Common.INDIA_LABEL
        )
    }

    fun toDto(student: StudentRM?): StudentEditDto {

        return StudentEditDto.fromStudent(student).copy(
            address = address.trimEnd(),
            city = city,
            state = state.trimEnd(),
            country = country,
            zipcode = zipcode
        )
    }

    fun toRM(profile: STProfileRM?): STProfileRM {
        return (profile ?: STProfileRM(firstName = "")).copy(
            address = address.trimEnd(),
            city = city,
            state = state.trimEnd(),
            country = country,
            zipcode = zipcode
        )
    }
}