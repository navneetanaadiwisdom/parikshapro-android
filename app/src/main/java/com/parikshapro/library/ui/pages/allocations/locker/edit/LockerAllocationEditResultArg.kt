package com.parikshapro.library.ui.pages.allocations.locker.edit

import android.os.Parcelable
import com.parikshapro.library.types.locker.LockerAllocationRM
import kotlinx.parcelize.Parcelize


/**
 * Created by Niraj on 28-08-2025
 */
@Parcelize
data class LockerAllocationEditResultArg  (val resultArg: Int,
                                           val data: LockerAllocationRM?,
                                           val deleted: Boolean?= false
): Parcelable {

    companion object{
        const val  RESULT_KEY = "LockerAllocationEditResultArg"
    }
}