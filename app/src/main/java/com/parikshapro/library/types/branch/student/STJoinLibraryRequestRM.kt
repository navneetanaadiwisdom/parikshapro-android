package com.parikshapro.library.types.branch.student

import android.os.Parcelable
import com.squareup.moshi.JsonClass
import kotlinx.parcelize.Parcelize

/**
 * Created by Niraj Agent on 11-10-2026
 *
 * Represents a student's request to join a library.
 */
@Parcelize
@JsonClass(generateAdapter = true)
data class STJoinLibraryRequestRM(
    val id: Int? = null,
    val userId: Int? = null,
    val tenantId: String? = null,
    val status: String? = null
) : Parcelable
