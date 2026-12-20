package com.parikshapro.library.ui.owner.pages.payments.requests

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

/**
 * Navigation result argument returned when a payment request is approved or rejected.
 */
@Parcelize
data class OWPaymentRequestsResultArg(
    val resultArg: Int
) : Parcelable {
    companion object {
        const val RESULT_KEY = "OWPaymentRequestsResultArg"
    }
}
