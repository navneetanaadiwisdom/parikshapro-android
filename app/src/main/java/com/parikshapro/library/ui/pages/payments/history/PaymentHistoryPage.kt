package com.parikshapro.library.ui.pages.payments.history

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Observer
import androidx.navigation.NavBackStackEntry
import androidx.paging.LoadState
import com.parikshapro.library.R
import com.parikshapro.library.data.dummy.DummyDataAllocation
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.domain.parts.students.states.rememberStudentById
import com.parikshapro.library.types.allocations.PaymentHistoryRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.pages.allocations.seats.edit.SeatAllocationEditResultArg
import com.parikshapro.library.ui.pages.payments.history.parts.PaymentHistoryItemCard
import com.parikshapro.library.ui.pages.students.args.StudentResultArg
import com.parikshapro.library.ui.pages.students.parts.StudentAddressCard
import com.parikshapro.library.ui.pages.students.parts.StudentExamCard
import com.parikshapro.library.ui.pages.students.parts.StudentInfoCard
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.payments.parts.StudentLastPaymentCard
import com.parikshapro.library.ui.sections.students.parts.StudentAvatarWidget
import com.parikshapro.library.ui.sections.students.parts.StudentSeatAllocationCard
import com.parikshapro.library.ui.sections.students.selector.item.StudentSelectorItem
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import timber.log.Timber


/**
 * Created by Niraj on 24-08-2025
 */
@Composable
fun PaymentHistoryPage(
//
//    entry: NavBackStackEntry,
    viewModel: PaymentHistoryViewModel = hiltViewModel(),
    studentId: String? = null
) {

    val snackbarHostState = remember { SnackbarHostState() }


    LaunchedEffect(Unit) {
        viewModel.loadStates()
    }




    BackHandler(enabled = true) {
        Timber.d("haha here")

        viewModel.navigateBack()
    }

    Box {
        PaymentHistoryScreen(
            uiState = viewModel.uiState,

//            snackbarHostState,
//            viewModel.officeInfoFormState,
//            viewModel.officeAddressFormState,
            navigateBack = {
                viewModel.navigateBack()
            },
            onClickItem = {
                viewModel.navigateToReceipt(it)
            },
            onEditItem = {
                viewModel.navigateToEdit(it)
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


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PaymentHistoryScreen(
    uiState: PaymentHistoryUiState,
    navigateBack: () -> Unit = {},
    onEdit: () -> Unit = {},
    onClickItem: (PaymentHistoryRM) -> Unit = {},
    onEditItem: (PaymentHistoryRM) -> Unit = {}
) {
    val lazyListState = rememberLazyListState()
    val student by rememberStudentById(uiState.studentId)

     Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Payment History") },
                navigationIcon = {
                    IconButton(onClick = navigateBack) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null)
                    }
                },
                actions = {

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

//                .padding(it) // Use padding() instead of contentPadding
                .consumeWindowInsets(it)
                .padding(horizontal = 12.dp),

            state = lazyListState,
            contentPadding = it,
            verticalArrangement = Arrangement.spacedBy(20.dp)
//        .verticalScroll(rememberScrollState())
        ) {
            item{
                Spacer(Modifier.height(1.dp))
            }

            if (student != null) {
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Avatar

                        StudentAvatarWidget(
                            photoPath = student?.photoPath,
                            size = TdResDimens.dp48,
                            name = student?.getFirstAndLastName(),
                            isCircular = true
                        )

                        Spacer(modifier = Modifier.width(12.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                student?.getFirstAndLastName() ?: "",
                                style = TdResTextStyles.h5Medium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                student?.getContactInfo() ?: "",
                                style = TdResTextStyles.h6,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                            )
                        }
                    }
                }
            }

            if(uiState.allocations.isEmpty()){
                    item {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.01f),
                                    shape = RoundedCornerShape(TdResDimens.dp20)
                                )
                                .padding(20.dp)
                        ) {
                            Text(
                                "No past payments available",
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f)
                            )
                        }
                    }

            }

            items(uiState.allocations.size) { index ->

                val entity = uiState.allocations[index];
                PaymentHistoryItemCard(
                    entity,
                    onClick = {
                        onClickItem?.invoke(entity)

                    },
                    onEdit = {
                        onEditItem.invoke(entity)
                    }
                )
            }
        }
    }
    /*if (uiState.student != null) {
        StudentInfoCard(student = uiState.student)
        StudentAddressCard(student = uiState.student)
        StudentSeatAllocationCard(
            student = uiState.student,
            onSeatAllocation = onSeatAllocation
        )
        uiState.student.exam?.let { StudentExamCard(exam = it) } // assuming a field
//                if(uiState.student.)
        StudentLastPaymentCard(
            studentId = uiState.studentId
        )
    }*/


}


@Preview(
)
@Composable
fun PaymentHistoryScreenPreview() {


    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        PaymentHistoryScreen(
            uiState = PaymentHistoryUiState(
                studentId = DummyDataStudent.STUDENT.id,
                allocations = listOf(DummyDataAllocation.ALLOCATION),
            ),
        )
    }
}