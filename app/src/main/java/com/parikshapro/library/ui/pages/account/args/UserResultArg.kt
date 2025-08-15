package com.parikshapro.library.ui.pages.account.args

import android.os.Parcelable
import com.parikshapro.library.types.users.AuthUserRM
import kotlinx.parcelize.Parcelize

/**
 * Created by Niraj on 15-08-2025
 */
@Parcelize
data class UserResultArg(val resultArg: Int,
                         val data: AuthUserRM?
): Parcelable {

    companion object{
        const val  RESULT_KEY = "UserEditResultArg"
    }
}