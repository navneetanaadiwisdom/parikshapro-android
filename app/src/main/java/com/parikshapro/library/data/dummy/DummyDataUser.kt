package com.parikshapro.library.data.dummy

import com.parikshapro.library.types.users.UserDetailRM
import com.parikshapro.library.ui.pages.account.forms.UserAddressFormState
import com.parikshapro.library.ui.pages.account.forms.UserInfoFormState
import com.parikshapro.library.ui.pages.configure.forms.TenantInfoFormState
import com.parikshapro.library.ui.pages.students.edit.forms.StudentAddressFormState


/**
 * Created by Niraj on 05-08-2025
 */
object DummyDataUser {
    val USER_DETAIL = UserDetailRM(
        id = 905,
        userId = 1126,
        firstName = "Junkie",
        lastName = "test",
        gender = "MALE",
        contact = "9393949043",
        whatsAppContact = null,
        emailId = "junkielabs.test@gmail.com",
        role = "LIBRARY_ADMIN",
        address = "Patna city",
        city = "patna",
        state = "Bihar",
        zipcode = "800008",
        country = "India",
    )

    val FORM_INFO = UserInfoFormState(

        firstName = "Sonu",
        middleName = "",
        lastName = "Nigam",
        contact = "9840283946",
        contactCode = "+91",
        whatsAppContact = "9840283946",
        whatsAppContactCode = "+91",
        gender = "Male",
        sameAsContact = true,
        photoPath = null,
        isEnabled = true,
        submissionSuccess = false
    )

    val FORM_ADDRESS = UserAddressFormState(
        address = "Patna city",
        city = "patna",
        state = "Bihar",
        zipcode = "800008",
        country = "India",
        usernameError = null,
        isEnabled = true,
        submissionSuccess = false
    )

    /*
    {
    "id": 905,
    "userId": 1126,
    "firstName": "Junkie",
    "lastName": "test",
    "emailId": "junkielabs.test@gmail.com",
    "contact": "9393949043",
    "gender": "MALE",
    "whatsAppContact": null,
    "role": "LIBRARY_ADMIN",
    "clientSubscriptionDto": {
        "clientSubscriptionId": 14,
        "tenantId": "lib123",
        "clientId": 905,
        "subscriptionId": 1,
        "startDate": "2025-06-04T00:00:00.000+0000",
        "endDate": "2025-09-02T00:00:00.000+0000",
        "subscriptionDto": {
            "subscriptionId": 1,
            "planType": "FREE",
            "description": "FREE PLAN",
            "price": 0.00,
            "durationInDays": 90
        }
    }
}
     */

}