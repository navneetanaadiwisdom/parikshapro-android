package com.parikshapro.library.data

import com.parikshapro.library.BuildConfig


/**
 * Created by Niraj on 8/06/2025
 */
object DataConstants {



    object URLS {
        const val PHOTO = BuildConfig.PHOTO_BASE_URL
        const val SUPPORT_CHAT = "https://tawk.to/chat/697aff880c5b971c38a594a6/1jg48h11k"
    }

    object Pagination {
        const val PAGE_SIZE = 20
        const val PAGE_SIZE_SMALLEST = 5
    }

    object Authorization {
        const val HEADER_X_AUTH_TOKEN = "X-Auth-Token" //Token.X_AUTH_TOKEN
        const val HEADER_X_LIBRARY_TENANT = "X-Library-Tenant"// Token.X_LIBRARY_TENANT

        const val SIGN_IN_TYPE_DEFAULT = 1
        const val SIGN_IN_TYPE_GOOGLE_LEGACY = 2

        const val SIGN_IN_TYPE_GOOGLE_CREDENTIAL = 3

    }

    object TokenType {
        const val AUTH_IN_TENANT = "AUTH_IN_TENANT"
        const val AUTH_STUDENT = "AUTH_STUDENT"
        const val ONLY_TENANT = "ONLY_TENANT"
    }

    object ImageUpload {
        const val TYPE_PHOTO = "photo"
        const val TYPE_GOVT_ID = "govtId"
        const val TYPE_SIGNATURE = "signature"
        const val TYPE_PAYMENT_SCREENSHOT = "paymentScreenshot"
    }

    object AppLevel {
        const val APP_NAME = "ParikshaPro"

    }

    object Auth {
        const val ROLE_STUDENT = "STUDENT"
        const val ROLE_LIBRARY = "LIBRARY_ADMIN"

        const val DEFAULT_ROLE = ROLE_LIBRARY
//        const val ROLE_ = "STUDENT"
    }

    object Student {

        const val STATUS_ACTIVE = "ACTIVE"
        const val STATUS_DELETED = "DELETED"
        const val STATUS_NEW = "NEW"
        const val STATUS_REJOINED = "REJOINED"

        val STATUS_LABELS_MAP = mapOf(
            STATUS_ACTIVE to "Active",
            STATUS_DELETED to "Deleted",
            STATUS_NEW to "New",
            STATUS_REJOINED to "Rejoined"
        )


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

    object PaymentRequest {
        const val KIND_SEAT = "SEAT"
        const val KIND_LOCKER = "LOCKER"
        const val KIND_REGISTRATION = "REGISTRATION"
    }

    object ClientPayment {
        val LIBRARY_PAYMENT_STATUS_COMPLETED = "COMPLETED"
        val LIBRARY_PAYMENT_STATUS_PENDING = "PENDING"
        val LIBRARY_PAYMENT_STATUS_FAILTED = "FAILED"
    }


    object SubscriptionPay {
        val STATE_COMPLETED = "COMPLETED"
        val STATE_PENDING = "PENDING"
        val STATE_FAILTED = "FAILED"
    }

    object SubscriptionPackage {
        const val PLAN_TYPE_FREE = "FREE"
        const val PLAN_TYPE_MONTHLY = "MONTHLY"
        const val PLAN_TYPE_YEARLY = "YEARLY"


        val PLAN_TYPES_FEATURE_MAP = mapOf(
            PLAN_TYPE_MONTHLY to listOf(
                "Shift & Office Entry Feature",
                "Student Entry Feature",
                "Payment & Due Entry Feature",
                "Expense Entry Feature",
                "Dashboard for Analytics Feature",
                "Seat Allocation Feature",
                "Pending Due WhatsApp Sharing Feature",
                "Payment Receipt WhatsApp Sharing Feature",
                "Data Export Feature",
                "Access for 1 month",
            ),
            PLAN_TYPE_YEARLY to listOf(
                "Shift & Office Entry Feature",
                "Student Entry Feature",
                "Payment & Due Entry Feature",
                "Expense Entry Feature",
                "Dashboard for Analytics Feature",
                "Seat Allocation Feature",
                "Pending Due WhatsApp Sharing Feature",
                "Payment Receipt WhatsApp Sharing Feature",
                "Data Export Feature",
                "Access for 1 year, 16.67% Saving over Monthly Plan"
            )
        )

        val PLAN_TYPES_ACTION_LABEL_MAP = mapOf(
            PLAN_TYPE_MONTHLY to "Begin Monthly Plan",
            PLAN_TYPE_YEARLY to "Unlock Yearly Access"
        )

        val PLAN_TYPES_BADGE_LABEL_MAP = mapOf(
            PLAN_TYPE_MONTHLY to "Standard",
            PLAN_TYPE_YEARLY to "Most Popular"
        )

        val PLAN_TYPES_METRIC_MAP = mapOf(
            PLAN_TYPE_MONTHLY to "/seat/month",
            PLAN_TYPE_YEARLY to "/seat/year"
        )

    }


    object SeatAllocationRequest {
        const val TYPE_BOOKING = "BOOKING"
        const val TYPE_CHANGE = "CHANGE"
        const val TYPE_REMOVE = "REMOVE"
        const val TYPE_CANCEL = "CANCEL"

        const val STATUS_PENDING = "PENDING"
        const val STATUS_APPROVED = "APPROVED"
        const val STATUS_REJECTED = "REJECTED"
        const val STATUS_CANCELLED = "CANCELLED"
    }

    object LockerAllocationRequest {
        const val TYPE_BOOKING = "BOOKING"
        const val TYPE_CHANGE = "CHANGE"
        const val TYPE_REMOVE = "REMOVE"
        const val TYPE_CANCEL = "CANCEL"

        const val STATUS_PENDING = "PENDING"
        const val STATUS_APPROVED = "APPROVED"
        const val STATUS_REJECTED = "REJECTED"
        const val STATUS_CANCELLED = "CANCELLED"
    }

    object Notification {
        const val TYPE_SEAT_PAYMENT_REQUEST = "SEAT_PAYMENT_REQUEST"
        const val TYPE_SEAT_BOOKING_REQUEST = "SEAT_BOOKING_REQUEST"
        const val TYPE_SEAT_CHANGE_REQUEST = "SEAT_CHANGE_REQUEST"
        const val TYPE_SEAT_REMOVE_REQUEST = "SEAT_REMOVE_REQUEST"

        const val TYPE_LOCKER_PAYMENT_REQUEST = "LOCKER_PAYMENT_REQUEST"
        const val TYPE_LOCKER_BOOKING_REQUEST = "LOCKER_BOOKING_REQUEST"
        const val TYPE_LOCKER_CHANGE_REQUEST = "LOCKER_CHANGE_REQUEST"
        const val TYPE_LOCKER_REMOVE_REQUEST = "LOCKER_REMOVE_REQUEST"
        const val TYPE_REGISTRATION_PAYMENT_REQUEST = "REGISTRATION_PAYMENT_REQUEST"

        const val TYPE_JOIN_LIBRARY_REQUEST = "JOIN_LIBRARY_REQUEST"
        const val TYPE_PROFILE_REMINDER = "PROFILE_REMINDER"

        const val STATUS_PENDING = "PENDING"
        const val STATUS_APPROVED = "APPROVED"
        const val STATUS_REJECTED = "REJECTED"
        const val STATUS_CANCELLED = "CANCELLED"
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

        val INDIA_LABEL = "India"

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
            "New Delhi",
            "Jammu and Kashmir",
            "Ladakh",
            "Lakshadweep",
            "Puducherry"
        )
    }


}