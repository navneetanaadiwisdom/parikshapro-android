package com.parikshapro.library.ui.owner.pages.auth.login.forms

/**
 * Created by Niraj on 11/06/2025
 */
data class AuthLoginFormState(
    val username: String = "",
    val password: String = "",
    val usernameError: String? = null,
    val obscureText: Boolean = true,
    val isEnabled: Boolean = false,
    val submissionSuccess: Boolean = false
 ){
}