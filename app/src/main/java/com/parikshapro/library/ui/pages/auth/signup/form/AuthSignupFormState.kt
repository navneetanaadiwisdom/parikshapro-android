package com.parikshapro.library.ui.pages.auth.signup.form


/**
 * Created by Niraj on 23/06/2025
 */
data class AuthSignupFormState(
    val email: String = "",
    val password: String = "",
    val emailError: String? = null,
    val obscureText: Boolean = true,
    val isEnabled: Boolean = false,
    val submissionSuccess: Boolean = false
) {
}