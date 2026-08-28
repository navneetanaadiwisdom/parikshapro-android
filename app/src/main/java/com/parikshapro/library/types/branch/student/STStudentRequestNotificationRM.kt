package com.parikshapro.library.types.branch.student

import android.os.Parcelable
import com.squareup.moshi.JsonClass
import kotlinx.parcelize.Parcelize

/**
 * Created by Niraj Agent on 24-08-2026
 */
@Parcelize
@JsonClass(generateAdapter = true)
data class STStudentRequestNotificationRM(
    val id: Int? = null,
    val userId: Int? = null,
    val tenantId: String? = null,
    val type: String? = null,
    val requestStatus: String? = null,
    val adminRead: Boolean? = null,
    val studentRead: Boolean? = null
) : Parcelable
