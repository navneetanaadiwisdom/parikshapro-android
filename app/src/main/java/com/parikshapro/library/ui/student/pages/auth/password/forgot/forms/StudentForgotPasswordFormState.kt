package com.parikshapro.library.ui.student.pages.auth.password.forgot.forms

/**
 * Created by Niraj on 20-06-2026
 */
data class StudentForgotPasswordFormState(
    val username: String = "",
    val usernameError: String? = null,
    val isEnabled: Boolean = false,
    val submissionSuccess: Boolean = false
) {
    fun isValid(): Boolean {
        return username.isNotBlank()
    }
}
