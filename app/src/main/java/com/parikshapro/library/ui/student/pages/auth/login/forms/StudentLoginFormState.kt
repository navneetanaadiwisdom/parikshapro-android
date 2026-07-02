package com.parikshapro.library.ui.student.pages.auth.login.forms

/**
 * Created by Niraj on 20-06-2026
 */
data class StudentLoginFormState(
    val username: String = "",
    val password: String = "",
    val usernameError: String? = null,
    val obscureText: Boolean = true,
    val isEnabled: Boolean = true,
) {
    fun isValid(): Boolean {
        return username.isNotBlank() && password.isNotBlank()
    }
}
