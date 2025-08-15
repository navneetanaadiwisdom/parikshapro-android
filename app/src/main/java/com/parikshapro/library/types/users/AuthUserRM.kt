package com.parikshapro.library.types.users

import android.os.Parcelable
import com.squareup.moshi.JsonClass
import kotlinx.parcelize.Parcelize


/**
 * Created by Niraj on 8/06/2025
 */
@Parcelize
@JsonClass(generateAdapter = true)
data class AuthUserRM(
    val id: Int,
    val userDetailId: Int,
    val firstName: String? = null,
    val lastName: String? = null,
    val gender: String? = null,
    val contact: String? = null,
    val whatsAppContact: String? = null,
    val photoPath: String? = null,
    val emailId: String? = null,
    val username: String? = null,
    val password: String? = null,
    val confirmPassword: String? = null,
    val sameAsContact: Boolean? = null,
    val role: String? = null
) : Parcelable
