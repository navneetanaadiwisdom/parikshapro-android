package com.parikshapro.library.ui.labs.root

import androidx.activity.compose.LocalActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Observer
import androidx.navigation.NavBackStackEntry
import com.parikshapro.library.providers.google.GoogleCredentialSignInResult
import com.parikshapro.library.ui.labs.NavDirectionsLabs
import com.parikshapro.library.ui.nav.LocalNavigationState
import com.parikshapro.library.ui.nav.app.NavDirectionsApp
import com.parikshapro.library.ui.owner.nav.NavDirectionsOwnerAuth
import com.parikshapro.library.ui.owner.nav.NavDirectionsOwnerDashboard
import com.parikshapro.library.ui.owner.nav.NavDirectionsOwnerApp
import com.parikshapro.library.ui.pages.offices.edit.OfficeEditResultArg
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.sections.office.selector.OfficeSelectorModal
import com.parikshapro.library.ui.sections.students.filters.StudentFiltersModal
import com.parikshapro.library.ui.sections.students.selector.StudentSelectorModal
import com.parikshapro.library.ui.student.nav.NavDirectionsStudentApp
import com.parikshapro.library.ui.student.nav.NavDirectionsStudentDashboard
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.utilities.BrowserUtilities
import com.parikshapro.library.ui.widgets.buttons.FilterIconBadgeWidget
import kotlinx.coroutines.launch
import timber.log.Timber

/**
 * Created by Niraj on 3-01-2025.
 */

@Composable
fun LabsPage(viewModel: LabsViewModel = hiltViewModel(), entry: NavBackStackEntry) {

    val configuration = LocalConfiguration.current
//    val composeContext = LocalContext.current

    val activity = LocalActivity.current
//    val activity = remember(composeContext) { composeContext as? Activity }
    val scope = rememberCoroutineScope()
    val result =
        entry.savedStateHandle.getLiveData<OfficeEditResultArg>(OfficeEditResultArg.RESULT_KEY)
//    LaunchedEffect(Unit) {
//        Timber.d("LabsPage rememberNavigationResult 1: ")
//        result.observeForever { office ->
//            if (office != null) {
//                Timber.d("Received Office: $office")
//                entry.savedStateHandle.remove<OfficeEditResultArg>(OfficeEditResultArg.RESULT_KEY)
//                // Do something with it
////                viewModel.savedStateHandle.remove<OfficeRM>(RESULT_KEY)
//            }
//        }
//    }

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        val data = result.data

        scope.launch {
            viewModel.handleSignInResult(data)
        }
    }


    DisposableEffect(result) { // <- Tied to LiveData itself
        Timber.d("LabsPage rememberNavigationResult 1: ")
        val observer = Observer<OfficeEditResultArg?> { office ->
            if (office != null) {
                Timber.d("Received Office: $office")
                entry.savedStateHandle.remove<OfficeEditResultArg>(OfficeEditResultArg.RESULT_KEY)
            }
        }
        result.observeForever(observer)
        onDispose {

            Timber.d("LabsPage rememberNavigationResult 2: dispose")
            result.removeObserver(observer)
        }
    }

//    rememberNavigationResult<OfficeEditResultArg>(
//        entry,
//        OfficeEditResultArg.RESULT_KEY
//    ) {
//        Timber.d("Got result: $it")
////        viewModel.onOfficeResult(it)
//    }
    /*  ****************************************
     *                                              Ui
     */
    LabsScreen(
        uiState = viewModel.uiState,
        onLogout = {
            viewModel.logout()
        },
        onClickGoogleLogin = {
            scope.launch {
                try {
                    // call the viewModel suspend function with the Activity context

                    if(activity!=null){
                        var done =viewModel.launchCredentialManager(activity)

                        if(done is GoogleCredentialSignInResult.Error){
                            launcher.launch(viewModel.getGoogleSignInIntent())
                        }
                    }


//                    activity?.let { viewModel.onClickGoogleLogin(it) }
                } catch (e: Exception) {
                    // handle exceptions (show UI feedback if needed)
                    Timber.e(e, "Error launching credential manager")
                }
            }
        },
        navigateToOffice = {
            viewModel.navigateToOfficeEdit()
        },
        navigateToShiftEdit = {
            viewModel.navigateToShiftEdit()
        },
        navigateToStudentDetails = {
            viewModel.navigateToStudentDetails()

        },
        navigateToStudentEdit = {
            viewModel.navigateToStudentEdit()
        },
        navigateToSeatAllocationEdit = {
            viewModel.navigateToSeatAllocationEdit()
        },
        navigateToLockerAllocationEdit = {
            viewModel.navigateToLockerAllocationEdit()
        },
        navigateToPaymentEdit = {
            viewModel.navigateToPaymentEdit()
        },
        toggleMockMode = {
            viewModel.toggleMockMode()
        },
        printPreference = {
            viewModel.printPref()
        }


    )

}

@Composable
fun LabsScreen(

    modifier: Modifier = Modifier,
    uiState: LabsUiState,
    onClickGoogleLogin:() -> Unit = {},
    onLogout: () -> Unit = {},
    navigateToOffice: () -> Unit = {},
    navigateToShiftEdit: () -> Unit = {},
    navigateToStudentDetails: () -> Unit = {},
    navigateToStudentEdit: () -> Unit = {},
    navigateToSeatAllocationEdit: () -> Unit = {},
    navigateToLockerAllocationEdit: () -> Unit = {},
    navigateToPaymentEdit: () -> Unit = {},
    toggleMockMode: () -> Unit = {},
    printPreference: () -> Unit = {}
//    imagePainter: Painter,
//    scaleAnimation: Animatable<Float, AnimationVector1D>
) {

    val context = LocalContext.current
    var showOfficeSelectorModal by remember { mutableStateOf(false) }
    var showStudentSelectorModal by remember { mutableStateOf(false) }


    var showStudentFilterModal by remember { mutableStateOf(false) }

    if (showOfficeSelectorModal) {
        OfficeSelectorModal(
            dismissTouchOutside = {
                Timber.d("Dismiss called")
                showOfficeSelectorModal = false
//                    showSearchFriendsDialog =false
            },

            onDone = {

                showOfficeSelectorModal = false
            }
        )
    }

    if (showStudentSelectorModal) {
        StudentSelectorModal(
            dismissTouchOutside = {
                Timber.d("Dismiss called")
                showStudentSelectorModal = false
//                    showSearchFriendsDialog =false
            },

            onDone = {

                showStudentSelectorModal = false
            }
        )
    }

    if (showStudentFilterModal) {
        StudentFiltersModal(
            dismissTouchOutside = {
                Timber.d("Dismiss called")
                showStudentFilterModal = false
//                    showSearchFriendsDialog =false
            },

            onApply = {

                showStudentFilterModal = false
            }
        )
    }

    Surface {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
        ) {

//            Spacer(modifier = Modifier.height(30.dp))
            Spacer(modifier = Modifier.height(20.dp))

            /* Column(
                 modifier = Modifier.padding(horizontal = 12.dp).
                 fillMaxWidth() .background(
                     TdResDrawable.primaryRadialGradient,
                     shape = RoundedCornerShape(2.dp)
                 ).padding(12.dp)
             ) {

                 CustomTabOld(Modifier.height(56.dp), items = listOf("AM", "PM"),
                     topCornerRadius = 28.dp,
                     bottomCornerRadius = 12.dp,
                     pSelectedItemIndex = uiState.selectedOldTab - 1,

                     onClick = {
                         onTabSelect(it + 1, true)


                     })
                 Spacer(modifier = Modifier.height(20.dp))
                 CustomTab(Modifier.height(56.dp), items = listOf("AM", "PM", "GM"),
                     topCornerRadius = 28.dp,
                     bottomCornerRadius = 12.dp,
                     pSelectedItemIndex = uiState.selectedTab - 1,

                     onClick = {
                         onTabSelect(it + 1, false)
                     })
             }*/


            Spacer(modifier = Modifier.height(20.dp))
            HorizontalDivider(color = Color.White, thickness = TdResDimens.dp1)
            // "Main"

            Text(
                text = "Main", modifier = Modifier
                    .align(alignment = Alignment.CenterHorizontally)
                    .padding(0.dp),
                fontSize = 16.sp
            )
            HorizontalDivider(color = Color.White, thickness = TdResDimens.dp1)

            Spacer(modifier = Modifier.height(TdResDimens.dp16))
            Button(
                onClick = {
                    toggleMockMode()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = TdResDimens.dp16, end = TdResDimens.dp16)
            ) {
                Text(text = "Toggle Mock Mode: ${if (uiState.isMockMode) "ON" else "OFF"}")
            }

            Spacer(modifier = Modifier.height(TdResDimens.dp16))
            Button(
                onClick = {
                    LocalNavigationState.rootNavigation.getNavController.navigate(
                        NavDirectionsApp.SplashV2.route
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = TdResDimens.dp16, end = TdResDimens.dp16)
            ) {
                Text(text = "Splash v2")
            }
            /*Spacer(modifier = Modifier.height(TdResDimens.dp16))
            Button(

                onClick = {
                    LocalNavigationState.rootNavigation.getNavController.navigate(
                        NavDirectionsOwnerApp.Splash.route
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()

                    .padding(start = TdResDimens.dp16, end = TdResDimens.dp16)
            ) {
                Text(text = "Owner Launcher")
            }
            Spacer(modifier = Modifier.height(TdResDimens.dp16))
            Button(
                onClick = {
                    LocalNavigationState.rootNavigation.getNavController.navigate(
                        NavDirectionsOwnerApp.Splash.route
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = TdResDimens.dp16, end = TdResDimens.dp16)
            ) {
                Text(text = "Library")
            }

            Spacer(modifier = Modifier.height(TdResDimens.dp16))
            Button(
                onClick = {
                    LocalNavigationState.ownerDashboardNavigation.setStartDestination(
                        NavDirectionsOwnerDashboard.Home.route
                    )
                    LocalNavigationState.rootNavigation.getNavController.navigate(NavDirectionsOwnerApp.Dashboard.route)
//                    LocalNavigationState.dashboardNavigation.setStartDestination(
//                        NavDirectionsDashboard.Root.route
//                    )
//                    navController.navigate(NavDirectionsApp.Dashboard.route )

                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = TdResDimens.dp16, end = TdResDimens.dp16)
            ) {
                Text(text = "App")
            }

            Spacer(modifier = Modifier.height(TdResDimens.dp16))
            Button(
                onClick = {
                    LocalNavigationState.studentDashboardNavigation.setStartDestination(
                        NavDirectionsStudentDashboard.Home.route
                    )
                    LocalNavigationState.rootNavigation.getNavController.navigate(
                        NavDirectionsStudentApp.Dashboard.route)
//                    LocalNavigationState.dashboardNavigation.setStartDestination(
//                        NavDirectionsDashboard.Root.route
//                    )
//                    navController.navigate(NavDirectionsApp.Dashboard.route )

                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = TdResDimens.dp16, end = TdResDimens.dp16)
            ) {
                Text(text = "Student App")
            }

            Spacer(modifier = Modifier.height(TdResDimens.dp16))
            Button(
                onClick = {
                    LocalNavigationState.rootNavigation.getNavController.navigate(NavDirectionsLabs.Ui.route)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = TdResDimens.dp16, end = TdResDimens.dp16)
            ) {
                Text(text = "Ui Elements")
            }
            Spacer(modifier = Modifier.height(TdResDimens.dp16))
            Button(
                onClick = {
                    LocalNavigationState.rootNavigation.getNavController.navigate(
                        NavDirectionsOwnerApp.Helpbook.route
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = TdResDimens.dp16, end = TdResDimens.dp16)
            ) {
                Text(text = "Helpbook")
            }*/

            /*
                   Spacer(modifier = Modifier.height(TdResDimens.dp16))
                   Button(
                       onClick = { navController.navigate(NavDirectionsApp.HomePage.route) },
                       modifier = Modifier
                           .fillMaxWidth()
                           .padding(start = TdResDimens.dp16, end = TdResDimens.dp16)
                   ) {
                       Text(text = "App")
                   }

                  Spacer(modifier = Modifier.height(TdResDimens.dp16))



                   Button(
                       onClick = { navController.navigate("${NavDirectionsApp.SensorDetailPage.route}/${Sensor.TYPE_GRAVITY}") },

                       modifier = Modifier
                           .fillMaxWidth()
                           .padding(start = TdResDimens.dp16, end = TdResDimens.dp16)
                   ) {
                       Text(text = "Sensor Detail")
                   }*/







            Spacer(modifier = Modifier.height(TdResDimens.dp20))
            HorizontalDivider(color = Color.White, thickness = TdResDimens.dp1)
            Text(
                text = "Section", modifier = Modifier
                    .align(alignment = Alignment.CenterHorizontally)
                    .padding(0.dp),
                fontSize = 16.sp
            )
            HorizontalDivider(color = Color.White, thickness = TdResDimens.dp1)

            /*Spacer(modifier = Modifier.height(TdResDimens.dp16))
            Button(
                onClick = {
                    navController.navigate(NavDirectionsLabs.ViewPager.route)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = TdResDimens.dp16, end = TdResDimens.dp16)
            ) {
                Text(text = "View Pager")
            }*/
            Spacer(modifier = Modifier.height(TdResDimens.dp16))

            Button(
                onClick = {
                    /* LocalNavigationState.rootNavigation.getNavController.navigate(
                         NavDirectionsApp.Terms.route
                     )*/
                    printPreference()


                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = TdResDimens.dp16, end = TdResDimens.dp16)
            ) {
                Text(text = "Preference")
            }
            Spacer(modifier = Modifier.height(TdResDimens.dp16))

            FilterIconBadgeWidget(
                modifier = Modifier.align(Alignment.CenterHorizontally), 8
            )

            Spacer(modifier = Modifier.height(TdResDimens.dp16))
            Button(
                onClick = {
                   /* LocalNavigationState.rootNavigation.getNavController.navigate(
                        NavDirectionsApp.Terms.route
                    )*/
                    BrowserUtilities.openTermsWithCustomTab(
                        context,
                        "https://parikshapro.com/refund"
                    )

                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = TdResDimens.dp16, end = TdResDimens.dp16)
            ) {
                Text(text = "Refund")
            }

            Spacer(modifier = Modifier.height(TdResDimens.dp16))
            Button(
                onClick = {

                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = TdResDimens.dp16, end = TdResDimens.dp16)
            ) {
                Text(text = "Reset Pref")
            }
            Spacer(modifier = Modifier.height(TdResDimens.dp16))
            Button(
                onClick = {
                    LocalNavigationState.rootNavigation.getNavController.navigate(
                        NavDirectionsOwnerAuth.Tenant.route
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = TdResDimens.dp16, end = TdResDimens.dp16)
            ) {
                Text(text = "Tenant")
            }

            Spacer(modifier = Modifier.height(TdResDimens.dp16))
            Button(
                onClick = {
                    LocalNavigationState.rootNavigation.getNavController.navigate(
                        NavDirectionsOwnerAuth.Login.route
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = TdResDimens.dp16, end = TdResDimens.dp16)
            ) {
                Text(text = "Login")
            }
            Spacer(modifier = Modifier.height(TdResDimens.dp16))
            Button(
                onClick = {
                    onClickGoogleLogin()

                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = TdResDimens.dp16, end = TdResDimens.dp16)
            ) {
                Text(text = "Google Login")
            }
            Spacer(modifier = Modifier.height(TdResDimens.dp16))
            Button(
                onClick = {
                    //
                    onLogout()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = TdResDimens.dp16, end = TdResDimens.dp16)
            ) {
                Text(text = "Logout")
            }

            Spacer(modifier = Modifier.height(TdResDimens.dp16))
            Button(
                onClick = {
                    showStudentFilterModal = true
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = TdResDimens.dp16, end = TdResDimens.dp16)
            ) {
                Text(text = "Student Filter")
            }

            Spacer(modifier = Modifier.height(TdResDimens.dp16))
            Button(
                onClick = {
                    showOfficeSelectorModal = true
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = TdResDimens.dp16, end = TdResDimens.dp16)
            ) {
                Text(text = "Office Select")
            }

            Spacer(modifier = Modifier.height(TdResDimens.dp16))
            Button(
                onClick = {
                    showStudentSelectorModal = true
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = TdResDimens.dp16, end = TdResDimens.dp16)
            ) {
                Text(text = "Student Select")
            }

            Spacer(modifier = Modifier.height(TdResDimens.dp16))
            Button(
                onClick = {
                    LocalNavigationState.rootNavigation.getNavController.navigate(
                        NavDirectionsOwnerApp.Students.route
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = TdResDimens.dp16, end = TdResDimens.dp16)
            ) {
                Text(text = "Students")
            }

            Spacer(modifier = Modifier.height(TdResDimens.dp16))
            Button(
                onClick = {


                    /*LocalNavigationState.rootNavigation.getNavController.navigate(
                        "${NavDirectionsApp.OfficeEdit.route}92"
                    )*/
                    navigateToStudentDetails()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = TdResDimens.dp16, end = TdResDimens.dp16)
            ) {
                Text(text = "Student Detail 962")
            }

            Spacer(modifier = Modifier.height(TdResDimens.dp16))
            Button(
                onClick = {
                    navigateToStudentEdit()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = TdResDimens.dp16, end = TdResDimens.dp16)
            ) {
                Text(text = "Student Edit 962")
            }

            Spacer(modifier = Modifier.height(TdResDimens.dp16))
            Button(
                onClick = {
                    LocalNavigationState.rootNavigation.getNavController.navigate(
                        NavDirectionsOwnerApp.Shifts.route
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = TdResDimens.dp16, end = TdResDimens.dp16)
            ) {
                Text(text = "Shifts")
            }

            Spacer(modifier = Modifier.height(TdResDimens.dp16))
            Button(
                onClick = {
                    LocalNavigationState.rootNavigation.getNavController.navigate(
                        NavDirectionsOwnerApp.Offices.route
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = TdResDimens.dp16, end = TdResDimens.dp16)
            ) {
                Text(text = "Offices")
            }
            Spacer(modifier = Modifier.height(TdResDimens.dp16))

            Button(
                onClick = {
                    LocalNavigationState.rootNavigation.getNavController.navigate(
                        NavDirectionsOwnerApp.OfficeEdit.route
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = TdResDimens.dp16, end = TdResDimens.dp16)
            ) {
                Text(text = "Office Edit")
            }
            Spacer(modifier = Modifier.height(TdResDimens.dp16))

            Button(
                onClick = {


                    /*LocalNavigationState.rootNavigation.getNavController.navigate(
                        "${NavDirectionsApp.OfficeEdit.route}92"
                    )*/
                    navigateToOffice()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = TdResDimens.dp16, end = TdResDimens.dp16)
            ) {
                Text(text = "Office Edit 92")
            }

            Spacer(modifier = Modifier.height(TdResDimens.dp16))

            Button(
                onClick = {


                    /*LocalNavigationState.rootNavigation.getNavController.navigate(
                        "${NavDirectionsApp.OfficeEdit.route}92"
                    )*/
                    navigateToShiftEdit()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = TdResDimens.dp16, end = TdResDimens.dp16)
            ) {
                Text(text = "Shift Edit 204")
            }

            Spacer(modifier = Modifier.height(TdResDimens.dp16))

            Button(
                onClick = {


                    /*LocalNavigationState.rootNavigation.getNavController.navigate(
                        "${NavDirectionsApp.OfficeEdit.route}92"
                    )*/
                    navigateToSeatAllocationEdit()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = TdResDimens.dp16, end = TdResDimens.dp16)
            ) {
                Text(text = "Seat Allocation 753")
            }

            Spacer(modifier = Modifier.height(TdResDimens.dp16))


            Button(
                onClick = {


                    /*LocalNavigationState.rootNavigation.getNavController.navigate(
                        "${NavDirectionsApp.OfficeEdit.route}92"
                    )*/
                    navigateToLockerAllocationEdit()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = TdResDimens.dp16, end = TdResDimens.dp16)
            ) {
                Text(text = "Locker Allocation 90")
            }

            Spacer(modifier = Modifier.height(TdResDimens.dp16))


            Button(
                onClick = {
                    LocalNavigationState.rootNavigation.getNavController.navigate(
                        NavDirectionsOwnerApp.Payments.route
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = TdResDimens.dp16, end = TdResDimens.dp16)
            ) {
                Text(text = "Payments")
            }

            Spacer(modifier = Modifier.height(TdResDimens.dp16))


            Button(
                onClick = {
                    navigateToPaymentEdit()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = TdResDimens.dp16, end = TdResDimens.dp16)
            ) {
                Text(text = "Payment Edit 962")
            }

            Spacer(modifier = Modifier.height(TdResDimens.dp16))
            //
            //
            Spacer(modifier = Modifier.height(TdResDimens.dp20))
            HorizontalDivider(color = Color.White, thickness = TdResDimens.dp1)
            Text(
                text = "Others", modifier = Modifier
                    .align(alignment = Alignment.CenterHorizontally)
                    .padding(0.dp),
                fontSize = 16.sp
            )
            HorizontalDivider(color = Color.White, thickness = TdResDimens.dp1)


            Spacer(modifier = Modifier.height(TdResDimens.dp16))
            Button(
                onClick = {
//                    getAccessToken()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = TdResDimens.dp16, end = TdResDimens.dp16)
            ) {
                Text(text = "Access Token")
            }
            Spacer(modifier = Modifier.height(TdResDimens.dp16))

            Spacer(modifier = Modifier.height(TdResDimens.dp16))
            Button(
                onClick = {
//                    syncContact()
//                    pickImage = true
//                    LocalNavigationState.rootNavigation.getNavController.navigate(NavDirectionsApp.SyncContact.route)

                },

                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = TdResDimens.dp16, end = TdResDimens.dp16)
            ) {
                Text(text = "Image Pick ")
            }






            Spacer(modifier = Modifier.height(TdResDimens.dp16))
            Button(
                onClick = {
                    LocalNavigationState.rootNavigation.getNavController.navigate(
                        NavDirectionsLabs.Widgets.route
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = TdResDimens.dp16, end = TdResDimens.dp16)
            ) {
                Text(text = "WidgetsTest")
            }





            Spacer(modifier = Modifier.height(TdResDimens.dp16))
            HorizontalDivider(color = Color.White, thickness = TdResDimens.dp1)


            Spacer(modifier = Modifier.height(TdResDimens.dp36))
            Spacer(modifier = Modifier.height(TdResDimens.dp16))

        }
    }
}

@Preview(
    showBackground = true,
    heightDp = 2000
)
@Composable
fun LabsPreview() {
    ParikshaProLibraryTheme(darkTheme = true) {
        LabsScreen(uiState = LabsUiState())
    }
}