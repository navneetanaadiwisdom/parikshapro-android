package com.parikshapro.library.ui.owner.pages.dashboard.seats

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
import androidx.compose.material3.CardColors
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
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
import com.parikshapro.library.data.dummy.DummyDataSeatAllocation
import com.parikshapro.library.data.dummy.DummyDataOffice
import com.parikshapro.library.data.dummy.DummyDataShift
import com.parikshapro.library.domain.parts.shared.states.rememberActiveOffice
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.pages.allocations.seats.edit.SeatAllocationEditResultArg
import com.parikshapro.library.ui.owner.pages.dashboard.args.DashboardArgsResultWatcher
import com.parikshapro.library.ui.owner.pages.dashboard.seats.parts.SeatShiftsFilter
import com.parikshapro.library.ui.pages.shifts.edit.ShiftEditResultArg
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.sections.seats.SeatsSelectorWidget
import com.parikshapro.library.ui.shared.office.OfficeSelector
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.AddButtonWidget
import de.palm.composestateevents.EventEffect
import timber.log.Timber

/**
 * Created by Niraj on 8-01-2025.
 */
@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun SeatsPage(
    snackbarHostState: SnackbarHostState,

    entry: NavBackStackEntry,
    viewModel: SeatsViewModel = hiltViewModel()

) {


    val context = LocalContext.current

//    val lazyListState = rememberLazyListState()
//    val snackbarHostState = remember { SnackbarHostState() }


    EventEffect(
        event = viewModel.uiState.eventSnackbar,
        onConsumed = viewModel::onConsumedEventSnackbar
    ) {
        snackbarHostState.showSnackbar(it)
    }


   /* val result =
        entry.savedStateHandle.getLiveData<SeatAllocationEditResultArg>(SeatAllocationEditResultArg.RESULT_KEY)
    DisposableEffect(result) { // <- Tied to LiveData itself
        Timber.d("SeatsPage rememberNavigationResult 1: ")
        val observer = Observer<SeatAllocationEditResultArg?> { resultArgs ->
            if (resultArgs != null) {
                Timber.d("Received Student: ${resultArgs.resultArg}")
                Timber.d("Received Student: $resultArgs")
                entry.savedStateHandle.remove<SeatAllocationEditResultArg>(
                    SeatAllocationEditResultArg.RESULT_KEY
                )

                if (resultArgs.resultArg == UiConstants.NavigationResultArgs.resultSuccess) {
                    viewModel.loadStates()
                }

            }
        }
        result.observeForever(observer)
        onDispose {

            Timber.d("OfficesPage rememberNavigationResult 2: dispose")
            result.removeObserver(observer)
        }
    }*/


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

        Timber.d("#officeschanges Seats Page: ")
        viewModel.loadStates()
    }

    Box() {

        SeatsScreen(
            viewModel.uiState,
            onActiveShiftsChanged = {
                viewModel.onActiveShiftsChanged(it)
            },
            onSelectedShiftWithSeat = {
                viewModel.onSelectedShiftWithSeat(it)

            },
            onAddOffice = {
                viewModel.navigateToAddOffice()
            },
            onAddShift = {
                viewModel.navigateToAddShift()
            }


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
fun SeatsScreen(


    uiState: SeatsUiState,
    paddingValues: PaddingValues = PaddingValues(

        0.dp
    ),

    onActiveShiftsChanged: (List<ShiftRM>) -> Unit = { },

    onSelectedShiftWithSeat: (List<Pair<Int, Int>>) -> Unit = { },

    onAddOffice: () -> Unit = {},
    onAddShift: () -> Unit = {}

) {

    val lazyListState = rememberLazyListState()
//    val selectedOffice by rememberActiveOffice()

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

//        if (selectedOffice?.shifts != null && !selectedOffice?.shifts.isNullOrEmpty()) {
        if(uiState.office!=null  && uiState.office.shifts.isNullOrEmpty()){
            item {
                AddButtonWidget(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    label = "Add Shift",
                    color = MaterialTheme.colorScheme.secondary,
                    
                    onClick = onAddShift
                )
            }
        }
        if(!uiState.office?.shifts.isNullOrEmpty()) {
            item {
                SeatShiftsFilter(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    shifts = uiState.shifts,
                    value = uiState.activeShifts,
                    onValueChange = onActiveShiftsChanged,
                )
            }


            if (uiState.office.totalSeat!=null && uiState.office.totalSeat >= 0) {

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
                        SeatsSelectorWidget(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 8.dp, vertical = 12.dp),
                            totalSeatsCount = uiState.office?.totalSeat ?: 0,
//                    selectedShiftWithSeats = value,
//                    onSelectedShiftWithSeat = onValueChange,
                            availableShifts = uiState.activeShifts,
                            allocations = uiState.allocations,
                            showFilter = true,
                            onlyClick = true,
                            onSelectedShiftWithSeat = onSelectedShiftWithSeat


                        )
                    }
                }
            }
//                }
        }

        if (uiState.office?.totalSeat==null || uiState.office.totalSeat <= 0) {

            item {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp).background(
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.02f),
                        shape = RoundedCornerShape(TdResDimens.dp20)
                    ).padding( 20.dp)
                ) {
                    Text("No Seats Available", color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f))
                }
            }
        }

    }
}

@Preview(
//    widthDp = 1000
)
@Composable
fun SeatsPreview() {
//    var profileEditFormState = remember {
//        mutableStateOf(ProfileEditFormState())
//    }
    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        SeatsScreen(
            uiState = SeatsUiState(
                office = DummyDataOffice.OFFICE,
                allocations = listOf(DummyDataSeatAllocation.ALLOCATION),
                shifts = DummyDataShift.SHIFTS
            )
        )
        /*Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {

            Box(Modifier.weight(1f)) {


                SeatsScreen(
                    uiState = SeatsUiState(
                        office = DummyDataOffice.OFFICE,
                        allocations = listOf(DummyDataAllocation.ALLOCATION),
                        shifts = DummyDataShift.SHIFTS
                    )
                )
            }
            Box(Modifier.weight(1f)) {
                SeatsScreen(
                    uiState = SeatsUiState(
                        office = DummyDataOffice.OFFICE,
                        allocations = listOf(DummyDataAllocation.ALLOCATION),
                        shifts = DummyDataShift.SHIFTS.filter { it.id == 205 }
                    ))
            }
        }*/

    }
}