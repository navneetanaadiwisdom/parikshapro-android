package com.parikshapro.library.data.remote.api.branch.student.notifications

import com.parikshapro.library.data.remote.api.parts.auth.internal.AuthorizedStudent
import com.parikshapro.library.types.branch.student.STNotificationRM
import com.parikshapro.library.types.branch.student.STUnreadCountRM
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * Created by Niraj Agent on 10-09-2026
 */
interface STNotificationsApiPoint {

    @AuthorizedStudent
    @GET("v1/student/notifications")
    suspend fun getNotifications(
        @Query("userId") userId: Int,
        @Query("unreadOnly") unreadOnly: Boolean? = null
    ): Response<List<STNotificationRM>>

    @AuthorizedStudent
    @GET("v1/student/notifications/unread-count")
    suspend fun getUnreadCount(
        @Query("userId") userId: Int
    ): Response<STUnreadCountRM>

    @AuthorizedStudent
    @PUT("v1/student/notifications/{id}/read")
    suspend fun markAsRead(
        @Path("id") id: Int
    ): Response<STNotificationRM>

    @AuthorizedStudent
    @PUT("v1/student/notifications/read-all")
    suspend fun markAllAsRead(
        @Query("userId") userId: Int
    ): Response<com.parikshapro.library.types.branch.student.STUnreadCountRM> // Reusing count or just use Map/Boolean if response is simple

}
