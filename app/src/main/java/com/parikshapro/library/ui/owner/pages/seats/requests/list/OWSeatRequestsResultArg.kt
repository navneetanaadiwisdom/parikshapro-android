package com.parikshapro.library.ui.owner.pages.seats.requests.list

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

/**
 * Created by Niraj Agent on 28-08-2026
 */
@Parcelize
data class OWSeatRequestsResultArg(
    val resultArg: Int
) : Parcelable {
    companion object {
        const val RESULT_KEY = "OWSeatRequestsResultArg"
    }
}