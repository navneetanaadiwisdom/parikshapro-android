package com.parikshapro.library.ui.student.pages.auth.signup.forms

import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.remote.api.parts.auth.dto.UserSignupDto
import com.parikshapro.library.ui.utilities.validators.TdInputValidators

/**
 * Created by Niraj on 20-06-2026
 */
data class StudentSignupFormState(
    val email: String = "",
    val username: String = "",
    val password: String = "",
    val usernameError: String? = null,
    val emailError: String? = null,
    val obscureText: Boolean = true,
    val isEnabled: Boolean = true,
    val submissionSuccess: Boolean = false
) {

    fun isValid(): Boolean {
        return email.isNotBlank() && TdInputValidators.isValidEmail(email) && username.isNotBlank() && password.isNotBlank()
    }

    fun toDto(): UserSignupDto {
        return UserSignupDto(
            username = username.trimEnd(),
            emailId = email,
            password = password,
            role = DataConstants.Auth.ROLE_STUDENT
        )
    }
}