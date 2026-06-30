package com.parikshapro.library.ui.student.pages.auth.signup

import androidx.activity.compose.LocalActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.parikshapro.library.R
import com.parikshapro.library.providers.google.GoogleCredentialSignInResult
import com.parikshapro.library.ui.owner.pages.auth.common.forms.AuthOtpVerifyFormState
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.student.pages.auth.signup.forms.StudentSignupFormState
import com.parikshapro.library.ui.student.pages.auth.signup.screens.StudentSignupOtpVerifyScreen
import com.parikshapro.library.ui.student.pages.auth.signup.screens.StudentSignupSubScreen
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.v2.buttons.AppIconButtonV2Widget
import de.palm.composestateevents.EventEffect
import kotlinx.coroutines.launch
import timber.log.Timber

/**
 * Created by Niraj on 20-06-2026
 */
@Composable
fun StudentSignupPage(
    viewModel: StudentSignupViewModel = hiltViewModel(),
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val activity = LocalActivity.current
    val scope = rememberCoroutineScope()
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        val data = result.data
        scope.launch {
            viewModel.handleGoogleSignInResult(data)
        }
    }

    EventEffect(
        event = viewModel.uiState.eventSnackbar,
        onConsumed = viewModel::onConsumedEventSnackbar
    ) {
        snackbarHostState.showSnackbar(it)
    }

    Box {
        StudentSignupScreen(
            uiState = viewModel.uiState,
            snackbarHostState = snackbarHostState,
            signupFormState = viewModel.signupEditFormState,
            otpVerifyFormState = viewModel.otpVerifyFormState,
            navigateBack = { viewModel.onBackPress() },
            onClickSubmitSignup = { viewModel.bSubmitSignup() },
            onClickCancelOtp = { viewModel.bCancelOtp() },
            onClickSubmitOtp = { viewModel.bSubmitOtp() },
            onClickLogin = { viewModel.navigateToLogin() },
            onClickResendCode = { viewModel.bResendCode() },
            onClickGoogleLogin = {
                scope.launch {
                    try {
                        if (activity != null) {
                            val result = viewModel.launchCredentialManager(activity)
                            when (result) {
                                is GoogleCredentialSignInResult.Error -> {
                                    launcher.launch(viewModel.getGoogleSignInIntent())
                                }

                                is GoogleCredentialSignInResult.Success -> {
                                    viewModel.loginWithGoogleIdToken(result.idToken)
                                }

                                else -> {}
                            }
                        }
                    } catch (e: Exception) {
                        Timber.e(e, "Error launching credential manager")
                    }
                }
            }
        )

        if (viewModel.uiState.isInProgress) {
            Column(
                modifier = Modifier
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
fun StudentSignupScreen(
    uiState: StudentSignupUiState,
    snackbarHostState: SnackbarHostState,
    signupFormState: androidx.compose.runtime.MutableState<StudentSignupFormState>,
    otpVerifyFormState: androidx.compose.runtime.MutableState<com.parikshapro.library.ui.owner.pages.auth.common.forms.AuthOtpVerifyFormState>,
    navigateBack: () -> Unit = {},
    onClickSubmitSignup: () -> Unit = {},
    onClickSubmitOtp: () -> Unit = {},
    onClickCancelOtp: () -> Unit = {},
    onClickLogin: () -> Unit = {},
    onClickGoogleLogin: () -> Unit = {},
    onClickResendCode: () -> Unit = {}
) {
    val isDarkTheme = isSystemInDarkTheme()
    val backgroundColor = if (isDarkTheme) Color(0xFF26252D) else Color(0xFFE5E1E7)

//    Surface(
//        modifier = Modifier.fillMaxSize(),
//        color = backgroundColor
//    ) {
    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .imePadding(),
//            containerColor = Color.Transparent,
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        topBar = {
            TopAppBar(
                windowInsets = TopAppBarDefaults.windowInsets,
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent
                ),
                navigationIcon = {},
                actions = {
                    Box(modifier = Modifier.padding(end = 20.dp)) {
                        AppIconButtonV2Widget(
                            icon = {
                                Icon(
                                    painterResource(id = R.drawable.ic_if_cancel),
                                    modifier = Modifier.size(TdResDimens.dp24),
                                    contentDescription = null,
                                )
                            },
                            onClick = navigateBack
                        )
                    }
                },
                title = {}
            )
        }
    ) { paddingValues ->
        if (uiState.isOtpVerifyActive) {
            StudentSignupOtpVerifyScreen(
                paddingValues = paddingValues,
                snackbarHostState = snackbarHostState,
                editFormState = otpVerifyFormState,
                onClickSubmit = onClickSubmitOtp,
                onClickCancel = onClickCancelOtp,
                onClickResendCode = onClickResendCode
            )
        } else {
            StudentSignupSubScreen(
                uiState = uiState,
                paddingValues = paddingValues,
                snackbarHostState = snackbarHostState,
                editFormState = signupFormState,
                onClickSubmit = onClickSubmitSignup,
                onClickLogin = onClickLogin,
                onClickGoogleLogin = onClickGoogleLogin
            )
        }
    }

}


@Preview()
@Composable
fun StudentSignupScreenPreview() {
    var signupFormState = remember {
        mutableStateOf(StudentSignupFormState())
    }
    var otpVerifyFormState = remember {
        mutableStateOf(AuthOtpVerifyFormState())
    }

    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        StudentSignupScreen(
            StudentSignupUiState(
                isOtpVerifyActive = false
            ),
            snackbarHostState,
            signupFormState,
            otpVerifyFormState
        )
    }
}


@Preview()
@Composable
fun StudentSignup1ScreenPreview2() {
    var signupFormState = remember {
        mutableStateOf(StudentSignupFormState())
    }
    var otpVerifyFormState = remember {
        mutableStateOf(AuthOtpVerifyFormState())
    }

    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = false) {
        StudentSignupScreen(
            StudentSignupUiState(
                isOtpVerifyActive = false
            ),
            snackbarHostState,
            signupFormState,
            otpVerifyFormState
        )
    }
}
