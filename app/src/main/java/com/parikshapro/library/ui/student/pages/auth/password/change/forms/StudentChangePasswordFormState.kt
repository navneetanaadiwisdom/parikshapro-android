package com.parikshapro.library.ui.student.pages.auth.password.change.forms

/**
 * Created by Niraj on 17-10-2026
 */
data class StudentChangePasswordFormState(
    val passwordOld: String = "",
    val obscureTextOld: Boolean = true,
    val passwordNew: String = "",
    val obscureTextNew: Boolean = true,
    val isEnabled: Boolean = false,
    val submissionSuccess: Boolean = false
) {
    fun isValid(): Boolean {
        return passwordOld.isNotBlank() && passwordNew.isNotBlank()
    }
}
