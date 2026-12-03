package com.parikshapro.library.types.branch.student

import android.net.Uri
import android.os.Parcelable
import com.squareup.moshi.JsonClass
import com.squareup.moshi.Moshi
import kotlinx.parcelize.Parcelize
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Created by Niraj Agent on 08-09-2026
 *
 * // note: don't remove in use comments, in use mean these values are in api response
 */
@Parcelize
@JsonClass(generateAdapter = true)
data class STStudentPendingPaymentRM(
    val officeName: String? = null, // in use
    val officeId: Int? = null, // in use
    val shiftIds: String? = null, // in use
    val shiftName: String? = null, // in use
    val payableAmount: Double? = null, // in use
    val seatNumber: Int? = null, // in use
    val validFrom: String? = null, // in use
    val validTo: String? = null, // in use
    val tenantId: String? = null, // in use
    val lastPayment: STLastPaymentRM? = null, // in use
    val amountDue: Double? = null,
    val studentName: String? = null,
    val contact: String? = null,
    val emailId: String? = null,
    val firstName: String? = null,
    val lastName: String? = null,
    val middleName: String? = null,
    val gender: String? = null,
    val whatsAppContact: String? = null,
    val address: String? = null,
    val city: String? = null,
    val state: String? = null,
    val country: String? = null,
    val zipcode: String? = null,
    val bloodGroup: String? = null,
    val guardianName: String? = null,
    val guardianEmergencyContact: String? = null,
    val registrationDate: String? = null,
    val exam: String? = null,
    val educationalQualification: String? = null,
    val relation: String? = null,
    val paymentId: Int? = null,
    val transactionId: String? = null,
    val paymentDate: String? = null,
    val paymentMode: String? = null,
    val paymentType: String? = null,
    val createdDate: String? = null,
    val updatedDate: String? = null,
    val lockerNumber: Int? = null,
    val qrCodePath: String? = null,
    val seatAllocationId: Int? = null, // in use
    val lockerAllocationId: Int? = null, // in use
    val paymentRequestId: Int? = null // in use
) : Parcelable {

    companion object {
        private val displayFormat = SimpleDateFormat("EEEE, d MMMM", Locale.getDefault())
        private val moshi: Moshi by lazy { Moshi.Builder().build() }
        private val jsonAdapter by lazy { moshi.adapter(STStudentPendingPaymentRM::class.java) }

        fun toEncodedJson(payment: STStudentPendingPaymentRM): String {
            return Uri.encode(jsonAdapter.toJson(payment))
        }

        fun fromEncodedJson(raw: String?): STStudentPendingPaymentRM? {
            if (raw.isNullOrBlank()) return null
            return try {
                jsonAdapter.fromJson(raw)
            } catch (_: Exception) {
                try {
                    jsonAdapter.fromJson(Uri.decode(raw))
                } catch (_: Exception) {
                    null
                }
            }
        }

        private fun String?.toDateOrNull(): Date? {
            if (this == null) return null
            return try {
                SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.getDefault()).parse(this)
            } catch (e: Exception) {
                try {
                     SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS", Locale.getDefault()).parse(this)
                } catch (e2: Exception) {
                     null
                }
            }
        }
    }

    val dueDateDisplay: String
        get() = validTo.toDateOrNull()?.let { displayFormat.format(it) } ?: "-"
        
    val amountDueFormatted: String
        get() = "₹${(payableAmount ?: amountDue ?: 0.0).toInt()}"
}

@Parcelize
@JsonClass(generateAdapter = true)
data class STLastPaymentRM(
    val paymentId: Int? = null,
    val transactionId: String? = null,
    val transactionAmount: Double? = null,
    val paymentMode: String? = null,
    val paymentDate: String? = null,
    val studentId: Int? = null,
    val officeId: Int? = null,
    val shiftId: String? = null,
    val seatNumber: Int? = null,
    val lockerNumber: Int? = null,
    val validTo: String? = null,
    val validFrom: String? = null,
    val updatedDate: String? = null,
    val createdDate: String? = null,
    val isActive: Boolean? = null,
    val year: Int? = null,
    val month: Int? = null,
    val totalTransactionAmount: Double? = null,
    val paymentType: String? = null,
    val studentName: String? = null,
    val autoDeallocation: Boolean? = null,
    val screenshotPath: String? = null
) : Parcelable
