package com.parikshapro.library.ui.pages.offices.edit.forms

import com.parikshapro.library.data.DataConstants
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
    val country: String = DataConstants.Common.INDIA_LABEL,
    val office: OfficeRM? = null,


    val usernameError: String? = null,
    val isEnabled: Boolean = false,
    val submissionSuccess: Boolean = false
) {

    fun isValid(): Boolean {
//        Timber.d("isValid: ${address.isNotBlank()} ${city.isNotBlank()} ${zipcode.isNotBlank()} ${zipcode.matches(Regex("^[1-9][0-9]{5}$"))}")
        return address.isNotBlank() && city.isNotBlank()  && state.isNotBlank() && zipcode.isNotBlank() &&
                zipcode.matches(Regex("^[1-9][0-9]{5}$"))
    }

    fun isModified(office: OfficeRM?): Boolean {

        office?.let {
            Timber.d("address: ${address != (it.address ?: "")}, city: ${city != (it.city?.ifBlank { "" })}, state: ${state != it.state?.ifBlank { "" }},  zipcode: ${zipcode != it.zipcode?.ifBlank { "" }},")
        }


        return office?.let { it ->
            address != (it.address ?: "") ||
                    city != (it.city ?: "") ||
                    state != (it.state ?: "") ||
                    zipcode != (it.zipcode ?: "")
//                    ||
//                   (country.isNotBlank() && country != (it.country ?: ""))
//                    ||
//                    country != it.country

//                                ||
//                                state.selectedShiftIds != office.shiftIds.toSet()
        } ?: false
    }

    fun bind(office: OfficeRM): OfficeAddressFormState {
        return copy(
            office = office,
            address = office.address ?: "",
            city = office.city ?: "",
            state = office.state ?: "",
            zipcode = office.zipcode ?: "",
            country = office.country ?: DataConstants.Common.INDIA_LABEL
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

    fun resetDto(): OfficeAddressFormState {

        return if (this.office != null) {
            bind(this.office)
        } else {
            OfficeAddressFormState()
        }
    }
}