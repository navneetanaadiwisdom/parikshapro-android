package com.parikshapro.library.data.remote.api.branch.owner.notifications

import com.parikshapro.library.data.remote.api.parts.auth.internal.Authorized
import com.parikshapro.library.types.branch.owner.OWNotificationRM
import com.parikshapro.library.types.branch.owner.OWUnreadCountRM
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * Created by Niraj Agent on 15-09-2026
 */
interface OWNotificationsApiPoint {

    @Authorized
    @GET("v1/admin/notifications")
    suspend fun getNotifications(
        @Query("unreadOnly") unreadOnly: Boolean? = null
    ): Response<List<OWNotificationRM>>

    @Authorized
    @GET("v1/admin/notifications/unread-count")
    suspend fun getUnreadCount(): Response<OWUnreadCountRM>

    @Authorized
    @PUT("v1/admin/notifications/{id}/read")
    suspend fun markAsRead(
        @Path("id") id: Int
    ): Response<OWNotificationRM>

    @Authorized
    @PUT("v1/admin/notifications/read-all")
    suspend fun markAllAsRead(): Response<OWUnreadCountRM>

}
