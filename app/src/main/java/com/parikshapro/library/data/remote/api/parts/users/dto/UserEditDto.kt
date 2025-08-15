package com.parikshapro.library.data.remote.api.parts.users.dto

import com.parikshapro.library.data.remote.api.parts.tenants.dto.TenantEditDto
import com.parikshapro.library.types.tenants.TenantRM
import com.squareup.moshi.JsonClass


/**
 * Created by Niraj on 15-08-2025
 */
@JsonClass(generateAdapter = true)
data class UserEditDto(
    val firstName: String? = null,
    val middleName: String? = null,
    val lastName: String? = null,

    val contact: String? = null,
    val whatsAppContact: String? = null,

    val photoPath: String? =  null,
    val gender : String? = null,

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