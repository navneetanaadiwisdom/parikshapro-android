package com.parikshapro.library.data.dummy.branch.student

import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.types.branch.student.STNotificationRM

/**
 * Created by Niraj Agent on 10-09-2026
 */
object STDummyDataNotification {

    val NOTIFICATION_101 = STNotificationRM(
        id = 101,
        userId = 75,
        tenantId = "demolib",
        sourceRequestId = 11,
        type = DataConstants.Notification.TYPE_JOIN_LIBRARY_REQUEST,
        requestStatus = DataConstants.Notification.STATUS_APPROVED,
        title = "Library join request",
        message = "Your library join request was approved.",
        link = "join-library-request/11",
        createdDate = "2026-08-01T10:00:00.000+0000",
        isStudentRead = true
    )

    val NOTIFICATION_102 = STNotificationRM(
        id = 102,
        userId = 75,
        tenantId = "demolib",
        sourceRequestId = 21,
        type = DataConstants.Notification.TYPE_SEAT_BOOKING_REQUEST,
        requestStatus = DataConstants.Notification.STATUS_PENDING,
        title = "Seat booking request",
        message = "Your seat booking request for seat 5 is pending approval.",
        link = "seat-request/21",
        createdDate = "2026-09-08T08:15:00.000+0000",
        isStudentRead = false
    )

    val NOTIFICATION_103 = STNotificationRM(
        id = 103,
        userId = 75,
        tenantId = "demolib",
        sourceRequestId = 22,
        type = DataConstants.Notification.TYPE_SEAT_CHANGE_REQUEST,
        requestStatus = DataConstants.Notification.STATUS_APPROVED,
        title = "Seat change request",
        message = "Your seat change request from seat 3 to seat 8 was approved.",
        link = "seat-request/22",
        createdDate = "2026-09-07T09:00:00.000+0000",
        isStudentRead = false
    )

    val NOTIFICATION_104 = STNotificationRM(
        id = 104,
        userId = 75,
        tenantId = "demolib",
        sourceRequestId = 23,
        type = DataConstants.Notification.TYPE_SEAT_REMOVE_REQUEST,
        requestStatus = DataConstants.Notification.STATUS_REJECTED,
        title = "Seat remove request",
        message = "Your seat remove request for seat 5 was rejected.",
        link = "seat-request/23",
        createdDate = "2026-09-06T12:00:00.000+0000",
        isStudentRead = false
    )

    val NOTIFICATION_105 = STNotificationRM(
        id = 105,
        userId = 75,
        tenantId = "demolib",
        sourceRequestId = 31,
        type = DataConstants.Notification.TYPE_LOCKER_BOOKING_REQUEST,
        requestStatus = DataConstants.Notification.STATUS_PENDING,
        title = "Locker booking request",
        message = "Your locker booking request for locker 12 is pending approval.",
        link = "locker-request/31",
        createdDate = "2026-09-08T09:30:00.000+0000",
        isStudentRead = false
    )

    val NOTIFICATION_106 = STNotificationRM(
        id = 106,
        userId = 75,
        tenantId = "demolib",
        sourceRequestId = 32,
        type = DataConstants.Notification.TYPE_LOCKER_CHANGE_REQUEST,
        requestStatus = DataConstants.Notification.STATUS_CANCELLED,
        title = "Locker change request",
        message = "Your locker change request from locker 4 to locker 9 was cancelled.",
        link = "locker-request/32",
        createdDate = "2026-09-05T14:00:00.000+0000",
        isStudentRead = true
    )

    val NOTIFICATION_107 = STNotificationRM(
        id = 107,
        userId = 75,
        tenantId = "demolib",
        sourceRequestId = 33,
        type = DataConstants.Notification.TYPE_LOCKER_REMOVE_REQUEST,
        requestStatus = DataConstants.Notification.STATUS_APPROVED,
        title = "Locker remove request",
        message = "Your locker remove request for locker 7 was approved.",
        link = "locker-request/33",
        createdDate = "2026-09-04T16:00:00.000+0000",
        isStudentRead = true
    )

    val NOTIFICATION_108 = STNotificationRM(
        id = 108,
        userId = 75,
        tenantId = "demolib",
        sourceRequestId = 5,
        type = DataConstants.Notification.TYPE_SEAT_PAYMENT_REQUEST,
        requestStatus = DataConstants.Notification.STATUS_PENDING,
        title = "Congrats !!, You seat has been updated to 23 in Andh Library",
        message = "Your seat payment of Rs 300 for seat 22 is pending approval.",
        link = "seat-payment-request/5",
        createdDate = "2026-09-05T13:51:53.944+0000",
        isStudentRead = false
    )

    val NOTIFICATION_109 = STNotificationRM(
        id = 109,
        userId = 75,
        tenantId = "demolib",
        sourceRequestId = 2,
        type = DataConstants.Notification.TYPE_LOCKER_PAYMENT_REQUEST,
        requestStatus = DataConstants.Notification.STATUS_APPROVED,
        title = "Locker No. 12 is assigned in Common Library",
        message = "Your locker payment of Rs 100 for locker 19 was approved.",
        link = "locker-payment-request/2",
        createdDate = "2026-09-05T13:40:00.000+0000",
        isStudentRead = true
    )

    val NOTIFICATIONS = listOf(
        NOTIFICATION_108, NOTIFICATION_109, NOTIFICATION_102, 
        NOTIFICATION_105, NOTIFICATION_103, NOTIFICATION_104, 
        NOTIFICATION_106, NOTIFICATION_107, NOTIFICATION_101
    )
}
