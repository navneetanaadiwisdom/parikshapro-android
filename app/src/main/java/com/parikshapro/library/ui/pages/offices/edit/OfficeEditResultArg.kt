package com.parikshapro.library.ui.pages.offices.edit

import android.os.Parcelable
import com.parikshapro.library.types.offices.OfficeRM
import kotlinx.parcelize.Parcelize


/**
 * Created by Niraj on 29/06/2025
 */
@Parcelize
data class OfficeEditResultArg(
    val resultArg: Int,
    val isCreated : Boolean,
    val data: OfficeRM?
): Parcelable {

    companion object{
        const val  RESULT_KEY = "OfficeEditResultArg"
    }
}