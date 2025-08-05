package com.parikshapro.library.types.users

import com.squareup.moshi.JsonClass


/**
 * Created by Niraj on 23/06/2025
 */
@JsonClass(generateAdapter = true)
data class UserDetailRM( val id: Int,
                         val userId: Int,
                         val firstName: String? = null,
                         val lastName: String? = null,
                         val gender: String? = null,
                         val contact: String? = null,
                         val whatsAppContact: String? = null,
                         val emailId: String? = null,
                         val role: String? = null,) {
    fun getFirstAndLastName(): String {
        return listOfNotNull(firstName, lastName?.takeIf { it.isNotBlank() })
            .joinToString(" ")
    }
}
