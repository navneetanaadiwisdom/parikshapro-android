package com.parikshapro.library.ui.pages.subscriptions.packages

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
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.ui.pages.students.edit.forms.StudentAddressFormState
import com.parikshapro.library.ui.pages.students.edit.forms.StudentAddressFormWidget
import com.parikshapro.library.ui.pages.students.edit.forms.StudentDocumentFormState
import com.parikshapro.library.ui.pages.students.edit.forms.StudentDocumentFormWidget
import com.parikshapro.library.ui.pages.students.edit.forms.StudentInfoFormState
import com.parikshapro.library.ui.pages.students.edit.forms.StudentInfoFormWidget
import com.parikshapro.library.ui.pages.students.parts.StudentAddressCard
import com.parikshapro.library.ui.pages.students.parts.StudentDocumentsCard
import com.parikshapro.library.ui.pages.students.parts.StudentInfoCard
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.line.DottedLine
import de.palm.composestateevents.EventEffect
import timber.log.Timber


/**
 * Created by Niraj on 05-09-2025
 */
@Composable
fun SubscriptionPackagesPage (
    viewModel: SubscriptionPackagesViewModel = hiltViewModel(), id: String? = null
) {


    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        viewModel.loadStates()
    }


    EventEffect(
    event = viewModel.uiState.eventSnackbar,
    onConsumed = viewModel::onConsumedEventSnackbar
    ) {
        snackbarHostState.showSnackbar(it)
    }


//
    BackHandler(enabled = true) {
        Timber.d("haha here")
//        viewModel.onPopBackStack(
//            LocalNavigationState.rootNavigation.getNavController
//                .previousBackStackEntry
//        )


//        viewModel.navigateBack()
    }

    Box {
        SubscriptionPackagesScreen(
            uiState = viewModel.uiState,
            snackbarHostState,

//            student = viewModel.uiState.student,
            onClickLogout = {
                viewModel.bLogout()
            },
            navigateBack = {
//                viewModel.navigateBack()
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
fun SubscriptionPackagesScreen(
    uiState: SubscriptionPackagesUiState,
    snackbarHostState: SnackbarHostState,

    onClickLogout: () -> Unit = {},
//    student: StudentRM? = null,
    onUpdateUiState: (uiState: SubscriptionPackagesUiState) -> Unit = {},
    navigateBack: () -> Unit = {},

) {
    val lazyListState = rememberLazyListState()
    Scaffold(

        modifier = Modifier
            .fillMaxSize()
            .imePadding(),
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },

        topBar = {
            TopAppBar(
                title = { Text("Subscribe") },
                navigationIcon = {
                    /*IconButton(onClick = navigateBack) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null)
                    }*/
                },
                actions = {
                    Box(
                        modifier = Modifier
                            .wrapContentWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(MaterialTheme.colorScheme.onSurface.copy(
                                alpha = 0.04f
                            ))
                            .clickable { onClickLogout() }
                            .padding(16.dp)
                    ) {
                        Row(
                            modifier = Modifier.wrapContentWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceAround
                        ) {
                            Text( "logout", color = TdResColors.StateRed, style = TdResTextStyles.buttonSmall)

                        }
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

//                .padding(it) // Use padding() instead of contentPadding
                .consumeWindowInsets(it)
//                .imePadding()
            ,
            contentPadding = it,
            state = lazyListState
        ) {

//        Column(
//            modifier = Modifier
//                .padding(padding)
//
//                .fillMaxSize()
//
//                .verticalScroll(rememberScrollState()),
//        ) {
//            SearchBar(uiState.searchQuery, onSearch)

            item {
                Spacer(Modifier.height(8.dp))
            }

//            OfficeSelector(
//                modifier = Modifier
//                    .padding(horizontal = 20.dp)
//            )

                item {


                    DottedLine(
                        Modifier
                            .fillMaxWidth()
                            .padding(horizontal = TdResDimens.dp20)
                    )
                }



        }
    }
}


@Preview(

    heightDp = 2000
)
@Composable
fun SubscriptionPackagesScreenPreview() {


    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        SubscriptionPackagesScreen(
            uiState = SubscriptionPackagesUiState(),
            snackbarHostState = snackbarHostState
//            student = DummyDataStudent.STUDENT
        )
    }
}