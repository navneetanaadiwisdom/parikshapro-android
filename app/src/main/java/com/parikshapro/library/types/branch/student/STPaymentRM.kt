package com.parikshapro.library.types.branch.student

import android.os.Parcelable
import com.parikshapro.library.utils.UtilDate.fromIsoToDateOrNull
import com.parikshapro.library.utils.UtilDate.readableDate
import com.squareup.moshi.JsonClass
import kotlinx.parcelize.Parcelize
import java.text.SimpleDateFormat
import java.util.Locale

/**
 * Created by Niraj Agent on 12-09-2026
 */
@Parcelize
@JsonClass(generateAdapter = true)
data class STPaymentRM(
    val paymentId: Int,
    val transactionId: String,
    val transactionAmount: Double,
    val paymentMode: String,
    val paymentDate: String,
    val studentId: Int,
    val officeId: Int,
    val shiftId: String?,
    val seatNumber: Int?,
    val lockerNumber: Int?,
    val validTo: String?,
    val validFrom: String?,
    val updatedDate: String,
    val createdDate: String,
    val isActive: Boolean,
    val year: Int,
    val month: Int,
    val totalTransactionAmount: Double?,
    val paymentType: String,
    val studentName: String?,
    val libraryName: String?,
    val tenantId: String?,
    val autoDeallocation: Boolean?,
    val screenshotPath: String?
) : Parcelable {

    val amountFormatted: String
        get() = "₹${transactionAmount.toInt()}"

    val dateDisplay: String
        get() = paymentDate.fromIsoToDateOrNull().readableDate(
            SimpleDateFormat("d MMM", Locale.getDefault())
        ) ?: "-"

    val dateDisplayFull: String
        get() = paymentDate.fromIsoToDateOrNull().readableDate(
            SimpleDateFormat("d MMMM, yyyy", Locale.getDefault())
        ) ?: "-"

    val paymentDateDisplayFull: String
        get() = paymentDate.fromIsoToDateOrNull().readableDate(
            SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
        ) ?: "-"

    val validFromDisplayFull: String
        get() = validFrom.fromIsoToDateOrNull().readableDate(
            SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
        ) ?: "-"

    val validToDisplayFull: String
        get() = validTo.fromIsoToDateOrNull().readableDate(
            SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
        ) ?: "-"

    fun getShiftIds(): List<Int> {
        return shiftId?.split(",")?.mapNotNull { id ->
            id.toIntOrNull()
        } ?: emptyList()
    }

    val resourceLabel: String
        get() = when {
            seatNumber != null -> "Seat No: $seatNumber"
            lockerNumber != null -> "Locker No: $lockerNumber"
            else -> "Other"
        }
}

@JsonClass(generateAdapter = true)
data class STPaymentListRM(
    val data: List<STPaymentRM>,
    val totalCount: Int,
    val total: Double
)
