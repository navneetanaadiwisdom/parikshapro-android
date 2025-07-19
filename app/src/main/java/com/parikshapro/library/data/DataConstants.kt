package com.parikshapro.library.data

import com.parikshapro.library.BuildConfig


/**
 * Created by Niraj on 8/06/2025
 */
object DataConstants {

    object URLS {
        const val PHOTO = BuildConfig.PHOTO_BASE_URL
    }

    object Pagination {
        const val PAGE_SIZE = 20
    }
    object Authorization {
        const val HEADER_X_AUTH_TOKEN = "X-Auth-Token" //Token.X_AUTH_TOKEN
        const val HEADER_X_LIBRARY_TENANT = "X-Library-Tenant"// Token.X_LIBRARY_TENANT

    }
    object TokenType {
        const val AUTH_IN_TENANT = "AUTH_IN_TENANT"
        const val ONLY_TENANT = "ONLY_TENANT"
    }

    object ImageUpload {
        const val TYPE_PHOTO = "photo"
        const val TYPE_GOVT_ID = "govtId"
        const val TYPE_SIGNATURE = "signature"
    }


    object Common {

        val INDIAN_STATES = listOf(
            // States
            "Andhra Pradesh",
            "Arunachal Pradesh",
            "Assam",
            "Bihar",
            "Chhattisgarh",
            "Goa",
            "Gujarat",
            "Haryana",
            "Himachal Pradesh",
            "Jharkhand",
            "Karnataka",
            "Kerala",
            "Madhya Pradesh",
            "Maharashtra",
            "Manipur",
            "Meghalaya",
            "Mizoram",
            "Nagaland",
            "Odisha",
            "Punjab",
            "Rajasthan",
            "Sikkim",
            "Tamil Nadu",
            "Telangana",
            "Tripura",
            "Uttar Pradesh",
            "Uttarakhand",
            "West Bengal",

            // Union Territories
            "Andaman and Nicobar Islands",
            "Chandigarh",
            "Dadra and Nagar Haveli and Daman and Diu",
            "Delhi",
            "Jammu and Kashmir",
            "Ladakh",
            "Lakshadweep",
            "Puducherry"
        )
    }



}