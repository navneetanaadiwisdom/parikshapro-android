package com.parikshapro.library.ui.pages.auth.password.change.form

import com.parikshapro.library.data.remote.api.parts.auth.dto.ChangePasswordDto
import com.parikshapro.library.data.remote.api.parts.auth.dto.UserSignupDto
import com.parikshapro.library.ui.utilities.validators.TdInputValidators


/**
 * Created by Niraj on 22-08-2025
 */
data class AuthChangePasswordFormState(

    val passwordNew: String = "",
    val obscureTextNew: Boolean = true,
    val passwordOld: String = "",
    val obscureTextOld: Boolean = true,
    val isEnabled: Boolean = false,
    val submissionSuccess: Boolean = false
) {

    fun isValid(): Boolean {
        return  passwordOld.isNotBlank() && passwordNew.isNotBlank()
    }



    fun toDto(): ChangePasswordDto {

        return ChangePasswordDto(
            newPassword=passwordNew,
            oldPassword = passwordOld

        )
    }
}