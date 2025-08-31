package com.parikshapro.library.types.users

import android.os.Parcelable
import com.squareup.moshi.JsonClass
import kotlinx.parcelize.Parcelize


/**
 * Created by Niraj on 23/06/2025
 */
@Parcelize
@JsonClass(generateAdapter = true)
data class UserDetailRM( val id: Int,
                         val userId: Int,

                         val firstName: String? = null,
                         val middleName: String? = null,
                         val lastName: String? = null,

                         val gender: String? = null,
                         val contact: String? = null,
                         val whatsAppContact: String? = null,
                         val emailId: String? = null,
                         val role: String? = null,


                         val photoPath: String? = null,

                         val address: String? =null, // "Patna city",
                         val city: String? =null, // "patna",
                         val state: String? =null, // "Bihar",
                         val zipcode: String? =null, // "800008",
                         val country: String? =null, // "India",

    ) : Parcelable {

    fun getFullName(): String {
        return listOfNotNull(firstName, middleName?.takeIf { it.isNotBlank() }, lastName?.takeIf { it.isNotBlank() })
            .joinToString(" ")
    }


    fun getFirstAndLastName(): String {
        return listOfNotNull(firstName, lastName?.takeIf { it.isNotBlank() })
            .joinToString(" ")
    }
    fun getContactAndEmail(): String {
        return listOfNotNull(contact?.takeIf { it.isNotBlank() }, emailId?.takeIf { it.isNotBlank() })
            .joinToString(" ")
    }

    fun sameAsContact(): Boolean{
        return whatsAppContact==contact && contact?.isNotBlank()== true
    }
}
