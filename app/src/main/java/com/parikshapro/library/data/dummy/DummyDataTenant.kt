package com.parikshapro.library.data.dummy

import com.parikshapro.library.types.locker.LockerAllocationRM
import com.parikshapro.library.types.seats.SeatAllocationRM
import com.parikshapro.library.types.tenants.TenantRM
import com.parikshapro.library.ui.pages.configure.forms.TenantAddressFormState
import com.parikshapro.library.ui.pages.configure.forms.TenantDocumentFormState
import com.parikshapro.library.ui.pages.configure.forms.TenantInfoFormState
import java.util.Date


/**
 * Created by Niraj on 14/08/2025
 */
object DummyDataTenant {


    val TENANT = TenantRM(
        tenantId = "lib123",
        isActive = true,
        organizationName = "Ankit",
        emailId = "ankit.singh@example.com",
        contact = "9876543210",
        whatsAppContact = "9876543210",
        logoPath = "lib123/library/user/photo/images/1126/08-Jul-2025/138_lotuses-6496702_1280.jpg",
        qrCodePath = "lib123/library/user/photo/images/1126/14-Aug-2025/192_Screenshot_20250207-110959.png",
        address = "123, Library Street",
        city = "Patna",
        state = "Bihar",
        country = "India",
        zipcode = "800001"
    )


    val FORM_INFO = TenantInfoFormState(
        organizationName = "Ankit",
        emailId = "nigam@gmail.com",
        contact = "9840283946",
        contactCode = "+91",
        whatsAppContact = "9840283946",
        whatsAppContactCode = "+91",
        sameAsContact = true,
        logoPath = null,
        isEnabled = true,
        submissionSuccess = false
    )

    val FORM_ADDRESS = TenantAddressFormState(
        address = "Patna city",
        city = "patna",
        state = "Bihar",
        zipcode = "800008",
        country = "India",
        usernameError = null,
        isEnabled = true,
        submissionSuccess = false
    )

    val FORM_DOCUMENT = TenantDocumentFormState(
        qrCodePath = "lib123/library/user/signature/images/1126/17-Jul-2025/913_lotuses-6496702_1280.jpg",
        isEnabled = true,
        submissionSuccess = false
    )
    val FORM_DOCUMENT_EMPTY = TenantDocumentFormState(
        isEnabled = true,
        submissionSuccess = false
    )

}