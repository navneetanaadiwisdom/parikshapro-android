package com.parikshapro.library.ui.owner.pages.dashboard.home

import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavBackStackEntry
import com.parikshapro.library.data.dummy.DummyDataOffice
import com.parikshapro.library.data.dummy.DummyDataShift
import com.parikshapro.library.types.dashboard.StudentPendingPaymentRM
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.ui.owner.pages.dashboard.args.DashboardArgsResultWatcher
import com.parikshapro.library.ui.owner.pages.dashboard.home.parts.SeatsOverviewWidgetWrapped
import com.parikshapro.library.ui.owner.pages.dashboard.home.parts.StudentJoiningOverviewWidgetWrapped
import com.parikshapro.library.ui.owner.pages.dashboard.home.parts.StudentsPendingPaymentsWidget
import com.parikshapro.library.ui.owner.pages.dashboard.home.parts.pending.OWPendingRequestsWidget
import com.parikshapro.library.ui.owner.pages.dashboard.home.parts.pending.StudentsLockerPendingPaymentsWidgetV2
import com.parikshapro.library.ui.owner.pages.dashboard.home.parts.pending.StudentsPendingPaymentsWidgetV2
import com.parikshapro.library.ui.owner.pages.dashboard.seats.parts.SeatShiftsFilter
import com.parikshapro.library.ui.owner.sections.office.selector.OfficeSelector
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.utilities.ShareUtilities
import com.parikshapro.library.ui.widgets.buttons.AddButtonWidget
import de.palm.composestateevents.EventEffect
import timber.log.Timber

/**
 * Created by Niraj on 7-01-2025.
 */
@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun DashboardHomePage(
    snackbarHostState: SnackbarHostState,

    entry: NavBackStackEntry,
    viewModel: DashboardHomeViewModel = hiltViewModel()

) {


    val context = LocalContext.current

//    val lazyListState = rememberLazyListState()
//    val snackbarHostState = remember { SnackbarHostState() }
//    LaunchedEffect(Unit) {
////        viewModel.isOnboarding(onboarding)
//        viewModel.loadStates()
//    }

    EventEffect(
        event = viewModel.uiState.eventSnackbar,
        onConsumed = viewModel::onConsumedEventSnackbar
    ) {
        snackbarHostState.showSnackbar(it)
    }


    DashboardArgsResultWatcher(entry) {
        Timber.d("#homeDashboard reload State")
        viewModel.loadStates()
    }



    Box() {

        DashboardHomeScreen(
            viewModel.uiState,
            onAddOffice = {
                viewModel.navigateToAddOffice()
            },
            onAddShift = {
                viewModel.navigateToAddShift()
            },
            onActiveShiftsChanged = {
                viewModel.onActiveShiftsChanged(it)
            },
            onClickPayment = {
                viewModel.navigateToPaymentEdit(it)
            },
            onClickLockerPayment = {
                viewModel.navigateToLockerPaymentEdit(it)
            },
            onClickStudentPendingPaymentAll = {
                viewModel.navigateToPendingPayment()
            },
            onClickLockerPendingPaymentAll = {
                viewModel.navigateToLockerPendingPayment()

            },
            onClickJoiningRequests = {
                viewModel.navigateToJoiningRequests()
            },
            onClickSeatRequests = {
                viewModel.navigateToSeatRequests()
            },
            onClickLockerRequests = {
                viewModel.navigateToLockerRequests()
            },
            onClickPaymentRequests = {
                viewModel.navigateToPaymentRequests()
            },
            onNavigateToOWSeatAllocationEdit = {
                viewModel.navigateToOWSeatAllocationEdit()
            },
            onNavigateToOWLockerAllocationEdit = {
                viewModel.navigateToOWLockerAllocationEdit()
            },
            onClickDetail = {
                viewModel.navigateToDetail(it)
            },
            onclickShare = { pendingPayment, student ->
                val message = viewModel.getShareableMessageForPending(pendingPayment, student)
                val phone =
                    student.whatsAppContact.takeIf { !it.isNullOrBlank() } ?: student.contact

                if (phone != null) {
                    ShareUtilities.shareMessageViaWhatsApp(
                        context, phoneNumber = phone, message ?: ""
                    )
                }
            },
        )

        if (viewModel.uiState.isInProgress) {
            Column(
                Modifier
                    .fillMaxSize()
                    .clickable { }
                    .background(color = Color.Black.copy(alpha = 0.5f)),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                CircularProgressIndicator(
                    modifier = Modifier.width(64.dp),
                )
            }
        }
    }
}

@Composable
fun DashboardHomeScreen(
    uiState: DashboardHomeUiState,
    paddingValues: PaddingValues = PaddingValues(
        0.dp
    ),
    onAddOffice: () -> Unit = {},
    onAddShift: () -> Unit = {},
    onActiveShiftsChanged: (List<ShiftRM>) -> Unit = { },
    onClickPayment: (Int) -> Unit = {},
    onClickLockerPayment: (Int) -> Unit = {},
    onClickStudentPendingPaymentAll: () -> Unit = {},
    onClickLockerPendingPaymentAll: () -> Unit = {},
    onClickJoiningRequests: () -> Unit = {},
    onClickSeatRequests: () -> Unit = {},
    onClickLockerRequests: () -> Unit = {},
    onClickPaymentRequests: () -> Unit = {},
    onNavigateToOWSeatAllocationEdit: () -> Unit = {},
    onNavigateToOWLockerAllocationEdit: () -> Unit = {},

    onClickDetail: (StudentRM) -> Unit = {},
    onclickShare: ((StudentPendingPaymentRM, StudentRM) -> Unit)? = null,
) {
    val scrollState = rememberSaveable(saver = ScrollState.Saver) {
        ScrollState(0)
    }
//    val scrollState = rememberScrollState()
    Column(
        modifier = Modifier
            .fillMaxSize()
            .consumeWindowInsets(paddingValues) // same as in LazyColumn
            .padding(paddingValues)             // replaces contentPadding
            .verticalScroll(scrollState)
        // .imePadding()                     // add if you need IME avoidance
        ,
        verticalArrangement = Arrangement.spacedBy(32.dp)
    ) {

        Spacer(modifier = Modifier.height(1.dp))
        OfficeSelector(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            onClickAdd = onAddOffice
        )

        if (uiState.hasPendingRequests) {
            OWPendingRequestsWidget(
                modifier = Modifier.padding(horizontal = 20.dp),
                joiningRequestsCount = uiState.joiningRequestsCount,
                joiningRequestAvatars = uiState.joiningRequestAvatars,
                onJoiningRequestsClick = onClickJoiningRequests,
                seatRequestsCount = uiState.seatRequestsCount,
                seatRequestAvatars = uiState.seatRequestAvatars,
                onSeatRequestsClick = onClickSeatRequests,
                lockerRequestsCount = uiState.lockerRequestsCount,
                lockerRequestAvatars = uiState.lockerRequestAvatars,
                onLockerRequestsClick = onClickLockerRequests,
                paymentRequestsCount = uiState.paymentRequestsCount,
                paymentRequestAvatars = uiState.paymentRequestAvatars,
                onPaymentRequestsClick = onClickPaymentRequests
            )
        }


        if (uiState.isMock) {
            AddButtonWidget(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                label = "OW Seat Allocation Edit (Mock)",
                onClick = onNavigateToOWSeatAllocationEdit
            )
            AddButtonWidget(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                label = "OW Locker Allocation Edit (Mock)",
                onClick = onNavigateToOWLockerAllocationEdit
            )
        }

        if (uiState.office != null && uiState.office.shifts.isNullOrEmpty()) {
            AddButtonWidget(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                label = "Add Shift",
                onClick = onAddShift
            )
        }

        if (!uiState.office?.shifts.isNullOrEmpty()) {
            SeatShiftsFilter(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                shifts = uiState.shifts,
                colorPrimary = MaterialTheme.colorScheme.primary,
                value = uiState.activeShifts,
                onValueChange = onActiveShiftsChanged,
            )
            SeatsOverviewWidgetWrapped(
                modifier = Modifier.padding(horizontal = 20.dp),
                activeShifts = uiState.activeShifts,
                office = uiState.office
            )
            StudentJoiningOverviewWidgetWrapped(
                modifier = Modifier.padding(horizontal = 20.dp),
                uiState.office
            )
        }


        if (uiState.pendingPaymentsLoaded) {
            StudentsPendingPaymentsWidgetV2(
                modifier = Modifier.padding(horizontal = 20.dp),
                onStudentPaymentClick = {
                    onClickPayment(it)
                },
                onClickStudentPendingPaymentAll = {
                    onClickStudentPendingPaymentAll()
                },
                onClickDetail = onClickDetail,
                onclickShare = onclickShare,
            )

            /*StudentsPendingPaymentsWidget(
                modifier = Modifier.padding(horizontal = 20.dp),
                entities = uiState.studentsPendingPayments,
                totalDue = uiState.totalMonthlyDue,
                onStudentPaymentClick = {
                    onClickPayment(it)
                },
                onClickStudentPendingPaymentAll = {
                    onClickStudentPendingPaymentAll()
                },
                onClickDetail = onClickDetail,
                onclickShare = onclickShare,
            )*/
        }

        if (uiState.pendingPaymentsLoaded) {
            StudentsLockerPendingPaymentsWidgetV2(
                modifier = Modifier.padding(horizontal = 20.dp),
                onStudentPaymentClick = {
                    onClickLockerPayment(it)
                },
                onClickStudentPendingPaymentAll = {
                    onClickLockerPendingPaymentAll()
                },
                onClickDetail = onClickDetail,
                onclickShare = onclickShare,
            )

            /*StudentsLockerPendingPaymentsWidget(
                modifier = Modifier.padding(horizontal = 20.dp),
                entities = uiState.lockerPendingPayments,
                totalDue = uiState.totalLockerDue,
                onStudentPaymentClick = {
                    onClickLockerPayment(it)
                },
                onClickStudentPendingPaymentAll = {
                    onClickLockerPendingPaymentAll()
                },
                onClickDetail = onClickDetail,
                onclickShare = onclickShare,
            )*/
        }
        Spacer(Modifier.height(0.dp))

    }


}


@Composable
fun DashboardHomeLazyScroll(
    uiState: DashboardHomeUiState,
    paddingValues: PaddingValues = PaddingValues(
        0.dp
    ),
    onAddOffice: () -> Unit = {},
    onAddShift: () -> Unit = {},
    onActiveShiftsChanged: (List<ShiftRM>) -> Unit = { },
    onClickPayment: (Int) -> Unit = {},
    onClickJoiningRequests: () -> Unit = {},
    onClickSeatRequests: () -> Unit = {},
    onClickLockerRequests: () -> Unit = {},
    onClickPaymentRequests: () -> Unit = {},
    onClickStudentPendingPaymentAll: () -> Unit = {},
    onNavigateToOWSeatAllocationEdit: () -> Unit = {},
    onNavigateToOWLockerAllocationEdit: () -> Unit = {}
) {

    val lazyListState = rememberLazyListState()
    LazyColumn(

        modifier = Modifier
//                .consumeWindowInsets(it)
            .fillMaxSize()

//                .padding(it) // Use padding() instead of contentPadding
            .consumeWindowInsets(paddingValues)
//                .imePadding()
        ,
        verticalArrangement = Arrangement.spacedBy(32.dp),
        contentPadding = paddingValues,
        state = lazyListState
    ) {
        item {
            Spacer(modifier = Modifier.height(1.dp))
        }

        item {
            OfficeSelector(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                onClickAdd = onAddOffice
            )
        }

        if (uiState.hasPendingRequests) {
            item {
                OWPendingRequestsWidget(
                    modifier = Modifier.padding(horizontal = 20.dp),
                    joiningRequestsCount = uiState.joiningRequestsCount,
                    joiningRequestAvatars = uiState.joiningRequestAvatars,
                    onJoiningRequestsClick = onClickJoiningRequests,
                    seatRequestsCount = uiState.seatRequestsCount,
                    seatRequestAvatars = uiState.seatRequestAvatars,
                    onSeatRequestsClick = onClickSeatRequests,
                    lockerRequestsCount = uiState.lockerRequestsCount,
                    lockerRequestAvatars = uiState.lockerRequestAvatars,
                    onLockerRequestsClick = onClickLockerRequests,
                    paymentRequestsCount = uiState.paymentRequestsCount,
                    paymentRequestAvatars = uiState.paymentRequestAvatars,
                    onPaymentRequestsClick = onClickPaymentRequests
                )
            }
        }

        if (uiState.isMock) {
            item {
                AddButtonWidget(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    label = "OW Seat Allocation Edit (Mock)",
                    onClick = onNavigateToOWSeatAllocationEdit
                )
            }
            item {
                AddButtonWidget(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    label = "OW Locker Allocation Edit (Mock)",
                    onClick = onNavigateToOWLockerAllocationEdit
                )
            }
        }

        /*if (selectedOffice != null && selectedOffice?.shifts.isNullOrEmpty()) {
            item {
                AddButtonWidget(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    label = "Add Office",
                    onClick = onAddShift
                )
            }
        }*/

        if (uiState.office?.shifts != null && uiState.office.shifts.isNotEmpty()) {

            item {
                SeatShiftsFilter(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    shifts = uiState.shifts,
                    colorPrimary = MaterialTheme.colorScheme.primary,
                    value = uiState.activeShifts,
                    onValueChange = onActiveShiftsChanged,
                )
            }

            item {
                SeatsOverviewWidgetWrapped(
                    modifier = Modifier.padding(horizontal = 20.dp),
                    activeShifts = uiState.activeShifts
                )
            }

            item {
                StudentJoiningOverviewWidgetWrapped(
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
            }
        }


        if (uiState.studentsPendingPayments.isNotEmpty()) {
            item {
                StudentsPendingPaymentsWidget(
                    modifier = Modifier.padding(horizontal = 20.dp),
                    entities = uiState.studentsPendingPayments,
                    onStudentPaymentClick = {
                        onClickPayment(it)
                    },
                    onClickStudentPendingPaymentAll = {
                        onClickStudentPendingPaymentAll()
                    }
                )
            }
        }

        item {
            Spacer(Modifier.height(0.dp))
        }

    }
}

@Preview(
    heightDp = 1200
)
@Composable
fun DashboardHomePreview() {
//    var profileEditFormState = remember {
//        mutableStateOf(ProfileEditFormState())
//    }
    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true, dynamicColor = false) {
        DashboardHomeScreen(
            uiState = DashboardHomeUiState(
                shifts = DummyDataShift.SHIFTS,
                office = DummyDataOffice.OFFICE,
                pendingPaymentsLoaded = true,
            ),
        )
    }
}