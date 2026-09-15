package com.parikshapro.library.data.remote.api.branch.owner.notifications

import com.parikshapro.library.data.remote.base.handleApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

/**
 * Created by Niraj Agent on 15-09-2026
 */
class OWNotificationsApi @Inject constructor(
    private val apiPoint: OWNotificationsApiPoint
) {

    suspend fun getNotifications(unreadOnly: Boolean? = null) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.getNotifications(unreadOnly) }
    }

    suspend fun getUnreadCount() = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.getUnreadCount() }
    }

    suspend fun markAsRead(id: Int) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.markAsRead(id) }
    }

    suspend fun markAllAsRead() = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.markAllAsRead() }
    }

}
