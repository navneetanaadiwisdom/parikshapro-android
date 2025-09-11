package com.parikshapro.library.ui.pages.auth.signup

import androidx.activity.compose.LocalActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.isImeVisible
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.parikshapro.library.providers.google.GoogleCredentialSignInResult
import com.parikshapro.library.ui.pages.auth.common.AuthTenantOverview
import com.parikshapro.library.ui.pages.auth.common.forms.AuthOtpVerifyFormState
import com.parikshapro.library.ui.pages.auth.signup.form.AuthSignupFormState
import com.parikshapro.library.ui.pages.auth.signup.form.AuthSignupFormWidget
import com.parikshapro.library.ui.pages.auth.signup.screens.AuthSignupOtpVerifyScreen
import com.parikshapro.library.ui.pages.auth.signup.screens.AuthSignupSubScreen
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import de.palm.composestateevents.EventEffect
import kotlinx.coroutines.launch
import timber.log.Timber


/**
 * Created by Niraj on 06-08-2025
 */
@Composable
fun AuthSignupPage(
    onboarding: Boolean = false,
    viewModel: AuthSignupViewModel = hiltViewModel()
) {
    Timber.d("AuthSignupPage: ")

    Timber.d("AuthSignupPage onboarding: $onboarding")

    val snackbarHostState = remember { SnackbarHostState() }

//    val imeVisible = rememberImeVisible()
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
        AuthSignupScreen(
            viewModel.uiState,
            snackbarHostState = snackbarHostState,
            viewModel.signupEditFormState,
            otpVerifyFormState = viewModel.otpVerifyFormState,
            navigateBack = { viewModel.onBackPress() },
            onClickSubmitSignup = {
                viewModel.bSubmitSignup()
            },
            onClickCancelOtp ={
                viewModel.bCancelOtp()
            },
            onClickSubmitOtp = {
                viewModel.bSubmitOtp()
            },
            onClickLogin = {
                viewModel.navigateToLogin()
            },
            onClickResendCode = {
                viewModel.bResendCode()
            },
            onClickGoogleLogin = {
                scope.launch {
                    try {
                        // call the viewModel suspend function with the Activity context

                        if(activity!=null){
                            var result =viewModel.launchCredentialManager(activity)

                            if(result is GoogleCredentialSignInResult.Error){
                                launcher.launch(viewModel.getGoogleSignInIntent())
                            }else if(result is GoogleCredentialSignInResult.Success){
                                viewModel.loginWithGoogleIdToken(result.idToken)
                            }

                        }


//                    activity?.let { viewModel.onClickGoogleLogin(it) }
                    } catch (e: Exception) {
                        // handle exceptions (show UI feedback if needed)
                        Timber.e(e, "Error launching credential manager")
                    }
                }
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
fun AuthSignupScreen(
    uiSate: AuthSignupUiState,
    snackbarHostState: SnackbarHostState,
    signupFormState: MutableState<AuthSignupFormState>,

    otpVerifyFormState: MutableState<AuthOtpVerifyFormState>,

    navigateBack: () -> Unit = {},
    onClickSubmitSignup: () -> Unit = {},
    onClickSubmitOtp: () -> Unit = {},

    onClickCancelOtp: () -> Unit = {},

    onClickLogin: () -> Unit = {},

    onClickGoogleLogin: () -> Unit = {},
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

        if (uiSate.isOtpVerifyActive) {
            AuthSignupOtpVerifyScreen(

                paddingValues = it,
                editFormState = otpVerifyFormState,
                snackbarHostState = snackbarHostState,
                onBackPress = {},
                onClickResendCode = {
                    onClickResendCode()
                },
                onClickSubmit = {onClickSubmitOtp()},
                onClickCancel = {onClickCancelOtp()},
                onSnackbar = {}
            )
        } else {
            AuthSignupSubScreen(
                uiSate = uiSate,
                paddingValues = it,
                editFormState = signupFormState,
                snackbarHostState = snackbarHostState,
                onBackPress = {},

                onClickSubmit = {onClickSubmitSignup()},
                onClickLogin = {onClickLogin()},
                onClickGoogleLogin = {onClickGoogleLogin()},
                onSnackbar = {}
            )
        }


    }

}

@Preview()
@Composable
fun AuthSignupScreenPreview() {
    var signupFormState = remember {
        mutableStateOf(AuthSignupFormState())
    }
    var otpVerifyFormState = remember {
        mutableStateOf(AuthOtpVerifyFormState())
    }

    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        AuthSignupScreen(
            AuthSignupUiState(
                isOtpVerifyActive = false
            ),
            snackbarHostState,
            signupFormState,
            otpVerifyFormState
        )
    }
}