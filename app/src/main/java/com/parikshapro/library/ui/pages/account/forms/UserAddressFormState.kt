package com.parikshapro.library.ui.pages.account.forms

import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.remote.api.parts.tenants.dto.TenantEditDto
import com.parikshapro.library.data.remote.api.parts.users.dto.UserEditDto
import com.parikshapro.library.types.tenants.TenantRM
import com.parikshapro.library.types.users.UserDetailRM
import com.parikshapro.library.ui.pages.configure.forms.TenantAddressFormState


/**
 * Created by Niraj on 15-08-2025
 */
data class UserAddressFormState(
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

//        return zipcode.isBlank() || zipcode.matches(Regex("^[1-9][0-9]{5}$"));
        return address.isNotBlank() && city.isNotBlank() && zipcode.isNotBlank() &&
                zipcode.matches(Regex("^[1-9][0-9]{5}$"))
    }

    fun isModified(userDetail: UserDetailRM?): Boolean {

        return userDetail?.let { it ->
            address != (it.address ?: "") ||
                    city != (it.city ?: "") ||
                    state != (it.state ?: "") ||
                    zipcode != (it.zipcode ?: "") ||
                    country != (it.country ?: "")

//                                ||
//                                state.selectedShiftIds != office.shiftIds.toSet()
        } ?: true
    }

    fun bind(userDetail: UserDetailRM): UserAddressFormState {
        return copy(
            address = userDetail.address ?: "",
            city = userDetail.city ?: "",
            state = userDetail.state ?: "",
            zipcode = userDetail.zipcode ?: "",
            country = userDetail.country ?: DataConstants.Common.INDIA_LABEL
        )
    }

    fun toDto(userDetail: UserDetailRM?): UserEditDto {

        return UserEditDto.fromDetail(userDetail).copy(
            address = address.trimEnd(),
            city = city,
            state = state.trimEnd(),
            country = country,
            zipcode = zipcode
        )
    }
}