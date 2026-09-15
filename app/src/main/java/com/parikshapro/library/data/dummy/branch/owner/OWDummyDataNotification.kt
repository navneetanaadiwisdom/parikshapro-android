package com.parikshapro.library.data.dummy.branch.owner

import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.types.branch.owner.OWNotificationRM

/**
 * Created by Niraj Agent on 15-09-2026
 */
object OWDummyDataNotification {

    val NOTIFICATIONS = listOf(
        OWNotificationRM(
            id = 101,
            type = DataConstants.Notification.TYPE_JOIN_LIBRARY_REQUEST,
            title = "Library join request",
            message = "A library join request was approved.",
            createdDate = "2026-08-01T10:00:00.000+0000",
            adminRead = true
        ),
        OWNotificationRM(
            id = 102,
            type = DataConstants.Notification.TYPE_SEAT_BOOKING_REQUEST,
            title = "Seat booking request",
            message = "A student submitted a seat booking request for seat 5.",
            createdDate = "2026-09-08T08:15:00.000+0000",
            adminRead = false
        ),
        OWNotificationRM(
            id = 108,
            type = DataConstants.Notification.TYPE_SEAT_PAYMENT_REQUEST,
            title = "Seat payment request",
            message = "A student submitted a seat payment of Rs 300 for seat 22.",
            createdDate = "2026-09-05T13:51:53.944+0000",
            adminRead = false
        )
    )
}
