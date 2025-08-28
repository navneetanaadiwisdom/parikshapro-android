package com.parikshapro.library.ui.pages.lockers

import android.os.Parcelable
import kotlinx.parcelize.Parcelize


/**
 * Created by Niraj on 28-08-2025
 */
@Parcelize
class LockersResultArg (val resultArg: Int,
): Parcelable {

    companion object{
        const val  RESULT_KEY = "LockersResultArg"
    }
}