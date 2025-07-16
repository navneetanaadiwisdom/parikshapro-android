package com.parikshapro.library.ui.pages.students.details
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil3.compose.rememberAsyncImagePainter
import com.parikshapro.library.R
import com.parikshapro.library.data.dummy.DummyDataOffice
import com.parikshapro.library.data.dummy.DummyDataPayment
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.types.payments.PaymentRM
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.ui.pages.offices.edit.OfficeEditScreen
import com.parikshapro.library.ui.pages.offices.edit.OfficeEditUiState
import com.parikshapro.library.ui.pages.offices.edit.OfficeEditViewModel
import com.parikshapro.library.ui.pages.students.parts.StudentAddressCard
import com.parikshapro.library.ui.pages.students.parts.StudentDetailsHeaderCard
import com.parikshapro.library.ui.pages.students.parts.StudentExamCard
import com.parikshapro.library.ui.pages.students.parts.StudentInfoCard
import com.parikshapro.library.ui.pages.students.parts.StudentLastPaymentCard
import com.parikshapro.library.ui.pages.students.parts.StudentSeatAllocationCard
import com.parikshapro.library.ui.sections.students.parts.StudentAvatarWidget
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme

/**
 * Created by Niraj on 10/07/2025
 */
@Composable
fun StudentDetailsPage(
    viewModel: StudentDetailsViewModel = hiltViewModel(),
    id: String? = null
) {

    val snackbarHostState = remember { SnackbarHostState() }


    LaunchedEffect(Unit) {
        viewModel.loadStates()
    }
    Box {
        StudentDetailsScreen(
            uiState = viewModel.uiState,
            onAssignLibraryClick = {
//                viewModel.onAssignLibraryClick: () -> Unit = {}
            }
//            snackbarHostState,
//            viewModel.officeInfoFormState,
//            viewModel.officeAddressFormState,
//            navigateBack = {
//                viewModel.navigateBack()
//            },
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
fun StudentDetailsScreen( uiState: StudentDetailsUiState, onAssignLibraryClick: () -> Unit = {}) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(uiState.student?.getFirstAndLastName()?:"Details") },
                navigationIcon = {
                    IconButton(onClick = { /* Back */ }) {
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
                StudentInfoCard(student=uiState.student)
                StudentAddressCard(student=uiState.student)
                StudentSeatAllocationCard(uiState.student, onAssignLibraryClick = onAssignLibraryClick)
                uiState.student.exam?.let { StudentExamCard(exam = it) } // assuming a field
//                if(uiState.student.)
                StudentLastPaymentCard(
                    studentId = uiState.studentId
                )
            }
        }
    }
}


@Preview()
@Composable
fun StudentDetailsScreenPreview() {


    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        StudentDetailsScreen(
            uiState = StudentDetailsUiState(
                student = DummyDataStudent.STUDENT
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