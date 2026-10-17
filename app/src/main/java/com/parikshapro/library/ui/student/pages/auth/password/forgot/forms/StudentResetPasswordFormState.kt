package com.parikshapro.library.ui.student.pages.auth.password.forgot.forms

import com.parikshapro.library.data.remote.api.parts.auth.dto.ResetPasswordDto

/**
 * Created by Niraj on 20-06-2026
 */
data class StudentResetPasswordFormState(
    val password: String = "",
    val otpCode: String = "",
    val usernameError: String? = null,
    val emailError: String? = null,
    val obscureText: Boolean = true,
    val isEnabled: Boolean = false,
    val submissionSuccess: Boolean = false
) {
    fun isValid(): Boolean {
        return password.isNotBlank() && otpCode.isNotBlank() && otpCode.length == 6
    }

    fun toDto(username: String): ResetPasswordDto {
        return ResetPasswordDto(
            username = username.trimEnd(),
            randomToken = otpCode,
            password = password
        )
    }
}
