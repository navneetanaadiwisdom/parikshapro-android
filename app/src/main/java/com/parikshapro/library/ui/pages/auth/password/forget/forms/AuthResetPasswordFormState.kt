package com.parikshapro.library.ui.pages.auth.password.forget.forms

import com.parikshapro.library.data.remote.api.parts.auth.dto.ResetPasswordDto
import com.parikshapro.library.data.remote.api.parts.auth.dto.UserSignupDto
import com.parikshapro.library.ui.utilities.validators.TdInputValidators


/**
 * Created by Niraj on 22-08-2025
 */
data class AuthResetPasswordFormState(

//    val username: String = "",
    val password: String = "",
    val otpCode: String = "",
    val usernameError: String? = null,
    val emailError: String? = null,
    val obscureText: Boolean = true,
    val isEnabled: Boolean = false,
    val submissionSuccess: Boolean = false
) {

    fun isValid(): Boolean {
        return  password.isNotBlank() && otpCode.isNotBlank() && otpCode.length==6
    }



    fun toDto(username: String): ResetPasswordDto {

        return ResetPasswordDto(
            username = username.trimEnd(),
            randomToken = otpCode,
            password = password
        )
    }
}