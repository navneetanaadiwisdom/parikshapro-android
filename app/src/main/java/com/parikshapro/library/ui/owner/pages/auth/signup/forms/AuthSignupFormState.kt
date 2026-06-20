package com.parikshapro.library.ui.owner.pages.auth.signup.forms

import com.parikshapro.library.data.remote.api.parts.auth.dto.UserSignupDto
import com.parikshapro.library.ui.utilities.validators.TdInputValidators

/**
 * Created by Niraj on 23/06/2025
 */
data class AuthSignupFormState(
    val email: String = "",
    val username: String = "",
    val password: String = "",
    val usernameError: String? = null,
    val emailError: String? = null,
    val obscureText: Boolean = true,
    val isEnabled: Boolean = false,
    val submissionSuccess: Boolean = false
) {

    fun isValid(): Boolean {
        return email.isNotBlank() && TdInputValidators.isValidEmail(email) && username.isNotBlank() && password.isNotBlank()
    }



    fun toDto(): UserSignupDto {

        return UserSignupDto(
            username = username.trimEnd(),
            emailId = email,
            password = password
        )
    }
}