package com.parikshapro.library.domain.owner.notifications

import com.parikshapro.library.data.remote.api.branch.owner.notifications.OWNotificationsApi
import com.parikshapro.library.data.remote.base.ApiResult
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.types.branch.owner.OWNotificationRM
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Created by Niraj Agent on 15-09-2026
 */
@Singleton
class OWNotificationsRepository @Inject constructor(
    private val notificationsApi: OWNotificationsApi
) {

    suspend fun getNotifications(unreadOnly: Boolean? = null): DomainResult<List<OWNotificationRM>> {
        val apiResult = notificationsApi.getNotifications(unreadOnly)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }

    suspend fun getUnreadCount(): DomainResult<Int> {
        val apiResult = notificationsApi.getUnreadCount()
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data.count)
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }

    suspend fun markAsRead(id: Int): DomainResult<OWNotificationRM> {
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

    suspend fun markAllAsRead(): DomainResult<Int> {
        val apiResult = notificationsApi.markAllAsRead()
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
