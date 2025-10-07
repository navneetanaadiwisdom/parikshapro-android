package com.parikshapro.library.ui.pages.configure.forms

import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.remote.api.parts.tenants.dto.TenantEditDto
import com.parikshapro.library.types.tenants.TenantRM


/**
 * Created by Niraj on 14-08-2025
 */
data class TenantAddressFormState(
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

    fun isModified(tenant: TenantRM?): Boolean {

        return tenant?.let { it ->
            address != (it.address ?: "") ||
                    city != (it.city ?: "") ||
                    state != (it.state ?: "") ||
                    zipcode != (it.zipcode ?: "")
//                    || country != (it.country ?: "")

//                                ||
//                                state.selectedShiftIds != office.shiftIds.toSet()
        } ?: true
    }

    fun bind(tenant: TenantRM): TenantAddressFormState {
        return copy(
            address = tenant.address ?: "",
            city = tenant.city ?: "",
            state = tenant.state ?: "",
            zipcode = tenant.zipcode ?: "",
            country = tenant.country ?: DataConstants.Common.INDIA_LABEL
        )
    }

    fun toDto(tenant: TenantRM?): TenantEditDto {

        return TenantEditDto.fromTenant(tenant).copy(
            address = address.trimEnd(),
            city = city,
            state = state.trimEnd(),
            country = country,
            zipcode = zipcode
        )
    }
}