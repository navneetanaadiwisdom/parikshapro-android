package com.parikshapro.library.ui.pages.configure.forms

import android.net.Uri
import com.parikshapro.library.data.remote.api.parts.tenants.dto.TenantEditDto
import com.parikshapro.library.types.tenants.TenantRM


/**
 * Created by Niraj on 14-08-2025
 */
data class TenantInfoFormState (
    val organizationName: String = "",
   val emailId: String = "",
    val contact: String = "",
    val contactCode: String = "+91",
    val whatsAppContact: String = "",
    val whatsAppContactFromServer: String = "",

    val whatsAppContactCode: String = "+91",
    val sameAsContact: Boolean = true,


    val logoPath: String? = null,
    val avatarUri: Uri? = null,
    val avatarSynced: Boolean = false,

    val isEnabled: Boolean = false,
    val submissionSuccess: Boolean = false
) {

    fun toggleSameAsContact(isSameAsContact: Boolean): TenantInfoFormState {

        return copy(
            sameAsContact = isSameAsContact,
            whatsAppContact = if (isSameAsContact) contact else whatsAppContactFromServer,

            )

    }


    fun isValid(): Boolean {
        return organizationName.isNotBlank() &&
                contact.isNotBlank()
        // TODO add registrationDate validation
    }

    fun isModified(tenant: TenantRM?): Boolean {
        return tenant?.let {
            organizationName != it.organizationName ||
                    emailId != (it.emailId ?: "") ||
                    contact != (it.contact ?: "") ||
                    whatsAppContact != (it.whatsAppContact ?: "") ||
                    sameAsContact != it.sameAsContact() ||
                    logoPath != it.logoPath ||
                    avatarUri != null && !avatarSynced
        } ?: true
    }

    fun bind(tenant: TenantRM): TenantInfoFormState {
        return copy(
            organizationName = tenant.organizationName.orEmpty(),
            emailId = tenant.emailId.orEmpty(),
            contact = tenant.contact.orEmpty(),
            whatsAppContact = tenant.whatsAppContact.orEmpty(),
            whatsAppContactFromServer = tenant.whatsAppContact.orEmpty(),
            sameAsContact = tenant.sameAsContact(),
            logoPath = tenant.logoPath,

            )
    }

    fun toDto(tenant: TenantRM?): TenantEditDto {
        return TenantEditDto.fromTenant(tenant).copy(
            organizationName = organizationName.trimEnd(),
            emailId = emailId.trimEnd().ifBlank { null },
            contact = contact,
            whatsAppContact = if (sameAsContact) contact else whatsAppContact.ifBlank { "" },
           logoPath = logoPath
        )
    }
}