package com.parikshapro.library.ui.pages.configure.forms

import android.net.Uri
import com.parikshapro.library.data.remote.api.parts.tenants.dto.TenantEditDto
import com.parikshapro.library.types.tenants.TenantRM


/**
 * Created by Niraj on 14-08-2025
 */
data class TenantDocumentFormState (

    val qrCodePath: String? = null,




    val qrCodeUri: Uri? = null,
    val qrCodeSynced: Boolean = false,

    val isEnabled: Boolean = false,
    val submissionSuccess: Boolean = false
) {


    fun isValid(): Boolean {
        return true
    }

    fun isModified(tenant: TenantRM?): Boolean {
        return tenant?.let {
                    qrCodeUri != null && !qrCodeSynced
        } ?: true
    }

    fun bind(tenant: TenantRM): TenantDocumentFormState {
        return copy(
            qrCodePath = tenant.qrCodePath

        )
    }

    fun toDto(tenant: TenantRM?): TenantEditDto {
        return TenantEditDto.fromTenant(tenant).copy(

            qrCodePath = qrCodePath,

            )
    }
}