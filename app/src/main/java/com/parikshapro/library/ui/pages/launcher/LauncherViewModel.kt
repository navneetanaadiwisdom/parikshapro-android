package com.parikshapro.library.ui.pages.launcher

import androidx.lifecycle.ViewModel
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.owner.nav.NavDirectionsOwnerDashboard
import com.parikshapro.library.ui.student.nav.NavDirectionsStudentAuth
import com.parikshapro.library.ui.student.nav.NavDirectionsStudentDashboard
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import javax.inject.Named

/**
 * Created by Niraj on 18-06-2026
 */
@HiltViewModel
class LauncherViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
) : ViewModel() {

    fun navigateToOwnerSpace() {
        appNavigator.tryNavigateToOtherApp(
            route = null,
            startRoute = NavDirectionsOwnerDashboard.Home.route,
            appRoute = UiConstants.AppRoute.OWNER_DASHBOARD,
            popUpToRoute = "launcher_page",
            inclusive = true,
        )
    }

    fun navigateToStudentSpace() {
        appNavigator.tryNavigateToOtherApp(
            route = null,
            startRoute = NavDirectionsStudentDashboard.Root.route,
            appRoute = UiConstants.AppRoute.STUDENT_DASHBOARD,
            popUpToRoute = "launcher_page",
            inclusive = true,
        )
    }


    fun navigateToStudentAuth() {
        appNavigator.tryNavigateToInApp(
            route = NavDirectionsStudentAuth.Selector.route
        )
    }
}
