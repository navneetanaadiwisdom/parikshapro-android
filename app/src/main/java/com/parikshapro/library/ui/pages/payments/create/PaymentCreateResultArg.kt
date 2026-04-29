package com.parikshapro.library.ui.pages.payments.create

import android.os.Parcelable
import com.parikshapro.library.types.payments.PaymentRM
import kotlinx.parcelize.Parcelize

@Parcelize
data class PaymentCreateResultArg(
    val resultArg: Int,
    val data: PaymentRM? = null
) : Parcelable {
    companion object {
        const val RESULT_KEY = "PaymentCreateResultArg"
    }
}
