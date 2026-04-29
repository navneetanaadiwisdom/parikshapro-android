package com.parikshapro.library.types.allocations

import android.os.Parcelable
import com.squareup.moshi.JsonClass
import kotlinx.parcelize.Parcelize
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale


/**
 * Created by Niraj on 24-08-2025
 */
@Parcelize
@JsonClass(generateAdapter = true)
data class PaymentHistoryRM(
    val id: Int,
    val officeId: Int,
    val shiftId: String?,
    val seatNumber: Int?,
    val lockerNumber: Int?,
    val studentId: Int,
    val paymentId: Int,
    val allocationDate: String,  // can be Date if you parse ISO strings
    val transactionId: String,
    val transactionAmount: Double,
    val paymentMode: String,
    val paymentDate: String,
    val validTo: String?,
    val validFrom: String?,
    val createdDate: String?,
    val updatedDate: String?,
    val paymentType: String
) : Parcelable{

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
    val entryDateDisplayFull: String
        get() = createdDate.toDateOrNull()?.let { fullFormat.format(it) } ?: "-"

    val paidOnDisplay: String
        get() = paymentDate.toDateOrNull()?.let { displayFormat.format(it) } ?: "-"

    val paymentDateDisplayFull: String
        get() = paymentDate.toDateOrNull()?.let { fullFormat.format(it) } ?: "-"

    val validFromDisplayFull: String
        get() = validFrom.toDateOrNull()?.let { fullFormat.format(it) } ?: "-"

    val validToDisplayFull: String
        get() = validTo.toDateOrNull()?.let { fullFormat.format(it) } ?: "-"

    val amountFormatted: String
        get() = "₹${transactionAmount}"

    fun getShiftIds(): List<Int> {
        return shiftId?.split(",")?.mapNotNull { id ->
            id.toIntOrNull()
        } ?: emptyList()
    }
}
