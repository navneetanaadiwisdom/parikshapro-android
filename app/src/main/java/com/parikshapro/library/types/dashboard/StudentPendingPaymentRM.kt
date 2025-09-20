package com.parikshapro.library.types.dashboard

import android.os.Parcelable
import com.squareup.moshi.JsonClass
import kotlinx.parcelize.Parcelize
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale


/**
 * Created by Niraj on 25-08-2025
 */
@Parcelize
@JsonClass(generateAdapter = true)
data class StudentPendingPaymentRM(
    val id: Int,
    val firstName: String?,
    val middleName: String?,
    val lastName: String?,
    val emailId: String?,
    val gender: String?,
    val whatsAppContact: String?,
    val address: String?,
    val city: String?,
    val state: String?,
    val country: String?,
    val zipcode: String?,
    val studentName: String?,
    val contact: String?,
    val officeName: String?,
    val officeId: Int?,
    val shiftIds: String?,
    val shiftName: String?,
    val transactionAmount: Double?,
    val seatNumber: Int?,
    val lockerNumber: Int?,
    val validFrom: String?,
    val validTo: String?,
    val paymentId: Int?,
    val amountDue: Double,
    val paymentMode: String?,
    val transactionId: String?,
    val paymentDate: String?,
    val createdDate: String?,
    val updatedDate: String?,
    val paymentType: String,
    val bloodGroup: String?,
    val guardianName: String?,
    val guardianEmergencyContact: String?,
    val registrationDate: String?,
    val exam: String?,
    val educationalQualification: String?,
    val relation: String?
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

    fun getFirstAndLastName(): String {
        return listOfNotNull(firstName, lastName?.takeIf { it.isNotBlank() })
            .joinToString(" ")
    }

    fun getContactInfo(): String {
        return listOfNotNull(contact, emailId?.takeIf { it.isNotBlank() })
            .joinToString(" ")
    }

    val rangeDisplay: String
        get() {
            val from = validFrom.toDateOrNull()?.let { displayFormat.format(it) } ?: "-"
            val to = validTo.toDateOrNull()?.let { displayFormat.format(it) } ?: "-"
            return "$from – $to"
        }

    val dueDateDisplay: String
        get() = validTo.toDateOrNull()?.let { displayFormat.format(it) } ?: "-"

    val dueDateDisplayFull: String
        get() = validTo.toDateOrNull()?.let { fullFormat.format(it) } ?: "-"


    val amountDueFormatted: String
        get() = "₹${amountDue}"

    fun getShiftIds(): List<Int> {
        return shiftIds?.split(",")?.mapNotNull { id ->
            id.toIntOrNull()
        } ?: emptyList()
    }
}