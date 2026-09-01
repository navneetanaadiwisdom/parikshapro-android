package com.parikshapro.library.ui.student.pages.allocations.lockers

import android.os.Parcelable
import com.parikshapro.library.types.branch.student.STLockerRequestRM
import kotlinx.parcelize.Parcelize

/**
 * Created by Niraj Agent on 01-09-2026
 */
@Parcelize
data class STLockerAllocationEditResultArg(
    val resultArg: Int,
    val data: STLockerRequestRM? = null
) : Parcelable {
    companion object {
        const val RESULT_KEY = "STLockerAllocationEditResultArg"
    }
}
