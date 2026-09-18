package com.parikshapro.library.ui.owner.pages.allocations.lockers.requests

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

/**
 * Created by Niraj Agent on 18-09-2026
 */
@Parcelize
data class OWLockerRequestsResultArg(
    val resultArg: Int
) : Parcelable {
    companion object {
        const val RESULT_KEY = "OWLockerRequestsResultArg"
    }
}
