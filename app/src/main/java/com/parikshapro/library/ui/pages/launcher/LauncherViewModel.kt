package com.parikshapro.library.ui.pages.launcher

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.parts.auth.AuthRepository
import com.parikshapro.library.domain.parts.students.StudentsRepository
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.owner.nav.NavDirectionsOwnerDashboard
import com.parikshapro.library.ui.student.nav.NavDirectionsStudentAuth
import com.parikshapro.library.ui.student.nav.NavDirectionsStudentDashboard
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Named

/**
 * Created by Niraj on 18-06-2026
 */
@HiltViewModel
class LauncherViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    val authRepository: AuthRepository,
) : ViewModel() {

    fun navigateToOwnerSpace() {

        viewModelScope.launch {
            authRepository.switchRole(DataConstants.Auth.ROLE_LIBRARY)

            appNavigator.tryNavigateToOtherApp(
                route = null,
                startRoute = NavDirectionsOwnerDashboard.Home.route,
                appRoute = UiConstants.AppRoute.OWNER_DASHBOARD,
                popUpToRoute = "launcher_page",
                inclusive = true,
            )
        }

    }

    fun navigateToStudentSpace() {

        viewModelScope.launch {
            authRepository.switchRole(DataConstants.Auth.ROLE_STUDENT)

            appNavigator.tryNavigateToOtherApp(
                route = null,
                startRoute = NavDirectionsStudentDashboard.Root.route,
                appRoute = UiConstants.AppRoute.STUDENT_DASHBOARD,
                popUpToRoute = "launcher_page",
                inclusive = true,
            )

        }
    }


    fun navigateToStudentAuth() {
        viewModelScope.launch {
            authRepository.switchRole(DataConstants.Auth.ROLE_STUDENT)

            appNavigator.tryNavigateToInApp(
                route = NavDirectionsStudentAuth.Selector.route
            )
        }
    }
}
