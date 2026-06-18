package com.parikshapro.library.ui.student.pages.dashboard

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.owner.pages.dashboard.scaffold.DashboardNavigationItem
import com.parikshapro.library.ui.student.nav.NavDirectionsStudentDashboard
import dagger.hilt.android.lifecycle.HiltViewModel
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import de.palm.composestateevents.triggered
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Named

data class StudentDashboardUiState(
    val currentRoute: String = NavDirectionsStudentDashboard.Root.route,
    val activeTab: String? = null,
    val navigationTabs: List<DashboardNavigationItem> = UiConstants.StudentDashboardTabs.TAB_ITEMS,
    val eventSnackbar: StateEventWithContent<String> = consumed(),
)

@HiltViewModel
class StudentDashboardViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_STUDENT_DASHBOARD) val appNavigator: AppNavigator,
) : ViewModel() {
    var uiState by mutableStateOf(StudentDashboardUiState())
        private set

    val navigationChannel = appNavigator.navigationChannel

    init {
        Timber.d("init StudentDashboardViewModel")
    }

    fun onRouteSelected(route: DashboardNavigationItem) {
        if (route.inApp) {
            appNavigator.tryNavigateToInApp(
                route.route,
                popUpToRoute = uiState.activeTab, inclusive = true,
            )
        }
    }

    fun onCurrentRouteChange(routes: String?) {
        if (routes == null) return
        uiState = uiState.copy(currentRoute = routes)

        if (routes == NavDirectionsStudentDashboard.Home.route ||
            routes == NavDirectionsStudentDashboard.Spaces.route ||
            routes == NavDirectionsStudentDashboard.Payments.route ||
            routes == NavDirectionsStudentDashboard.Account.route
        ) {
            uiState = uiState.copy(activeTab = routes)
        }
    }

    fun onConsumedEventSnackbar() {
        uiState = uiState.copy(eventSnackbar = consumed())
    }

    fun triggerEventSnackbar(message: String) {
        uiState = uiState.copy(eventSnackbar = triggered(message))
    }
}
