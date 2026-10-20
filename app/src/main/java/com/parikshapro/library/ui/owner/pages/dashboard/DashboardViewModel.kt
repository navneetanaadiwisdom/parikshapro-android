package com.parikshapro.library.ui.owner.pages.dashboard

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.parts.offices.OfficesRepository
import com.parikshapro.library.domain.owner.notifications.OWNotificationsRepository
import com.parikshapro.library.domain.owner.shared.SharedOwnerRepository
import com.parikshapro.library.domain.parts.students.StudentsRepository
import com.parikshapro.library.types.students.StudentExportedRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.owner.nav.NavDirectionsOwnerApp
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.owner.nav.NavDirectionsOwnerDashboard
import com.parikshapro.library.ui.owner.pages.dashboard.scaffold.DashboardNavigationItem
import com.parikshapro.library.ui.utilities.files.FilesUtilities
import dagger.hilt.android.lifecycle.HiltViewModel
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import de.palm.composestateevents.triggered
import kotlinx.coroutines.launch
import timber.log.Timber
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject
import javax.inject.Named

/**
 * Created by Niraj on 6-01-2025.
 */
data class DashboardUiState(
    val state: Int = 0,
    val activeTabIndex: Int = 0,
    val isInProgress: Boolean = false,
    val isIntroOpen: Boolean = false,
//    val isInitialHomeLoaded: Boolean = false,
    val currentRoute: String = NavDirectionsOwnerDashboard.Root.route,
    val activeTab: String? = null,
    val unreadNotificationCount: Int = 0,

    val navigationTabs: List<DashboardNavigationItem> = UiConstants.OwnerDashboardTabs.TAB_ITEMS,
    val drawerOtherRoutes: List<DashboardNavigationItem> = UiConstants.OwnerDashboardDrawers.DRAWER_OTHERS,

    val eventSnackbar: StateEventWithContent<String> = consumed(),
)

@HiltViewModel
class DashboardViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_OWNER_DASHBOARD) val appNavigator: AppNavigator,
    var mSharedOwnerRepository: SharedOwnerRepository,
    var mOfficesRepository: OfficesRepository,
    var mStudentsRepository: StudentsRepository,
    private val notificationsRepository: OWNotificationsRepository
) : ViewModel() {
    var uiState by mutableStateOf(DashboardUiState())
        private set

    val navigationChannel = appNavigator.navigationChannel

//    var  = false

    init {
        Timber.tag("gjkf").d("init DashboardViewModel $uiState")
        uiState = uiState.copy(state = 1)
        Timber.d("init DashboardViewModel  : : $uiState")
        loadInitial()
    }


    fun navigateBack() {
        appNavigator.tryNavigateBack<Any?>()
    }

    fun navigateToAccount() {
        appNavigator.tryNavigateToOtherApp(
            NavDirectionsOwnerApp.Account.route,
            appRoute = UiConstants.AppRoute.ROOT,
            startRoute = null,
            popUpToRoute = null,
            inclusive = false
        )
    }



    fun navigateToInstruction() {
        appNavigator.tryNavigateToOtherApp(
            NavDirectionsOwnerApp.Helpbook.route,
            appRoute = UiConstants.AppRoute.ROOT,
            startRoute = null,
            popUpToRoute = null,
            inclusive = false
        )
    }

    fun navigateToNotifications() {
        appNavigator.tryNavigateToOtherApp(
            NavDirectionsOwnerApp.OWNotifications.route,
            appRoute = UiConstants.AppRoute.ROOT,
            startRoute = null,
            popUpToRoute = null,
            inclusive = false
        )
    }

    fun navigateToSupportChat() {
        appNavigator.tryNavigateToOtherApp(
            NavDirectionsOwnerApp.SupportChat.route,
            appRoute = UiConstants.AppRoute.ROOT,
            startRoute = null,
            popUpToRoute = null,
            inclusive = false
        )
    }

    fun clearTabSelection() {
        Timber.d("#activeTab: clearTabSelection")
        uiState = uiState.copy(activeTabIndex = 0)
    }

    fun onTabSelect(index: Int) {
        if (index == uiState.activeTabIndex) {
            return
        }
        val popupto = when (uiState.activeTab) {
//            1 -> NavDirectionsDashboard.YesterdayQuiz.route
//            2 -> NavDirectionsDashboard.Leaderboard.route
//            3 -> NavDirectionsDashboard.MyProfile.route
            else -> null
        }

        Timber.d("#activeTab: onTabSelect ${index}")
        uiState = uiState.copy(activeTabIndex = index)


        /*  when (index) {
              1 -> appNavigator.tryNavigateToInApp(
                  NavDirectionsDashboard.YesterdayQuiz.route,
                  popUpToRoute = popupto,
                  inclusive = true
              )

              2 -> appNavigator.tryNavigateToInApp(
                  NavDirectionsDashboard.Leaderboard.route,
                  popUpToRoute = popupto,
                  inclusive = true
              )

              3 -> appNavigator.tryNavigateToInApp(
                  NavDirectionsDashboard.MyProfile.route,
                  popUpToRoute = popupto,
                  inclusive = true
              )
          }*/

    }

    fun setCurrentRoute(routes: String) {

    }


    /* ******************************************************************************
     *                             state
     */

    private fun reloadState() {


        viewModelScope.launch {
            uiState = uiState.copy(isInProgress = true)
//            delay(1400)


        }
    }


    /* *******************************************************************************
     *                                      Navigation
     */


    /*fun onTabSelected(tab: DashboardNavigationItem) {

        appNavigator.tryNavigateToInApp(
            tab.route,
            popUpToRoute = uiState.activeTab, inclusive = true,
        )
    }*/

    fun onRouteSelected(route: DashboardNavigationItem) {

        if(route.inApp){
            appNavigator.tryNavigateToInApp(
                route.route,
                popUpToRoute = uiState.activeTab, inclusive = true,
            )
        }else {
            appNavigator.tryNavigateToOtherApp(
                route.route,
                appRoute = UiConstants.AppRoute.ROOT,
                startRoute = null,
                inclusive = false
            )
        }

        /*
        *  if (item.inApp) item.route else item.appRoute ?: item.route
        * */

       /* appNavigator.tryNavigateToInApp(
            tab.route,
            popUpToRoute = uiState.activeTab, inclusive = true,
        )*/
    }




    fun onCurrentRouteChange(routes: String?) {

        if (routes == null) return;
        uiState = uiState.copy(currentRoute = routes)

        if (routes == NavDirectionsOwnerDashboard.Home.route ||
            routes == NavDirectionsOwnerDashboard.Seats.route ||
            routes == NavDirectionsOwnerDashboard.Payments.route ||
            routes == NavDirectionsOwnerDashboard.Students.route
        ) {
            uiState = uiState.copy(activeTab = routes)
        } else {
        }
    }


    /* ***********************************************************************************
    *                                       Domain
    */

    private fun loadInitial() {
        loadUnreadCount()
        viewModelScope.launch {
            var officeId = mSharedOwnerRepository.getOfficeId()
            if(officeId!=null){
                return@launch

            }
            var officesResult = mOfficesRepository.getPreloadedList(true)
            if(officesResult is DomainResult.Success){
                officesResult.value.firstOrNull()?.let {
                    mSharedOwnerRepository.setOfficeSelected(it)
                }
                return@launch
            }

        }



    }

    fun updateUnreadCount(count: Int) {
        uiState = uiState.copy(unreadNotificationCount = count)
    }

    fun loadUnreadCount() {
        viewModelScope.launch {
            val result = notificationsRepository.getUnreadCount()
            if (result is DomainResult.Success) {
                uiState = uiState.copy(unreadNotificationCount = result.value)
            }
        }
    }

    /* *************************************************************************************
     *                                        Firebase Dynamic Link
     */


    /* ******************************************************************************
        *                            Event
        */

    fun onConsumedEventSnackbar() {
        uiState = uiState.copy(eventSnackbar = consumed())
    }

    fun triggerEventSnackbar(message: String) {
        uiState = uiState.copy(eventSnackbar = triggered(message))
    }


    fun exportStudentsExcel(context: Context) {
        viewModelScope.launch {
            uiState = uiState.copy(isInProgress = true)
            val result = mStudentsRepository.downloadExcel()
            uiState = uiState.copy(isInProgress = false)

            when (result) {
                is DomainResult.Success -> {
                    val timeStamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())
                    val fileName = "Students_$timeStamp.csv"
                    
                    val csvContent = convertToCsv(result.value)
                    
                    val path = FilesUtilities.saveTextFileToDownloads(
                        context,
                        csvContent,
                        fileName,
                        "text/csv"
                    )
                    if (path != null) {
                        triggerEventSnackbar("File saved to Downloads: $fileName")
                    } else {
                        triggerEventSnackbar("Failed to save file")
                    }
                }
                is DomainResult.Failure -> {
                    triggerEventSnackbar(result.throwable?.message ?: "Failed to download data")
                }
            }
        }
    }

    private fun convertToCsv(students: List<StudentExportedRM>): String {
        val header = "First Name,Middle Name,Last Name,Email ID,Contact,Gender,WhatsApp Contact,Address,City,State,Country,Zipcode,Registration Date,Exam,Guardian Name,Relation,Education,Blood Group,Emergency Contact,Status,Photo Path,Signature Path,Govt ID Path"
        val rows = students.joinToString("\n") { s ->
            listOf(
                s.firstName,
                s.middleName ?: "",
                s.lastName ?: "",
                s.emailId ?: "",
                s.contact ?: "",
                s.gender ?: "",
                s.whatsAppContact ?: "",
                (s.address ?: "").replace(",", " "),
                s.city ?: "",
                s.state ?: "",
                s.country ?: "",
                s.zipcode ?: "",
                s.registrationDate ?: "",
                s.exam ?: "",
                s.guardianName ?: "",
                s.relation ?: "",
                s.educationalQualification ?: "",
                s.bloodGroup ?: "",
                s.guardianEmergencyContact ?: "",
                s.status,
                s.photoPath ?: "",
                s.signaturePath ?: "",
                s.govtIdPath ?: ""
            ).joinToString(",") { "\"$it\"" }
        }
        return "$header\n$rows"
    }


}