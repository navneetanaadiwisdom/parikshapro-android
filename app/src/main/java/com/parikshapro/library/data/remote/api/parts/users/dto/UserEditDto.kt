package com.parikshapro.library.data.remote.api.parts.users.dto

import com.parikshapro.library.types.users.UserDetailRM
import com.squareup.moshi.JsonClass


/**
 * Created by Niraj on 15-08-2025
 */
@JsonClass(generateAdapter = true)
data class UserEditDto(
    val firstName: String? = null,
    val middleName: String? = null,
    val lastName: String? = null,

    val contact: String? = null,
    val whatsAppContact: String? = null,

    val photoPath: String? =  null,
    val gender : String? = null,

    val address: String? =null, // "Patna city",
    val city: String? =null, // "patna",
    val state: String? =null, // "Bihar",
    val zipcode: String? =null, // "800008",
    val country: String? =null, // "India",
) {

    companion object {
        fun fromDetail(userDetail: UserDetailRM?): UserEditDto {
            return if (userDetail == null) {
                UserEditDto()
            } else {
                UserEditDto(
                    firstName = userDetail.firstName,
                    middleName = userDetail.middleName,
                    lastName = userDetail.lastName,
//                    emailId = userDetail.emailId,
                    contact = userDetail.contact,
                    whatsAppContact = userDetail.whatsAppContact,
                    photoPath = userDetail.photoPath,
                    gender = userDetail.gender,



                    address = userDetail.address,
                    city = userDetail.city,
                    state = userDetail.state,
                    zipcode = userDetail.zipcode,
                    country = userDetail.country
                )
            }
        }
    }
}