package com.parikshapro.library.ui.pages.account

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.parikshapro.library.data.dummy.DummyDataUser
import com.parikshapro.library.ui.pages.account.forms.UserAddressFormState
import com.parikshapro.library.ui.pages.account.forms.UserAddressFormWidget
import com.parikshapro.library.ui.pages.account.forms.UserInfoFormState
import com.parikshapro.library.ui.pages.account.forms.UserInfoFormWidget
import com.parikshapro.library.ui.pages.account.parts.AccountActionsWidget
import com.parikshapro.library.ui.pages.account.parts.AccountSubscriptionCard
import com.parikshapro.library.ui.pages.account.parts.UserAddressCard
import com.parikshapro.library.ui.pages.account.parts.UserInfoCard
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import de.palm.composestateevents.EventEffect
import timber.log.Timber


/**
 * Created by Niraj on 15-08-2025
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AccountPage(
    viewModel: AccountViewModel = hiltViewModel()
) {

//    OfficesScreen(
//    uiState = viewModel.uiState,
//    pagingStateFlow = viewModel.pagingDataState,
//
//    )

    /*Scaffold(
    topBar = {
        TopAppBar(
            title = { Text("Shifts") },
            navigationIcon = {
                IconButton(onClick = { *//* Back *//* }) {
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
    )
    {
        padding ->
        Column(modifier = Modifier
            .padding(padding)
            .fillMaxSize()) {  }
    }*/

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


        viewModel.navigateBack()
    }

    Box {
        AccountEditScreen(
            uiState = viewModel.uiState,
            snackbarHostState,
            viewModel.userDetailInfoFormState,
            viewModel.userDetailAddressFormState,

//            user = viewModel.uiState.user,
            onUpdateUiState = {
                viewModel.onUpdateUiState(it)
            },
            navigateBack = {
                viewModel.navigateBack()
            },
            onCancelInfo = { viewModel.formCancelInfo() },
            onCancelAddress = { viewModel.formCancelAddress() },
            onSubmitInfo = {
                viewModel.bFormSubmitInfo()
            },
            onSubmitAddress = {
                viewModel.bFormSubmitAddress()
            },
            onClickSubscriptionEdit = {
                viewModel.bOnClickSubscriptionEdit()

            },
            onClickLogout = {
                viewModel.bLogout()
            },
            onClickForgotPassword = {
                viewModel.bChangePassword()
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
fun AccountEditScreen(
    uiState: AccountEditUiState,
    snackbarHostState: SnackbarHostState,
    userInfoFormState: MutableState<UserInfoFormState>,
    userAddressFormState: MutableState<UserAddressFormState>,
//    user: UserDetailRM? = null,
    onUpdateUiState: (uiState: AccountEditUiState) -> Unit = {},
    navigateBack: () -> Unit = {},

    onCancelInfo: () -> Unit = {},
    onCancelAddress: () -> Unit = {},
    onSubmitInfo: () -> Unit = {},
    onSubmitAddress: () -> Unit = {},
    onClickSubscriptionEdit: () -> Unit = {},
    onClickLogout: () -> Unit = {},
    onClickForgotPassword: () -> Unit = {}
) {
    val lazyListState = rememberLazyListState()
    Scaffold(

        modifier = Modifier
            .fillMaxSize()
            .imePadding(),
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },

        topBar = {
            TopAppBar(
                title = { Text("Account") },
                navigationIcon = {
                    IconButton(onClick = navigateBack) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null)
                    }
                }
            )
        },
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


            item {
                Spacer(Modifier.height(8.dp))
            }

            item {

                Box {
                    if (!uiState.isEditingInfo) {

                        UserInfoCard(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = TdResDimens.dp20),
                            userDetail = uiState.userDetail,
                            isForEdit = !uiState.isRestrictedInfo,
                            onEdit = {
                                onUpdateUiState.invoke(
                                    uiState.copy(
                                        isEditingInfo = true,
                                        isRestrictedAddress = true,
                                        isRestrictedOthers = true
                                    )
                                )
                            }
                        )
                    } else {
                        UserInfoFormWidget(
                            formState = userInfoFormState,
                            onSubmit = onSubmitInfo,
                            onCancel = onCancelInfo
                        )
                    }
                }

            }

            if (uiState.userId != null) {

                /*item {


                    DottedLine(
                        Modifier
                            .fillMaxWidth()

                            .padding(horizontal = TdResDimens.dp20)
                    )
                }*/
                item {
                    Spacer(
                        Modifier
                            .fillMaxWidth()
                            .height(TdResDimens.dp20)
                    )
                }
                item {

                    Box {
//                    UserDetailAddressFormWidget(
//                        modifier = Modifier.alpha(if (uiState.isRestrictedAddress) 0.4f else 1.0f),
//                        formState = userAddressFormState,
//                        onSubmit = onSubmitAddress
//                    )

                        /* if (uiState.userId!=null && !uiState.isEditingAddress) {

                             UserAddressCard(
                                 modifier = Modifier
                                     .fillMaxWidth()
                                     .padding(horizontal = TdResDimens.dp20),
                                 userDetail = uiState.userDetail,
                                 isForEdit = !uiState.isRestrictedAddress,
                                 onEdit = {
                                     onUpdateUiState.invoke(
                                         uiState.copy(
                                             isEditingAddress = true,
                                             isRestrictedInfo = true,
                                             isRestrictedDocument = true
                                         )
                                     )
                                 }
                             )
                         } else {
                             UserAddressFormWidget(
                                 formState = userAddressFormState,
                                 onSubmit = onSubmitAddress,
                                 onCancel = onCancelAddress

                             )
                         }*/
//
//                    if (uiState.isRestrictedAddress) {
//                        Box(
//                            Modifier
//                                .matchParentSize()
//                                .background(Color.Transparent)
//                                .clickable(enabled = true) { }
//                        )
//                    }
                    }


                }

                /* item {


                     DottedLine(
                         Modifier
                             .fillMaxWidth()
                             .padding(horizontal = TdResDimens.dp20)
                     )
                 }*/

                /*item {
                    Spacer(
                        Modifier
                            .fillMaxWidth()
                            .padding(horizontal = TdResDimens.dp20)
                    )
                }*/


            }

            item {

                Box {
                    if (!uiState.isRestrictedOthers) {
                        AccountSubscriptionCard(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),
                            clientSubscription = uiState.clientSubscription,
                            onEdit = {
                                onClickSubscriptionEdit.invoke()
                            }
                        )
                    }
                }

            }

            item {

                Box {
                    if (!uiState.isRestrictedOthers) {
                        AccountActionsWidget(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),
                            onForgotPassword = {
                                onClickForgotPassword()
                            },
                            onLogout = {

                                onClickLogout()

                            }
                        )
                    }
                }

            }

            item {
                Spacer(Modifier.height(8.dp))
            }

        }
    }
}


@Preview(

    heightDp = 1500
)
@Composable
fun UserDetailEditScreenPreview() {

    val formStateInfo = remember {
        mutableStateOf(DummyDataUser.FORM_INFO)
    }


    val formStateAddress = remember {
        mutableStateOf(DummyDataUser.FORM_ADDRESS)
    }


    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        AccountEditScreen(
            uiState = AccountEditUiState(
                isEditingAddress = false,
                isEditingInfo = false,
                isEditingDocument = false,
                userId = 12,
                userDetailId = 23
            ),
            snackbarHostState = snackbarHostState,
            formStateInfo,
            formStateAddress
//            user = DummyDataUserDetail.STUDENT
        )
    }
}