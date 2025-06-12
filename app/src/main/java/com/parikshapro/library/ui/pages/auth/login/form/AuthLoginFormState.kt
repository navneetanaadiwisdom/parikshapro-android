package com.parikshapro.library.ui.pages.auth.login.form


/**
 * Created by Niraj on 11/06/2025
 */
data class AuthLoginFormState(
    val email: String = "",
    val password: String = "",
    val emailError: String? = null,
    val obscureText: Boolean = true,
    val isEnabled: Boolean = false,
    val submissionSuccess: Boolean = false
 ){
}