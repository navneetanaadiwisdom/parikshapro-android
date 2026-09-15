package com.parikshapro.library.data.remote.api.branch.owner.notifications

import com.parikshapro.library.data.dummy.branch.owner.OWDummyDataNotification
import com.parikshapro.library.types.branch.owner.OWNotificationRM
import com.parikshapro.library.types.branch.owner.OWUnreadCountRM
import retrofit2.Response
import javax.inject.Inject

/**
 * Created by Niraj Agent on 15-09-2026
 */
class MockOWNotificationsApiPoint @Inject constructor() : OWNotificationsApiPoint {

    override suspend fun getNotifications(
        unreadOnly: Boolean?
    ): Response<List<OWNotificationRM>> {
        val list = if (unreadOnly == true) {
            OWDummyDataNotification.NOTIFICATIONS.filter { it.adminRead != true }
        } else {
            OWDummyDataNotification.NOTIFICATIONS
        }
        return Response.success(list)
    }

    override suspend fun getUnreadCount(): Response<OWUnreadCountRM> {
        val count = OWDummyDataNotification.NOTIFICATIONS.count { it.adminRead != true }
        return Response.success(OWUnreadCountRM(count = count))
    }

    override suspend fun markAsRead(id: Int): Response<OWNotificationRM> {
        val notification = OWDummyDataNotification.NOTIFICATIONS.find { it.id == id }
            ?.copy(adminRead = true, isAdminRead = true)
            ?: OWDummyDataNotification.NOTIFICATIONS.first().copy(id = id, adminRead = true, isAdminRead = true)
        return Response.success(notification)
    }

    override suspend fun markAllAsRead(): Response<OWUnreadCountRM> {
        return Response.success(OWUnreadCountRM(count = 0))
    }
}
