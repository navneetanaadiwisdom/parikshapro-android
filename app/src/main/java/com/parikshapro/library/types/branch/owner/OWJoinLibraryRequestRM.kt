package com.parikshapro.library.types.branch.owner

import android.os.Parcelable
import com.parikshapro.library.types.students.StudentRM
import com.squareup.moshi.JsonClass
import kotlinx.parcelize.Parcelize

/**
 * Created by Niraj Agent on 26-08-2026
 *
 * Represents a student's request to join a library from the admin perspective.
 */
@Parcelize
@JsonClass(generateAdapter = true)
data class OWJoinLibraryRequestRM(
    val id: Int? = null,
    val userId: Int? = null,
    val tenantId: String? = null,
    val status: String? = null,
    val student: StudentRM? = null // Enriched with student details for the UI
) : Parcelable