package com.parikshapro.library.ui.pages.account.args

import android.os.Parcelable
import com.parikshapro.library.types.users.UserDetailRM
import kotlinx.parcelize.Parcelize

/**
 * Created by Niraj on 15-08-2025
 */
@Parcelize
data class UserDetailResultArg(val resultArg: Int,
                               val data: UserDetailRM?
): Parcelable {

    companion object{
        const val  RESULT_KEY = "UserEditResultArg"
    }
}