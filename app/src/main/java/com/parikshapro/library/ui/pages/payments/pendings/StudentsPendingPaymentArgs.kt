package com.parikshapro.library.ui.pages.payments.pendings

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

/**
 * Created by Niraj on 25-08-2025
 */
@Parcelize
class StudentsPendingPaymentArgs(
    val resultArg: Int,
): Parcelable {

    companion object{
        const val  RESULT_KEY = "StudentsPendingPaymentArgs"
    }


}