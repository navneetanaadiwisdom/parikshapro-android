package com.parikshapro.library.data.remote.api.parts.payments.dto

import com.parikshapro.library.types.payments.PaymentRM
import com.squareup.moshi.JsonClass


/**
 * Created by Niraj on 14/07/2025
 */
@JsonClass(generateAdapter = true)
class PaymentGetAllDto ( var totalCount: Int,
                         var data: List<PaymentRM>
) {
}