package com.parikshapro.library.types.users

import android.os.Parcelable
import com.squareup.moshi.JsonClass
import kotlinx.parcelize.Parcelize


/**
 * Created by Niraj on 10-09-2025
 */

@Parcelize
@JsonClass(generateAdapter = true)
class AuthGoogleUserRM(val name: String? = null,
                       val message: String? = null,
                       val email: String) : Parcelable {

    /*{
        "name": "Junkielabs Test",
        "message": "User junkielabs.test@gmail.com logged in",
        "email": "junkielabs.test@gmail.com"
    }*/
}