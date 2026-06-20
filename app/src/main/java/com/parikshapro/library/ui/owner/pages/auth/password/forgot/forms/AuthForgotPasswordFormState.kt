package com.parikshapro.library.ui.owner.pages.auth.password.forgot.forms

/**
 * Created by Niraj on 22-08-2025
 */
data class AuthForgotPasswordFormState(
    val username: String = "",
    val usernameError: String? = null,
    val isEnabled: Boolean = false,
    val submissionSuccess: Boolean = false
) {

    fun isValid(): Boolean {
        return  username.isNotBlank()
    }

}