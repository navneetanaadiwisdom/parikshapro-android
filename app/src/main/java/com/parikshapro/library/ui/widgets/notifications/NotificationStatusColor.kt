package com.parikshapro.library.ui.widgets.notifications

import androidx.compose.ui.graphics.Color
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.ui.resources.values.TdResColors

fun notificationStatusColor(requestStatus: String?): Color {
    return when (requestStatus) {
        DataConstants.Notification.STATUS_APPROVED -> TdResColors.StateGreen
        DataConstants.Notification.STATUS_REJECTED -> TdResColors.StateErrorRed
        DataConstants.Notification.STATUS_PENDING -> TdResColors.blue
        DataConstants.Notification.STATUS_CANCELLED -> TdResColors.StateSand
        else -> TdResColors.blue
    }
}

fun isDecidedRequestStatus(requestStatus: String?): Boolean {
    return when (requestStatus?.uppercase()) {
        DataConstants.Notification.STATUS_APPROVED,
        DataConstants.Notification.STATUS_REJECTED,
        DataConstants.Notification.STATUS_CANCELLED -> true
        else -> false
    }
}

fun requestStatusLabel(requestStatus: String?): String {
    return when (requestStatus?.uppercase()) {
        DataConstants.Notification.STATUS_APPROVED -> "Approved"
        DataConstants.Notification.STATUS_REJECTED -> "Rejected"
        DataConstants.Notification.STATUS_CANCELLED -> "Cancelled"
        DataConstants.Notification.STATUS_PENDING -> "Waiting For Approval"
        else -> "Waiting For Approval"
    }
}
