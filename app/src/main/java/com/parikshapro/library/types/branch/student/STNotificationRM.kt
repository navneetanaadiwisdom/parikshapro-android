package com.parikshapro.library.types.branch.student

import android.os.Parcelable
import com.parikshapro.library.R
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.utils.UtilDate.fromIsoToDateOrNull
import com.parikshapro.library.utils.UtilDate.readableDate
import com.squareup.moshi.JsonClass
import kotlinx.parcelize.Parcelize
import java.text.SimpleDateFormat
import java.util.Locale

/**
 * Created by Niraj Agent on 24-08-2026
 */
@Parcelize
@JsonClass(generateAdapter = true)
data class STNotificationRM(
    val id: Int? = null,
    val userId: Int? = null,
    val tenantId: String? = null,
    val sourceRequestId: Int? = null,
    val type: String? = null,
    val requestStatus: String? = null,
    val title: String? = null,
    val message: String? = null,
    val link: String? = null,
    val createdDate: String? = null,
    val updatedDate: String? = null,
    val isStudentRead: Boolean? = null,
    val isAdminRead: Boolean? = null
) : Parcelable {

    val dateDisplay: String
        get() = createdDate.fromIsoToDateOrNull().readableDate(
            SimpleDateFormat("EEEE, d MMMM", Locale.getDefault())
        ) ?: "-"

    val isRead: Boolean
        get() = isStudentRead == true

    val statusDisplay: String
        get() = when (requestStatus) {
            DataConstants.Notification.STATUS_PENDING -> "Pending"
            DataConstants.Notification.STATUS_APPROVED -> "Approved"
            DataConstants.Notification.STATUS_REJECTED -> "Rejected"
            DataConstants.Notification.STATUS_CANCELLED -> "Cancelled"
            else -> requestStatus.orEmpty()
        }

    val iconRes: Int
        get() = when (type) {
            DataConstants.Notification.TYPE_SEAT_PAYMENT_REQUEST,
            DataConstants.Notification.TYPE_SEAT_BOOKING_REQUEST -> R.drawable.ic_if_book_saved

            DataConstants.Notification.TYPE_SEAT_CHANGE_REQUEST -> R.drawable.ic_if_repeat
            DataConstants.Notification.TYPE_SEAT_REMOVE_REQUEST -> R.drawable.ic_if_trash_outlined

            DataConstants.Notification.TYPE_LOCKER_PAYMENT_REQUEST,
            DataConstants.Notification.TYPE_LOCKER_BOOKING_REQUEST -> R.drawable.ic_if_lock

            DataConstants.Notification.TYPE_REGISTRATION_PAYMENT_REQUEST -> R.drawable.ic_if_book_saved

            DataConstants.Notification.TYPE_LOCKER_CHANGE_REQUEST -> R.drawable.ic_if_repeat
            DataConstants.Notification.TYPE_LOCKER_REMOVE_REQUEST -> R.drawable.ic_if_trash_outlined

            DataConstants.Notification.TYPE_JOIN_LIBRARY_REQUEST -> R.drawable.ic_round_apartment_24
            DataConstants.Notification.TYPE_PROFILE_REMINDER -> R.drawable.ic_security_user_outlined
            else -> R.drawable.ic_if_info_circle
        }
}

@JsonClass(generateAdapter = true)
data class STUnreadCountRM(
    val count: Int
)
