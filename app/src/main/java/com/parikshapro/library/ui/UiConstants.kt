package com.parikshapro.library.ui

import com.parikshapro.library.R
import com.parikshapro.library.ui.UiConstants.OwnerDashboardRoutes.CONFIGURE
import com.parikshapro.library.ui.UiConstants.OwnerDashboardRoutes.HOME
import com.parikshapro.library.ui.UiConstants.OwnerDashboardRoutes.LOCKERS
import com.parikshapro.library.ui.UiConstants.OwnerDashboardRoutes.OFFICES
import com.parikshapro.library.ui.UiConstants.OwnerDashboardRoutes.PAYMENTS
import com.parikshapro.library.ui.UiConstants.OwnerDashboardRoutes.SEATS
import com.parikshapro.library.ui.UiConstants.OwnerDashboardRoutes.SHIFTS
import com.parikshapro.library.ui.UiConstants.OwnerDashboardRoutes.STUDENTS
import com.parikshapro.library.ui.owner.pages.dashboard.scaffold.DashboardNavigationItem

/**
 * Created by Niraj on 3-01-2025.
 */
object UiConstants {

    object AppRoute {
        const val OWNER_DASHBOARD = "owner_dashboard"
        const val STUDENT_DASHBOARD = "st_dashboard"
//        const val AUTH = "auth"
        const val LABS_MULTI_NAV = "labsMultiNav"
        const val ROOT = "root"
    }

    object OwnerDashboardRoutes {
        const val HOME = "home"
        const val SEATS = "seats"
        const val STUDENTS = "students"
        const val PAYMENTS = "payments"

        const val SHIFTS = "shifts"
        const val OFFICES = "offices"
        const val LOCKERS = "lockers"
        const val CONFIGURE = "configure"
        const val EXPENSES = "expenses"

        const val STUDENT_HOME = "st_home"
        const val STUDENT_SPACES = "st_spaces"
        const val STUDENT_PAYMENTS = "st_payments"
        const val STUDENT_ACCOUNT = "st_account"


        val ROUTE_NAMES: Map<String, String> = mapOf(
            HOME to "Home",
            SEATS to "Seats",
            STUDENTS to "Students",
            PAYMENTS to "Payments",

            SHIFTS to "Shifts",
            OFFICES to "Offices",
            LOCKERS to "Lockers",
            CONFIGURE to "Settings",
            EXPENSES to "Expenses",

            STUDENT_HOME to "Home",
            STUDENT_SPACES to "Spaces",
            STUDENT_PAYMENTS to "Payments",
            STUDENT_ACCOUNT to "Account"
        )


        val ROUTE_ICONS: Map<String, Int> = mapOf(
            HOME to R.drawable.ic_if_home,
            SEATS to R.drawable.ic_if_seats,
            STUDENTS to R.drawable.ic_if_students,
            PAYMENTS to R.drawable.ic_if_payments,
            SHIFTS to R.drawable.ic_if_timer,
            OFFICES to R.drawable.ic_if_book_saved,
            LOCKERS to R.drawable.ic_if_lock,
            CONFIGURE to R.drawable.ic_if_setting_2,
            EXPENSES to R.drawable.ic_if_expense, // Using payments icon as placeholder

            STUDENT_HOME to R.drawable.ic_if_home,
            STUDENT_SPACES to R.drawable.ic_if_seats, // Placeholder for Spaces
            STUDENT_PAYMENTS to R.drawable.ic_if_payments,
            STUDENT_ACCOUNT to R.drawable.ic_security_user_outlined
            )

        /*val TABS = listOf(
            DashboardTabs.HOME,
            DashboardTabs.SEATS,
            DashboardTabs.STUDENTS,
            DashboardTabs.PAYMENTS
        )*/


    }

    object StudentDashboardTabs {

        val TAB_ITEMS = listOf<DashboardNavigationItem>(
            DashboardNavigationItem(
                label = OwnerDashboardRoutes.ROUTE_NAMES.getOrDefault(OwnerDashboardRoutes.STUDENT_HOME, ""),
                inApp = true,
                route = OwnerDashboardRoutes.STUDENT_HOME
            ),
            DashboardNavigationItem(
                label = OwnerDashboardRoutes.ROUTE_NAMES.getOrDefault(OwnerDashboardRoutes.STUDENT_SPACES, ""),
                inApp = true,
                route = OwnerDashboardRoutes.STUDENT_SPACES
            ),
            DashboardNavigationItem(
                label = OwnerDashboardRoutes.ROUTE_NAMES.getOrDefault(OwnerDashboardRoutes.STUDENT_PAYMENTS, ""),
                inApp = true,
                route = OwnerDashboardRoutes.STUDENT_PAYMENTS
            ),
            DashboardNavigationItem(
                label = OwnerDashboardRoutes.ROUTE_NAMES.getOrDefault(OwnerDashboardRoutes.STUDENT_ACCOUNT, ""),
                inApp = true,
                route = OwnerDashboardRoutes.STUDENT_ACCOUNT
            ),
        )

    }

    object OwnerDashboardTabs {

        /* const val HOME = "home"
         const val SEATS = "seats"
         const val STUDENTS = "students"
         const val PAYMENTS = "payments"
         */

        /*val ROUTE_NAMES: Map<String, String> = mapOf(
            HOME to "Home",
            SEATS to "Seats",
            STUDENTS to "Students",
            PAYMENTS to "Payments"
        )*/

        /*val TAB_ITEMS = listOf<DashboardTabItem>(
            DashboardTabItem(
                tabName = DashboardRoutes.ROUTE_NAMES.getOrDefault(HOME, ""),
                inApp = true,
                tabRoute = HOME
            ),
            DashboardTabItem(
                tabName = DashboardRoutes.ROUTE_NAMES.getOrDefault(SEATS, ""),
                inApp = true,
                tabRoute = SEATS
            ),
            DashboardTabItem(
                tabName = DashboardRoutes.ROUTE_NAMES.getOrDefault(STUDENTS, ""),
                inApp = true,
                tabRoute = STUDENTS
            ),
            DashboardTabItem(
                tabName = DashboardRoutes.ROUTE_NAMES.getOrDefault(PAYMENTS, ""),
                inApp = true,
                tabRoute = PAYMENTS
            ),
        )*/

        val TAB_ITEMS = listOf<DashboardNavigationItem>(
            DashboardNavigationItem(
                label = OwnerDashboardRoutes.ROUTE_NAMES.getOrDefault(HOME, ""),
                inApp = true,
                route = HOME
            ),
            DashboardNavigationItem(
                label = OwnerDashboardRoutes.ROUTE_NAMES.getOrDefault(SEATS, ""),
                inApp = true,
                route = SEATS
            ),
            DashboardNavigationItem(
                label = OwnerDashboardRoutes.ROUTE_NAMES.getOrDefault(STUDENTS, ""),
                inApp = true,
                route = STUDENTS
            ),
            DashboardNavigationItem(
                label = OwnerDashboardRoutes.ROUTE_NAMES.getOrDefault(PAYMENTS, ""),
                inApp = true,
                route = PAYMENTS
            ),
        )

    }

    object OwnerDashboardDrawers {


        val DRAWER_OTHERS = listOf<DashboardNavigationItem>(
            DashboardNavigationItem(
                label = OwnerDashboardRoutes.ROUTE_NAMES.getOrDefault(SHIFTS, ""),
                inApp = false,
                route = SHIFTS
            ),
            DashboardNavigationItem(
                label = OwnerDashboardRoutes.ROUTE_NAMES.getOrDefault(OFFICES, ""),
                inApp = false,
                route = OFFICES
            ),
            DashboardNavigationItem(
                label = OwnerDashboardRoutes.ROUTE_NAMES.getOrDefault(LOCKERS, ""),
                inApp = false,
                route = LOCKERS
            ),
            DashboardNavigationItem(
                label = OwnerDashboardRoutes.ROUTE_NAMES.getOrDefault(CONFIGURE, ""),
                inApp = false,
                route = CONFIGURE
            ),
            DashboardNavigationItem(
                label = OwnerDashboardRoutes.ROUTE_NAMES.getOrDefault(OwnerDashboardRoutes.EXPENSES, ""),
                inApp = false,
                route = OwnerDashboardRoutes.EXPENSES
            ),
        )

    }


    object NavigationResultArgs {
//        final String argResultCode = 'resultCode';
//        final String argRequestCode = 'requestCode';
//        final String argData = 'data';
//        final String argMessage = 'message';

        const val RESULT_KEY = "RESULT_KEY";
        const val resultSuccess = 0x10;
        const val resultCanceled = 0x02;
        const val resultFailed = 0x01;
    }

}

