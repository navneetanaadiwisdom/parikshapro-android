package com.parikshapro.library.ui.student.pages.auth.signup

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
)