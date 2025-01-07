package com.parikshapro.library.ui

import android.util.SparseArray
import com.parikshapro.library.R
import com.parikshapro.library.ui.UiConstants.DashboardTabs.HOME
import com.parikshapro.library.ui.UiConstants.DashboardTabs.PAYMENTS
import com.parikshapro.library.ui.UiConstants.DashboardTabs.SEATS
import com.parikshapro.library.ui.UiConstants.DashboardTabs.STUDENTS

/**
 * Created by Niraj on 3-01-2025.
 */
object UiConstants {

    object AppRoute {
        const val DASHBOARD = "dashboard"
        const val LABS_MULTI_NAV = "labsMultiNav"
        const val ROOT = "root"
    }

    object DashboardRoutes {


        val ROUTE_NAMES: Map<String, String> = mapOf(
            HOME to "Home",
            SEATS to "Seats",
            STUDENTS to "Students",
            PAYMENTS to "Payments"
        )


        val ROUTE_ICONS: Map<String, Int> = mapOf(
            HOME to R.drawable.ic_if_drawer_menu,
            SEATS to R.drawable.ic_if_drawer_menu,
            STUDENTS to R.drawable.ic_if_drawer_menu,
            PAYMENTS to R.drawable.ic_if_drawer_menu
        )

        val TABS = listOf(DashboardTabs.HOME, DashboardTabs.SEATS, DashboardTabs.STUDENTS, DashboardTabs.PAYMENTS)
    }

    object DashboardTabs {

        const val HOME = "home"
        const val SEATS = "seats"
        const val STUDENTS = "students"

        const val PAYMENTS = "payments"


    }


}

