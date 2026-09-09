package com.parikshapro.library.types.branch.student

import android.os.Parcelable
import com.squareup.moshi.JsonClass
import kotlinx.parcelize.Parcelize

/**
 * Created by Niraj Agent on 09-09-2026
 */
@Parcelize
@JsonClass(generateAdapter = true)
data class STLibraryUpiRM(
    val tenantId: String?,
    val organizationName: String?,
    val qrCodePath: String?
) : Parcelable
