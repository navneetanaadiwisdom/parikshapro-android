package com.parikshapro.library.data.remote.api.branch.student.notifications

import com.parikshapro.library.BuildConfig
import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.types.branch.student.STNotificationRM
import com.parikshapro.library.types.branch.student.STUnreadCountRM
import kotlinx.coroutines.flow.first
import retrofit2.Response

/**
 * Created by Niraj Agent on 10-09-2026
 */
class STNotificationsApiPointDispatcher(
    private val real: STNotificationsApiPoint,
    private val mock: STNotificationsApiPoint,
    private val preferenceStorage: PreferenceStorage
) : STNotificationsApiPoint {

    private suspend fun isMock(): Boolean {
        return if (BuildConfig.DEBUG_OVERALL) {
            preferenceStorage.isMockMode.first() ?: true
        } else {
            false
        }
    }

    override suspend fun getNotifications(
        userId: Int,
        unreadOnly: Boolean?
    ): Response<List<STNotificationRM>> {
        return if (isMock()) mock.getNotifications(userId, unreadOnly) else real.getNotifications(userId, unreadOnly)
    }

    override suspend fun getUnreadCount(userId: Int): Response<STUnreadCountRM> {
        return if (isMock()) mock.getUnreadCount(userId) else real.getUnreadCount(userId)
    }

    override suspend fun markAsRead(id: Int): Response<STNotificationRM> {
        return if (isMock()) mock.markAsRead(id) else real.markAsRead(id)
    }

    override suspend fun markAllAsRead(userId: Int): Response<STUnreadCountRM> {
        return if (isMock()) mock.markAllAsRead(userId) else real.markAllAsRead(userId)
    }
}
