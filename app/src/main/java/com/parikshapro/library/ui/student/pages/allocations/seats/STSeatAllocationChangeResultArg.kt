package com.parikshapro.library.ui.student.pages.allocations.seats

import android.os.Parcelable
import com.parikshapro.library.types.branch.student.STSeatRequestRM
import kotlinx.parcelize.Parcelize

/**
 * Created by Niraj Agent on 27-08-2026
 */
@Parcelize
data class STSeatAllocationChangeResultArg(
    val resultArg: Int,
    val data: STSeatRequestRM? = null
) : Parcelable {
    companion object {
        const val RESULT_KEY = "STSeatAllocationChangeResultArg"
    }
}
