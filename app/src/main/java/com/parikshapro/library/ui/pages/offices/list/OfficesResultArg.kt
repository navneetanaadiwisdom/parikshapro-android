package com.parikshapro.library.ui.pages.offices.list

import android.os.Parcelable
import kotlinx.parcelize.Parcelize


/**
 * Created by Niraj on 30-09-2025
 */

@Parcelize
class OfficesResultArg(val resultArg: Int,
): Parcelable {

    companion object{
        const val  RESULT_KEY = "OfficesResultArg"
    }

}