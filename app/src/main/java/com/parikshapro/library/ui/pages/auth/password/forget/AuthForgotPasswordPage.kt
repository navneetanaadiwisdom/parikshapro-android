package com.parikshapro.library.ui.pages.auth.password.forget

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.isImeVisible
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.rememberLazyListState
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
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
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
import com.parikshapro.library.ui.pages.auth.password.forget.forms.AuthForgotPasswordFormState
import com.parikshapro.library.ui.pages.auth.password.forget.forms.AuthResetPasswordFormState
import com.parikshapro.library.ui.pages.auth.password.forget.screens.AuthForgotPasswordResetScreen
import com.parikshapro.library.ui.pages.auth.password.forget.screens.AuthForgotPasswordSubScreen
import com.parikshapro.library.ui.pages.auth.signup.screens.AuthSignupOtpVerifyScreen
import com.parikshapro.library.ui.pages.auth.signup.screens.AuthSignupSubScreen
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import de.palm.composestateevents.EventEffect
import timber.log.Timber


/**
 * Created by Niraj on 22-08-2025
 */
@Composable
fun  AuthForgotPasswordPage(
    viewModel: AuthForgotPasswordViewModel = hiltViewModel()
) {
    Timber.d("AuthSignupPage: ")


    val snackbarHostState = remember { SnackbarHostState() }

//    val imeVisible = rememberImeVisible()

    LaunchedEffect(Unit) {
//        viewModel.isOnboarding(onboarding)
        viewModel.loadStates()
    }
    EventEffect(
        event = viewModel.uiState.eventSnackbar,
        onConsumed = viewModel::onConsumedEventSnackbar
    ) {
        snackbarHostState.showSnackbar(it)
    }


    Box {
        AuthForgotPasswordScreen(
            viewModel.uiState,
            snackbarHostState = snackbarHostState,
            viewModel.forgotPasswordFormState,
            resetPasswordFormState = viewModel.resetPasswordFormState,
            navigateBack = { viewModel.onBackPress() },
            onClickSubmitForgotPassword = {
                viewModel.bSubmitForgotPassword()
            },
            onClickCancelResetPassword ={
                viewModel.bCancelResetPassword()
            },
            onClickSubmitResetPassword = {
                viewModel.bSubmitResetPassword()
            },

            onClickResendCode = {
                viewModel.bResendCode()
            },
            onClickLogin = {
                viewModel.navigateToLogin()

            },

            onSnackbar = {
                viewModel.triggerEventSnackbar(it)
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

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun AuthForgotPasswordScreen(
    uiSate: AuthForgotPasswordUiState,
    snackbarHostState: SnackbarHostState,
    forgotPasswordFormState: MutableState<AuthForgotPasswordFormState>,

    resetPasswordFormState: MutableState<AuthResetPasswordFormState>,
    onBackPress: () -> Unit = {},
    navigateBack: () -> Unit = {},

    onClickSubmitForgotPassword: () -> Unit = {},
    onClickSubmitResetPassword: () -> Unit = {},

    onClickCancelResetPassword: () -> Unit = {},

    onClickLogin: () -> Unit = {},
    onClickResendCode:() ->  Unit = {},
    onSnackbar: (message: String) -> Unit = {}
) {
    val lazyListState = rememberLazyListState()
    val firstVisibleItemIndex = remember {
        lazyListState.firstVisibleItemIndex
    }
//    val imeVisible = WindowInsets.ime.getBottom(LocalDensity.current) > 0
//    val imeVisible = rememberImeVisible()
    val imeVisible = WindowInsets.isImeVisible

//    Timber.d("imeVisible: ${imeVisible}")

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .imePadding(),
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        topBar = {
            TopAppBar(
                colors = if (firstVisibleItemIndex > 0) TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.1f), //Add your own color here, just to clarify.
                ) else TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent //Add your own color here, just to clarify.
                ),

//                TopAppBarDefaults.smallTopAppBarColors(
//                    containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.8f),
//                    titleContentColor = MaterialTheme.colorScheme.onSurface,
//                ),
                navigationIcon = {
                    IconButton(onClick = navigateBack) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null)
                    }
                },


                title = {
//                    Text("Top app bar")
                }
            )
        },
    ) {

        if (uiSate.isResetPasswordActive) {
            AuthForgotPasswordResetScreen(

                paddingValues = it,
                editFormState = resetPasswordFormState,
                snackbarHostState = snackbarHostState,
                onBackPress = {},

                onClickSubmit = {onClickSubmitResetPassword()},
                onClickCancel = {onClickCancelResetPassword()},
                onClickResendCode = {
                    onClickResendCode()
                },
                onSnackbar = {}
            )
        } else {
            AuthForgotPasswordSubScreen(
                uiSate = uiSate,
                paddingValues = it,
                editFormState = forgotPasswordFormState,
                snackbarHostState = snackbarHostState,

                onClickSubmit = {onClickSubmitForgotPassword()},
                onClickLogin = {onClickLogin()},
                onSnackbar = {}
            )
        }


    }

}

@Preview()
@Composable
fun AuthForgotPasswordScreenPreview() {
    var forgotPasswordFormState = remember {
        mutableStateOf(AuthForgotPasswordFormState())
    }
    var resetPasswordFormState = remember {
        mutableStateOf(AuthResetPasswordFormState())
    }

    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        AuthForgotPasswordScreen(
            AuthForgotPasswordUiState(
                isResetPasswordActive = false
            ),
            snackbarHostState,
            forgotPasswordFormState,
            resetPasswordFormState
        )
    }
}