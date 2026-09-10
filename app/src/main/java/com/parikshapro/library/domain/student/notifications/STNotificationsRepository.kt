package com.parikshapro.library.domain.student.notifications

import com.parikshapro.library.data.remote.api.branch.student.notifications.STNotificationsApi
import com.parikshapro.library.data.remote.base.ApiResult
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.types.branch.student.STNotificationRM
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Created by Niraj Agent on 10-09-2026
 */
@Singleton
class STNotificationsRepository @Inject constructor(
    private val notificationsApi: STNotificationsApi
) {

    suspend fun getNotifications(userId: Int, unreadOnly: Boolean? = null): DomainResult<List<STNotificationRM>> {
        val apiResult = notificationsApi.getNotifications(userId, unreadOnly)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }

    suspend fun getUnreadCount(userId: Int): DomainResult<Int> {
        val apiResult = notificationsApi.getUnreadCount(userId)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data.count)
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }

    suspend fun markAsRead(id: Int): DomainResult<STNotificationRM> {
        val apiResult = notificationsApi.markAsRead(id)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }

    suspend fun markAllAsRead(userId: Int): DomainResult<Int> {
        val apiResult = notificationsApi.markAllAsRead(userId)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data.count)
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }
}
