package com.parikshapro.library.data.remote.api.parts.tenants.dto

import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.types.tenants.TenantRM
import com.squareup.moshi.JsonClass


/**
 * Created by Niraj on 14-08-2025
 */
@JsonClass(generateAdapter = true)
data class TenantEditDto(

    val tenantId: String? = null,
    val organizationName: String? = null,
    val emailId: String? = null,
    val contact: String? = null,
    val whatsAppContact: String? = null,


    val logoPath: String? =  null,
    val qrCodePath : String? = null,

    val address: String? =null, // "Patna city",
    val city: String? =null, // "patna",
    val state: String? =null, // "Bihar",
    val zipcode: String? =null, // "800008",
    val country: String? =null, // "India",
) {
    companion object {
        fun fromTenant(tenant: TenantRM?): TenantEditDto {
            return if (tenant == null) {
                TenantEditDto()
            } else {
                TenantEditDto(
                    tenantId = tenant.tenantId,
                    organizationName = tenant.organizationName,
                    emailId = tenant.emailId,
                    contact = tenant.contact,
                    whatsAppContact = tenant.whatsAppContact,
                    logoPath = tenant.logoPath,

                    qrCodePath = tenant.qrCodePath,


                    address = tenant.address,
                    city = tenant.city,
                    state = tenant.state,
                    zipcode = tenant.zipcode,
                    country = tenant.country
                )
            }
        }
    }
}