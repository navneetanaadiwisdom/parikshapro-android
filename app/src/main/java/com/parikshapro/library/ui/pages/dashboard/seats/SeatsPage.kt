package com.parikshapro.library.ui.pages.dashboard.seats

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
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.parikshapro.library.data.dummy.DummyDataAllocation
import com.parikshapro.library.data.dummy.DummyDataOffice
import com.parikshapro.library.data.dummy.DummyDataShift
import com.parikshapro.library.ui.pages.dashboard.home.parts.SeatsOverviewWidgetWrapped
import com.parikshapro.library.ui.pages.dashboard.home.parts.StudentJoiningOverviewWidgetWrapped
import com.parikshapro.library.ui.resources.drawable.TdResDrawable
import com.parikshapro.library.ui.resources.extends.modifier.innerShadow
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.seats.SeatsSelectorWidget
import com.parikshapro.library.ui.shared.office.OfficeSelector
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.CloseButtonWidget
import de.palm.composestateevents.EventEffect

/**
 * Created by Niraj on 8-01-2025.
 */
@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun SeatsPage(
    snackbarHostState: SnackbarHostState,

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



    Box() {

        SeatsScreen(
            viewModel.uiState,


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


    uiState: SeatsUiState,paddingValues: PaddingValues = PaddingValues(

        0.dp
    )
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
            OfficeSelector(modifier = Modifier
                .padding(horizontal = 20.dp))
        }



        item {
            OutlinedCard(
                modifier = Modifier
                    .fillMaxWidth().
                        padding(horizontal = 20.dp),
                RoundedCornerShape(24.dp),
                border = BorderStroke(1.dp, color = MaterialTheme.colorScheme.surface),
                colors = CardColors(
                    containerColor = MaterialTheme.colorScheme.background,
                    contentColor = MaterialTheme.colorScheme.onSurface,
                    disabledContainerColor = MaterialTheme.colorScheme.background,
                    disabledContentColor = MaterialTheme.colorScheme.onSurface
                )
            ) {
                SeatsSelectorWidget(
                    modifier = Modifier.fillMaxWidth().
                            padding(horizontal = 8.dp, vertical = 12.dp),
                    totalSeatsCount = uiState.office?.totalSeat?:0,
//                    selectedShiftWithSeats = value,
//                    onSelectedShiftWithSeat = onValueChange,
                    availableShifts = uiState.shifts,
                    allocations = uiState.allocations,
                    showFilter = true,
                    onlyClick = true


                )
            }
        }

    }
}

@Preview(showBackground = true)
@Composable
fun SeatsPreview() {
//    var profileEditFormState = remember {
//        mutableStateOf(ProfileEditFormState())
//    }
    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        SeatsScreen(uiState = SeatsUiState(
            office = DummyDataOffice.OFFICE,
            allocations = listOf(DummyDataAllocation.ALLOCATION),
            shifts = DummyDataShift.SHIFTS
        ))
    }
}