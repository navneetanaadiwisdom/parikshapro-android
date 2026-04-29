package com.parikshapro.library.ui.pages.payments.edit

import android.os.Parcelable
import com.parikshapro.library.types.payments.PaymentRM
import kotlinx.parcelize.Parcelize

@Parcelize
data class PaymentEditResultArg(
    val resultArg: Int,
    val data: PaymentRM? = null
) : Parcelable {
    companion object {
        const val RESULT_KEY = "PaymentEditResultArg"
    }
}
