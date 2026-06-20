package com.parikshapro.library.ui.owner.pages.auth.common.forms

/**
 * Created by Niraj on 06-08-2025
 */
data class AuthOtpVerifyFormState( val otpCode: String = "",
                              val otpError: String? = null,
                              val obscureText: Boolean = true,
                              val isEnabled: Boolean = false,
                              val submissionSuccess: Boolean = false
)  {

    fun isValid(): Boolean {
        return otpCode.isNotBlank() && otpCode.length==6
    }
}