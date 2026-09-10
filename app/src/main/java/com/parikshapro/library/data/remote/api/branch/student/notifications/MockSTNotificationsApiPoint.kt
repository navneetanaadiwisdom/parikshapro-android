package com.parikshapro.library.data.remote.api.branch.student.notifications

import com.parikshapro.library.data.dummy.branch.student.STDummyDataNotification
import com.parikshapro.library.types.branch.student.STNotificationRM
import com.parikshapro.library.types.branch.student.STUnreadCountRM
import retrofit2.Response
import javax.inject.Inject

/**
 * Created by Niraj Agent on 10-09-2026
 */
class MockSTNotificationsApiPoint @Inject constructor() : STNotificationsApiPoint {

    override suspend fun getNotifications(
        userId: Int,
        unreadOnly: Boolean?
    ): Response<List<STNotificationRM>> {
        val list = if (unreadOnly == true) {
            STDummyDataNotification.NOTIFICATIONS.filter { it.studentRead != true }
        } else {
            STDummyDataNotification.NOTIFICATIONS
        }
        return Response.success(list)
    }

    override suspend fun getUnreadCount(userId: Int): Response<STUnreadCountRM> {
        val count = STDummyDataNotification.NOTIFICATIONS.count { it.studentRead != true }
        return Response.success(STUnreadCountRM(count = count))
    }

    override suspend fun markAsRead(id: Int): Response<STNotificationRM> {
        val notification = STDummyDataNotification.NOTIFICATIONS.find { it.id == id }
            ?.copy(studentRead = true, isStudentRead = true)
            ?: STDummyDataNotification.NOTIFICATION_101.copy(id = id, studentRead = true, isStudentRead = true)
        return Response.success(notification)
    }

    override suspend fun markAllAsRead(userId: Int): Response<STUnreadCountRM> {
        return Response.success(STUnreadCountRM(count = 0))
    }
}
