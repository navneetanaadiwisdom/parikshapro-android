package com.parikshapro.library.data.remote.api.branch.student.notifications

import com.parikshapro.library.data.remote.base.handleApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

/**
 * Created by Niraj Agent on 10-09-2026
 */
class STNotificationsApi @Inject constructor(
    private val apiPoint: STNotificationsApiPoint
) {

    suspend fun getNotifications(userId: Int, unreadOnly: Boolean? = null) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.getNotifications(userId, unreadOnly) }
    }

    suspend fun getUnreadCount(userId: Int) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.getUnreadCount(userId) }
    }

    suspend fun markAsRead(id: Int) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.markAsRead(id) }
    }

    suspend fun markAllAsRead(userId: Int) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.markAllAsRead(userId) }
    }

}
