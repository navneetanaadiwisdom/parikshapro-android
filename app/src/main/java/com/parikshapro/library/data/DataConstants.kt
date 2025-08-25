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
        const val PAGE_SIZE_SMALLEST = 5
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

    object Payment {


        const val MODE_CASH = "CASH"
        const val MODE_UPI = "UPI"

        const val TYPE_MONTHLY_FEE = "MONTHLY_FEE"
        const val TYPE_LOCKER_FEE = "LOCKER_FEE"
        const val TYPE_REGISTRATION_FEE = "REGISTRATION_FEE"



        val MODE_LABELS = listOf(
            MODE_CASH to "Cash",
            MODE_UPI to "UPI"
        )

        val TYPE_LABELS = listOf(
            TYPE_REGISTRATION_FEE to "Registration Fee",
            TYPE_MONTHLY_FEE to "Monthly Fee",
            TYPE_LOCKER_FEE to "Locker Fee",
        )
    }


    object Common {

        val MONTHS_LABELS = listOf(
            "Jan",
            "Feb",
            "Mar",
            "Apr",
            "May",
            "Jun",
            "Jul",
            "Aug",
            "Sep",
            "Oct",
            "Nov",
            "Dec"
        )

        val MONTHS_DETAIL_LABELS = listOf(
            "January",
            "February",
            "March",
            "April",
            "May",
            "June",
            "July",
            "August",
            "September",
            "October",
            "November",
            "December"
        )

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