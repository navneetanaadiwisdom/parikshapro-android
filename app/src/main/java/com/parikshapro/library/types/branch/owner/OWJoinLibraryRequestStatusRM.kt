package com.parikshapro.library.types.branch.owner

import android.os.Parcelable
import com.parikshapro.library.types.students.StudentRM
import com.squareup.moshi.JsonClass
import kotlinx.parcelize.Parcelize

/**
 * Created by Niraj on 29-10-2026
 *
 * Represents the status response after approving or rejecting a join library request.
 */
@Parcelize
@JsonClass(generateAdapter = true)
data class OWJoinLibraryRequestStatusRM(
    val id: Int? = null,
    val userId: Int? = null,
    val tenantId: String? = null,
    val status: String? = null,
    val student: StudentRM? = null
) : Parcelable
