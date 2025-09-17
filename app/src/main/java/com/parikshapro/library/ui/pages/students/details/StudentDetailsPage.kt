package com.parikshapro.library.ui.pages.students.details

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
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
import com.parikshapro.library.R
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.pages.allocations.seats.edit.SeatAllocationEditResultArg
import com.parikshapro.library.ui.pages.students.args.StudentResultArg
import com.parikshapro.library.ui.pages.students.parts.StudentAddressCard
import com.parikshapro.library.ui.pages.students.parts.StudentExamCard
import com.parikshapro.library.ui.pages.students.parts.StudentInfoCard
import com.parikshapro.library.ui.sections.payments.parts.StudentLastPaymentCard
import com.parikshapro.library.ui.sections.students.parts.StudentLockerAllocationCard
import com.parikshapro.library.ui.sections.students.parts.StudentSeatAllocationCard
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import timber.log.Timber

/**
 * Created by Niraj on 10/07/2025
 */
@Composable
fun StudentDetailsPage(

    entry: NavBackStackEntry,
    viewModel: StudentDetailsViewModel = hiltViewModel(),
    id: String? = null
) {

    val snackbarHostState = remember { SnackbarHostState() }


    LaunchedEffect(Unit) {
        viewModel.loadStates()
    }

    val result =
        entry.savedStateHandle.getLiveData<StudentResultArg>(StudentResultArg.RESULT_KEY)
    DisposableEffect(result) { // <- Tied to LiveData itself
        val observer = Observer<StudentResultArg?> { resultArgs ->
            if (resultArgs != null) {
                entry.savedStateHandle.remove<StudentResultArg>(StudentResultArg.RESULT_KEY)
                if (resultArgs.resultArg == UiConstants.NavigationResultArgs.resultSuccess) {
                    viewModel.loadStates(true)
                }
            }
        }
        result.observeForever(observer)
        onDispose {
            result.removeObserver(observer)
        }
    }

    val resultSeatAllocation =
        entry.savedStateHandle.getLiveData<SeatAllocationEditResultArg>(SeatAllocationEditResultArg.RESULT_KEY)
    DisposableEffect(resultSeatAllocation) { // <- Tied to LiveData itself
        val observerSeatAllocation = Observer<SeatAllocationEditResultArg?> { resultArgs ->
            if (resultArgs != null) {
                entry.savedStateHandle.remove<SeatAllocationEditResultArg>(
                    SeatAllocationEditResultArg.RESULT_KEY
                )

                if (resultArgs.resultArg == UiConstants.NavigationResultArgs.resultSuccess) {
                    viewModel.loadStates(true)
                }
            }
        }
        resultSeatAllocation.observeForever(observerSeatAllocation)
        onDispose {
            resultSeatAllocation.removeObserver(observerSeatAllocation)
        }
    }


    BackHandler(enabled = true) {
        Timber.d("haha here")

        viewModel.navigateBack()
    }

    Box {
        StudentDetailsScreen(
            uiState = viewModel.uiState,

//            snackbarHostState,
//            viewModel.officeInfoFormState,
//            viewModel.officeAddressFormState,
            navigateBack = {
                viewModel.navigateBack()
            },
            onEdit = {
                viewModel.navigateToEdit()
            },
            onSeatAllocation = {
                viewModel.navigateToSeatAllocation()
            },
            onLockerAllocation = {
                viewModel.navigateToLockerAllocation()
            },
            onClickPaymentHistoryAll = {
                viewModel.navigateToPaymentHistory()
            }

//            onSubmitInfo = {
//                viewModel.bFormSubmitInfo()
//            },
//            onSubmitAddress = {
//                viewModel.bFormSubmitAddress()
//            },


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
fun StudentDetailsScreen(
    uiState: StudentDetailsUiState,
    navigateBack: () -> Unit = {},
    onEdit: () -> Unit = {},
    onSeatAllocation: () ->  Unit = {},
    onLockerAllocation: () ->  Unit = {},
    onClickPaymentHistoryAll: () ->  Unit = {}
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(uiState.student?.getFirstAndLastName() ?: "Details") },
                navigationIcon = {
                    IconButton(onClick = navigateBack) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null)
                    }
                },
                actions = {
                    IconButton(
                        modifier = Modifier
                            .padding(end = 20.dp)
                            .size(32.dp) // adjust size as needed
                            .clip(
                                RoundedCornerShape(
                                    8.dp
                                )
                            )
                            .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.12f))
                            .padding(all = 0.dp),

                        onClick = { onEdit?.invoke() },


                        ) {
                        Icon(
                            painterResource(id = R.drawable.ic_if_edit_2),

                            modifier = Modifier.size(20.dp),
                            contentDescription = null, tint = Color(0xFFB084F7)
                        )
                    }
                }
            )
        },
//        floatingActionButton = {
//            FloatingActionButton(onClick = onAdd) {
//                Icon(Icons.Default.Add, contentDescription = null)
//            }
//        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            if (uiState.student != null) {
                StudentInfoCard(student = uiState.student)
                StudentAddressCard(student = uiState.student)
                StudentSeatAllocationCard(
                    student = uiState.student,
                    onSeatAllocation = onSeatAllocation
                )
                StudentLockerAllocationCard(
                    student = uiState.student,
                    onLockerAllocation = onLockerAllocation,

                )
                uiState.student.exam?.let { StudentExamCard(exam = it) } // assuming a field
//                if(uiState.student.)


                StudentLastPaymentCard(
                    studentId = uiState.studentId,
                    onClickPaymentHistoryAll = {
                        onClickPaymentHistoryAll()
                    },
                    optionalPaymentType = true
                )
            }
        }
    }
}


@Preview(
    heightDp = 1400
)
@Composable
fun StudentDetailsScreenPreview() {


    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        StudentDetailsScreen(
            uiState = StudentDetailsUiState(
                student = DummyDataStudent.STUDENT,
            ),
        )
    }
}


//@Composable
//fun StudentHeader(student: StudentRM) {
//    Row(verticalAlignment = Alignment.CenterVertically) {
//        StudentAvatarWidget(photoPath = student.photoPath, name = "${student.firstName} ${student.lastName.orEmpty()}")
//
//        Column(modifier = Modifier.padding(start = 12.dp)) {
//            Text("${student.firstName} ${student.lastName.orEmpty()}", style = MaterialTheme.typography.titleMedium)
//            Text("${student.contact.orEmpty()}, ${student.emailId.orEmpty()}", style = MaterialTheme.typography.bodySmall)
//            Text("Joined: Nov 6, 2024", style = MaterialTheme.typography.labelSmall) // TODO: Format from actual date
//        }
//    }
//}

//@Composable
//fun ProfileImage(photoPath: String?) {
//    val painter = if (!photoPath.isNullOrEmpty()) rememberAsyncImagePainter(photoPath)
//    else painterResource(id = R.drawable.ic_if_gallery_add)
//
//    Image(
//        painter = painter,
//        contentDescription = "Profile Image",
//        modifier = Modifier
//            .size(60.dp)
//            .clip(CircleShape)
//            .border(1.dp, Color.LightGray, CircleShape)
//    )
//}