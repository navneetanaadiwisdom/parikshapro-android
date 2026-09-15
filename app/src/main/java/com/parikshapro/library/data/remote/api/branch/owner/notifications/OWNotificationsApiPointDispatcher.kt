package com.parikshapro.library.data.remote.api.branch.owner.notifications

import com.parikshapro.library.BuildConfig
import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.types.branch.owner.OWNotificationRM
import com.parikshapro.library.types.branch.owner.OWUnreadCountRM
import kotlinx.coroutines.flow.first
import retrofit2.Response

/**
 * Created by Niraj Agent on 15-09-2026
 */
class OWNotificationsApiPointDispatcher(
    private val real: OWNotificationsApiPoint,
    private val mock: OWNotificationsApiPoint,
    private val preferenceStorage: PreferenceStorage
) : OWNotificationsApiPoint {

    private suspend fun isMock(): Boolean {
        return if (BuildConfig.DEBUG_OVERALL) {
            preferenceStorage.isMockMode.first() ?: true
        } else {
            false
        }
    }

    override suspend fun getNotifications(
        unreadOnly: Boolean?
    ): Response<List<OWNotificationRM>> {
        return if (isMock()) mock.getNotifications(unreadOnly) else real.getNotifications(unreadOnly)
    }

    override suspend fun getUnreadCount(): Response<OWUnreadCountRM> {
        return if (isMock()) mock.getUnreadCount() else real.getUnreadCount()
    }

    override suspend fun markAsRead(id: Int): Response<OWNotificationRM> {
        return if (isMock()) mock.markAsRead(id) else real.markAsRead(id)
    }

    override suspend fun markAllAsRead(): Response<OWUnreadCountRM> {
        return if (isMock()) mock.markAllAsRead() else real.markAllAsRead()
    }
}
