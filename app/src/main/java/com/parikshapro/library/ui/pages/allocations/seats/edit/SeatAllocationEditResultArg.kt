package com.parikshapro.library.ui.pages.allocations.seats.edit

import android.os.Parcelable
import com.parikshapro.library.types.seats.SeatAllocationRM
import com.parikshapro.library.types.shifts.ShiftRM
import kotlinx.parcelize.Parcelize


/**
 * Created by Niraj on 23-07-2025
 */
@Parcelize
data class SeatAllocationEditResultArg (  val resultArg: Int,
                                          val data: SeatAllocationRM?,
    val deleted: Boolean?= false
): Parcelable {

    companion object{
        const val  RESULT_KEY = "SeatAllocationEditResultArg"
    }
}