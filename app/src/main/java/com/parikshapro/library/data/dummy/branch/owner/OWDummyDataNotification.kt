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
            sourceRequestId = 1,
            requestStatus = DataConstants.Notification.STATUS_PENDING,
            title = "Library join request",
            message = "A student submitted a library join request.",
            createdDate = "2026-08-01T10:00:00.000+0000",
            isAdminRead = false
        ),
        OWNotificationRM(
            id = 102,
            type = DataConstants.Notification.TYPE_SEAT_BOOKING_REQUEST,
            sourceRequestId = 1,
            requestStatus = DataConstants.Notification.STATUS_PENDING,
            title = "Seat booking request",
            message = "A student submitted a seat booking request for seat 10.",
            createdDate = "2026-09-08T08:15:00.000+0000",
            isAdminRead = false
        ),
        OWNotificationRM(
            id = 103,
            type = DataConstants.Notification.TYPE_SEAT_CHANGE_REQUEST,
            sourceRequestId = 2,
            requestStatus = DataConstants.Notification.STATUS_PENDING,
            title = "Seat change request",
            message = "A student requested to change seat from 1 to 5.",
            createdDate = "2026-09-09T09:15:00.000+0000",
            isAdminRead = false
        ),
        OWNotificationRM(
            id = 104,
            type = DataConstants.Notification.TYPE_SEAT_REMOVE_REQUEST,
            sourceRequestId = 3,
            requestStatus = DataConstants.Notification.STATUS_REJECTED,
            title = "Seat remove request",
            message = "A student requested to remove their seat 3.",
            createdDate = "2026-09-10T10:15:00.000+0000",
            isAdminRead = false
        ),
        OWNotificationRM(
            id = 105,
            type = DataConstants.Notification.TYPE_LOCKER_BOOKING_REQUEST,
            sourceRequestId = 1,
            requestStatus = DataConstants.Notification.STATUS_PENDING,
            title = "Locker booking request",
            message = "A student submitted a locker booking request for locker 10.",
            createdDate = "2026-09-11T11:15:00.000+0000",
            isAdminRead = false
        ),
        OWNotificationRM(
            id = 106,
            type = DataConstants.Notification.TYPE_LOCKER_CHANGE_REQUEST,
            sourceRequestId = 2,
            requestStatus = DataConstants.Notification.STATUS_APPROVED,
            title = "Locker change request",
            message = "A student requested to change locker from 1 to 5.",
            createdDate = "2026-09-12T12:15:00.000+0000",
            isAdminRead = false
        ),
        OWNotificationRM(
            id = 107,
            type = DataConstants.Notification.TYPE_LOCKER_REMOVE_REQUEST,
            sourceRequestId = 3,
            requestStatus = DataConstants.Notification.STATUS_PENDING,
            title = "Locker remove request",
            message = "A student requested to remove their locker 3.",
            createdDate = "2026-09-13T13:15:00.000+0000",
            isAdminRead = false
        ),
        OWNotificationRM(
            id = 108,
            type = DataConstants.Notification.TYPE_SEAT_PAYMENT_REQUEST,
            sourceRequestId = 12, // Placeholder ID for payment
            requestStatus = DataConstants.Notification.STATUS_APPROVED,
            title = "Seat payment request",
            message = "A student submitted a seat payment of Rs 300.",
            createdDate = "2026-09-05T13:51:53.944+0000",
            isAdminRead = true
        )
    )
}
