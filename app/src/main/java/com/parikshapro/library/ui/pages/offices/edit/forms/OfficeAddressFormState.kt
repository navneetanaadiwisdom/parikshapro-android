package com.parikshapro.library.ui.pages.offices.edit.forms

import com.parikshapro.library.data.remote.api.parts.offices.dto.OfficeEditDto
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.shifts.ShiftRM
import timber.log.Timber


/**
 * Created by Niraj on 1/07/2025
 */
data class OfficeAddressFormState(
    val address: String = "", // "off1",
    val city: String = "",
    val state: String = "",
    val zipcode: String = "",
    val country: String = "",


    val usernameError: String? = null,
    val isEnabled: Boolean = false,
    val submissionSuccess: Boolean = false
) {

    fun isValid(): Boolean {
//        Timber.d("isValid: ${address.isNotBlank()} ${city.isNotBlank()} ${zipcode.isNotBlank()} ${zipcode.matches(Regex("^[1-9][0-9]{5}$"))}")
        return address.isNotBlank() && city.isNotBlank() && zipcode.isNotBlank() &&
                zipcode.matches(Regex("^[1-9][0-9]{5}$"))
    }

    fun isModified(office: OfficeRM?): Boolean {

        return office?.let { it ->
            address != (it.address ?: "") ||
                    city != (it.city ?: "") ||
                    state != it.state ||
                    zipcode != it.zipcode ||
                    country != it.country

//                                ||
//                                state.selectedShiftIds != office.shiftIds.toSet()
        } ?: false
    }

    fun bind(office: OfficeRM): OfficeAddressFormState {
        return copy(
            address = office.address ?: "",
            city = office.city ?: "",
            state = office.state ?: "",
            zipcode = office.zipcode ?: "",
            country = office.country ?: "India"
        )
    }

    fun toDto(): OfficeEditDto {

        return OfficeEditDto(
            address = address.ifBlank { null },
            city = city.ifBlank { null },
            state = state.ifBlank { null },
            country = country,
            zipcode = zipcode.ifBlank { null }
        )
    }
}