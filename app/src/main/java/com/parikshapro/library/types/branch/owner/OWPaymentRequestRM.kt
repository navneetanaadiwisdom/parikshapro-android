package com.parikshapro.library.types.branch.owner

import android.os.Parcelable
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.utils.UtilDate.fromIsoToDateOrNull
import com.parikshapro.library.utils.UtilDate.readableDate
import com.squareup.moshi.JsonClass
import kotlinx.parcelize.Parcelize
import java.text.SimpleDateFormat
import java.util.Locale

/**
 * Created by Niraj Agent on 21-09-2026
 */
@Parcelize
@JsonClass(generateAdapter = true)
data class OWPaymentRequestRM(
    val kind: String? = null, // SEAT, LOCKER, REGISTRATION
    val id: Int? = null,
    val userId: Int? = null,
    val tenantId: String? = null,
    val studentId: Int? = null,
    val officeId: Int? = null,
    val paymentType: String? = null,
    val status: String? = null,
    val transactionId: String? = null,
    val transactionAmount: Double? = null,
    val paymentMode: String? = null,
    val paymentDate: String? = null,
    val validFrom: String? = null,
    val validTo: String? = null,
    val notificationId: Int? = null,
    val screenshotPath: String? = null,
    val createdDate: String? = null,
    val updatedDate: String? = null,
    val seatAllocationId: Int? = null,
    val seatNumber: Int? = null,
    val shiftId: String? = null,
    val lockerAllocationId: Int? = null,
    val lockerNumber: Int? = null,
    val student: StudentRM? = null // For UI enrichment
) : Parcelable {

    val amountFormatted: String
        get() = "₹${transactionAmount?.toInt() ?: 0}"

    val paymentDateDisplay: String
        get() = paymentDate.fromIsoToDateOrNull().readableDate() ?: "-"

    val periodDisplay: String
        get() {
            val from = validFrom.fromIsoToDateOrNull().readableDate(
                SimpleDateFormat(
                    "d MMM",
                    Locale.getDefault()
                )
            )
            val to = validTo.fromIsoToDateOrNull().readableDate(
                SimpleDateFormat(
                    "d MMM",
                    Locale.getDefault()
                )
            )
            return if (from != null && to != null) "$from - $to" else "-"
        }
}