package com.parikshapro.library.types.payments

import android.os.Parcelable
import com.squareup.moshi.JsonClass
import kotlinx.parcelize.Parcelize
import java.text.SimpleDateFormat
import java.time.OffsetDateTime
import java.time.format.DateTimeFormatter
import java.util.Date
import java.util.Locale


/**
 * Created by Niraj on 10/07/2025
 */
@Parcelize
@JsonClass(generateAdapter = true)
data class PaymentRM(
    val paymentId: Int,
    val transactionId: String,
    val transactionAmount: Double,
    val paymentMode: String,
    val paymentDate: String,
    val studentId: Int,
    val officeId: Int,
    val shiftId: String?,      // Nullable
    val seatNumber: Int?,      // Nullable
    val lockerNumber: Int?,    // Nullable
    val validTo: String?,      // Nullable
    val validFrom: String?,    // Nullable
    val updatedDate: String,
    val createdDate: String,
    val isActive: Boolean,
    val year: Int,
    val month: Int,
    val totalTransactionAmount: Int?, // Nullable
    val paymentType: String,
    val studentName: String?
): Parcelable {


    companion object {
        private const val serverFormat = "yyyy-MM-dd'T'HH:mm:ss.SSSZ"
        private val displayFormat = SimpleDateFormat("d MMM", Locale.getDefault())
        private val fullFormat = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())

        private fun String?.toDateOrNull(): Date? {
            if (this == null) return null
            return try {
                SimpleDateFormat(serverFormat, Locale.getDefault()).parse(this)
            } catch (e: Exception) {
                null
            }
        }
    }

    val rangeDisplay: String
        get() {
            val from = validFrom.toDateOrNull()?.let { displayFormat.format(it) } ?: "-"
            val to = validTo.toDateOrNull()?.let { displayFormat.format(it) } ?: "-"
            return "$from – $to"
        }

    val entryDateDisplay: String
        get() = createdDate.toDateOrNull()?.let { displayFormat.format(it) } ?: "-"

    val paidOnDisplay: String
        get() = paymentDate.toDateOrNull()?.let { displayFormat.format(it) } ?: "-"

    val paymentDateDisplayFull: String
        get() = paymentDate.toDateOrNull()?.let { fullFormat.format(it) } ?: "-"

    val amountFormatted: String
        get() = "₹${transactionAmount}"

    fun getShiftIds(): List<Int> {
        return shiftId?.split(",")?.mapNotNull { id ->
            id.toIntOrNull()
        } ?: emptyList()
    }

    fun formatRange(): String {
        if (validFrom.isNullOrBlank() || validTo.isNullOrBlank()) return "N/A"
        return try {
            val inputFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.getDefault())
            val outputFormat = SimpleDateFormat("d MMM", Locale.getDefault())

            val fromDate = inputFormat.parse(validFrom)
            val toDate = inputFormat.parse(validTo)

            if (fromDate != null && toDate != null) {
                "${outputFormat.format(fromDate)} – ${outputFormat.format(toDate)}"
            } else {
                "Invalid Date"
            }
        } catch (e: Exception) {
            "Invalid Date"
        }
    }
}