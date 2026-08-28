package com.parikshapro.library.ui.pages.lockers

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.CardColors
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Observer
import androidx.navigation.NavBackStackEntry
import com.parikshapro.library.data.dummy.DummyDataOffice
import com.parikshapro.library.data.dummy.DummyDataLockerAllocation
import com.parikshapro.library.domain.owner.shared.states.rememberActiveOffice
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.pages.allocations.locker.edit.LockerAllocationEditResultArg
import com.parikshapro.library.ui.owner.pages.dashboard.args.DashboardArgsResultWatcher
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.sections.lockers.selector.LockersSelectorWidget
import com.parikshapro.library.ui.owner.sections.office.selector.OfficeSelector
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import de.palm.composestateevents.EventEffect
import timber.log.Timber


/**
 * Created by Niraj on 28-08-2025
 */
@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun LockersPage(
    entry: NavBackStackEntry,
//    snackbarHostState: SnackbarHostState,

    viewModel: LockersViewModel = hiltViewModel()

) {


    val context = LocalContext.current

//    val lazyListState = rememberLazyListState()
    val snackbarHostState = remember { SnackbarHostState() }


    EventEffect(
        event = viewModel.uiState.eventSnackbar,
        onConsumed = viewModel::onConsumedEventSnackbar
    ) {
        snackbarHostState.showSnackbar(it)
    }


    val result =
        entry.savedStateHandle.getLiveData<LockerAllocationEditResultArg>(
            LockerAllocationEditResultArg.RESULT_KEY
        )
    DisposableEffect(result) { // <- Tied to LiveData itself
        Timber.d("LockersPage rememberNavigationResult 1: ")
        val observer = Observer<LockerAllocationEditResultArg?> { resultArgs ->
            if (resultArgs != null) {
                Timber.d("Received Student: ${resultArgs.resultArg}")
                Timber.d("Received Student: $resultArgs")
                entry.savedStateHandle.remove<LockerAllocationEditResultArg>(
                    LockerAllocationEditResultArg.RESULT_KEY
                )

                if (resultArgs.resultArg == UiConstants.NavigationResultArgs.resultSuccess) {
                    viewModel.loadStates(isUpdated = true)
                }

            }
        }
        result.observeForever(observer)
        onDispose {

            Timber.d("OfficesPage rememberNavigationResult 2: dispose")
            result.removeObserver(observer)
        }
    }


    /*val resultShift =
        entry.savedStateHandle.getLiveData<ShiftEditResultArg>(ShiftEditResultArg.RESULT_KEY)
    DisposableEffect(resultShift) { // <- Tied to LiveData itself
        val observer = Observer<ShiftEditResultArg?> { resultArgs ->
            if (resultArgs != null) {
                entry.savedStateHandle.remove<ShiftEditResultArg>(
                    ShiftEditResultArg.RESULT_KEY
                )

                if (resultArgs.resultArg == UiConstants.NavigationResultArgs.resultSuccess) {
                    viewModel.loadStates()
                }
            }
        }
        resultShift.observeForever(observer)
        onDispose {
            resultShift.removeObserver(observer)
        }
    }
*/

    DashboardArgsResultWatcher(entry) {
        viewModel.loadStates()
    }

    Box() {

        LockersScreen(
            viewModel.uiState,
            snackbarHostState = snackbarHostState,
            navigateBack = {
                viewModel.navigateBack()
            },
            onSelectedLocker = {
                viewModel.onSelectedLocker(it)

            },
            onAddOffice = {
                viewModel.navigateToAddOffice()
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LockersScreen(

    uiState: LockersUiState,
    snackbarHostState: SnackbarHostState,

    navigateBack: () -> Unit = {},
    paddingValues: PaddingValues = PaddingValues(
        0.dp
    ),

    onSelectedLocker: (Int?) -> Unit = { },

    onAddOffice: () -> Unit = {}

) {

    val lazyListState = rememberLazyListState()
    val selectedOffice by rememberActiveOffice()
    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },

        topBar = {
            TopAppBar(
                title = { Text("Lockers") },
                navigationIcon = {
                    IconButton(onClick = navigateBack) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null)
                    }
                }
            )
        },
//        floatingActionButton = {
//            FloatingActionButton(onClick = onAdd) {
//                Icon(Icons.Default.Add, contentDescription = null)
//            }
//        }
    ) {
        LazyColumn(

            modifier = Modifier
//                .consumeWindowInsets(it)
                .fillMaxSize()
                .consumeWindowInsets(it),
            verticalArrangement = Arrangement.spacedBy(32.dp),
            contentPadding = it,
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
                    onClickAdd = onAddOffice,
                    colorPrimary = MaterialTheme.colorScheme.secondary
                )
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

            if (selectedOffice != null && selectedOffice!!.totalLocker != null) {


                item {
                    OutlinedCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp),
                        RoundedCornerShape(24.dp),
                        border = BorderStroke(1.dp, color = MaterialTheme.colorScheme.surface),
                        colors = CardColors(
                            containerColor = MaterialTheme.colorScheme.surface,
                            contentColor = MaterialTheme.colorScheme.onSurface,
                            disabledContainerColor = MaterialTheme.colorScheme.surface,
                            disabledContentColor = MaterialTheme.colorScheme.onSurface
                        )
                    ) {
                        LockersSelectorWidget(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 8.dp, vertical = 12.dp),
                            totalLockersCount = uiState.office?.totalLocker ?: 0,
//                    selectedShiftWithLockers = value,
//                    onSelectedShiftWithLocker = onValueChange,
                            allocations = uiState.allocations,
                            showFilter = true,
                            onlyClick = true,
                            onSelectedLocker = onSelectedLocker


                        )
                    }
                }
            } else {

                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp)
                            .background(
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.02f),
                                shape = RoundedCornerShape(TdResDimens.dp20)
                            )
                            .padding(20.dp)
                    ) {
                        Text(
                            "No Locker facility Available",
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f)
                        )
                    }
                }
            }

        }
    }
}

@Preview(
//    widthDp = 1000
)
@Composable
fun LockersPreview() {
//    var profileEditFormState = remember {
//        mutableStateOf(ProfileEditFormState())
//    }
    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        LockersScreen(
            snackbarHostState = snackbarHostState,
            uiState = LockersUiState(
                office = DummyDataOffice.OFFICE,
                allocations = listOf(DummyDataLockerAllocation.ALLOCATION),

                )
        )
        /*Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {

            Box(Modifier.weight(1f)) {


                LockersScreen(
                    uiState = LockersUiState(
                        office = DummyDataOffice.OFFICE,
                        allocations = listOf(DummyDataAllocation.ALLOCATION),
                        shifts = DummyDataShift.SHIFTS
                    )
                )
            }
            Box(Modifier.weight(1f)) {
                LockersScreen(
                    uiState = LockersUiState(
                        office = DummyDataOffice.OFFICE,
                        allocations = listOf(DummyDataAllocation.ALLOCATION),
                        shifts = DummyDataShift.SHIFTS.filter { it.id == 205 }
                    ))
            }
        }*/

    }
}