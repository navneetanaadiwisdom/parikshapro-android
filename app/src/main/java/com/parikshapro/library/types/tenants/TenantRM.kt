package com.parikshapro.library.types.tenants

import android.os.Parcelable
import com.squareup.moshi.JsonClass
import kotlinx.parcelize.Parcelize


/**
 * Created by Niraj on 8/06/2025
 */

@Parcelize
@JsonClass(generateAdapter = true)
data class TenantRM(
    val tenantId: String,
    val organizationName: String? = null,
    val emailId: String? = null,
    val logoPath: String?= null,
    val contact: String?= null,
    val whatsAppContact: String?= null,
    val address: String?= null,
    val city: String?= null,
    val state: String?= null,
    val zipcode: String?= null,
    val country: String?= null,
    val isActive: Boolean,
    val qrCodePath: String?= null
): Parcelable {
    fun sameAsContact(): Boolean{
        return whatsAppContact==contact && contact?.isNotBlank()== true
    }

    fun getContactAndEmail(): String {
        return listOfNotNull(contact?.takeIf { it.isNotBlank() }, emailId?.takeIf { it.isNotBlank() })
            .joinToString(" ")
    }
}
