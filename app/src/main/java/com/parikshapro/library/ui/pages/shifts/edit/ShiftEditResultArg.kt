package com.parikshapro.library.ui.pages.shifts.edit

import android.os.Parcelable
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.shifts.ShiftRM
import kotlinx.parcelize.Parcelize


/**
 * Created by Niraj on 8/07/2025
 */
@Parcelize
data class ShiftEditResultArg (
    val resultArg: Int,
    val data: ShiftRM?
): Parcelable {

    companion object{
        const val  RESULT_KEY = "ShiftEditResultArg"
    }
}