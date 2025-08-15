package com.parikshapro.library.ui.pages.account.forms

import android.net.Uri
import com.parikshapro.library.data.remote.api.parts.tenants.dto.TenantEditDto
import com.parikshapro.library.data.remote.api.parts.users.dto.UserEditDto
import com.parikshapro.library.types.users.UserDetailRM


/**
 * Created by Niraj on 15-08-2025
 */
data class UserInfoFormState (
    val firstName: String = "",
    val middleName: String = "",
    val lastName: String = "",
//    val emailId: String = "",
    val contact: String = "",
    val contactCode: String = "+91",
    val whatsAppContact: String = "",
    val whatsAppContactFromServer: String = "",

    val whatsAppContactCode: String = "+91",
    val sameAsContact: Boolean = true,

    val gender: String = "",

    val photoPath: String? = null,
    val avatarUri: Uri? = null,
    val avatarSynced: Boolean = false,

    val isEnabled: Boolean = false,
    val submissionSuccess: Boolean = false
) {

    fun toggleSameAsContact(isSameAsContact: Boolean): UserInfoFormState {

        return copy(
            sameAsContact = isSameAsContact,
            whatsAppContact = if (isSameAsContact) contact else whatsAppContactFromServer,

            )

    }


    fun isValid(): Boolean {
        return firstName.isNotBlank() &&
                contact.isNotBlank() &&
                gender.isNotBlank()
        // TODO add registrationDate validation
    }

    fun isModified(tenant: UserDetailRM?): Boolean {
        return tenant?.let {
            firstName != it.firstName ||
                    middleName != (it.middleName ?: "") ||
                    lastName != (it.lastName ?: "") ||
//                    emailId != (it.emailId ?: "") ||
                    contact != (it.contact ?: "") ||
                    whatsAppContact != (it.whatsAppContact ?: "") ||
                    sameAsContact != it.sameAsContact() ||
                    gender != (it.gender ?: "") ||
                    photoPath != it.photoPath ||
                    avatarUri != null && !avatarSynced
        } ?: true
    }

    fun bind(userDetail: UserDetailRM): UserInfoFormState {
        return copy(
            firstName = userDetail.firstName.orEmpty(),
            middleName = userDetail.middleName.orEmpty(),
            lastName = userDetail.lastName.orEmpty(),
//            emailId = tenant.emailId.orEmpty(),
            contact = userDetail.contact.orEmpty(),
            whatsAppContact = userDetail.whatsAppContact.orEmpty(),
            whatsAppContactFromServer = userDetail.whatsAppContact.orEmpty(),
            sameAsContact = userDetail.sameAsContact(),
            gender = userDetail.gender.orEmpty(),
            photoPath = userDetail.photoPath,

            )
    }

    fun toDto(userDetail: UserDetailRM?): UserEditDto {
        return UserEditDto.fromDetail(userDetail).copy(
            firstName = firstName.trimEnd(),
            middleName = middleName.trimEnd().ifBlank { null },
            lastName = lastName.trimEnd(),
//            emailId = emailId.trimEnd().ifBlank { null },
            contact = contact,
            whatsAppContact = if (sameAsContact) contact else whatsAppContact.ifBlank { "" },
            gender = gender.ifBlank { null },
            photoPath = photoPath
        )
    }
}