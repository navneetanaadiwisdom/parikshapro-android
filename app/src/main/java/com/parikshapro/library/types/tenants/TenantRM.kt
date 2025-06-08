package com.parikshapro.library.types.tenants

import com.squareup.moshi.JsonClass


/**
 * Created by Niraj on 8/06/2025
 */

@JsonClass(generateAdapter = true)
data class TenantRM(
    val tenantId: String,
    val organizationName: String?,
    val emailId: String?,
    val logoPath: String?,
    val contact: String?,
    val whatsAppContact: String?,
    val address: String?,
    val city: String?,
    val state: String?,
    val zipcode: String?,
    val country: String?,
    val isActive: Boolean,
    val qrCodePath: String?
)
