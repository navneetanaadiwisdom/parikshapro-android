package com.parikshapro.library.ui.pages.auth.login

import androidx.activity.compose.LocalActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Image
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.parikshapro.library.R
import com.parikshapro.library.providers.google.GoogleCredentialSignInResult
import com.parikshapro.library.ui.pages.auth.common.AuthTenantOverview
import com.parikshapro.library.ui.pages.auth.login.form.AuthLoginFormState
import com.parikshapro.library.ui.pages.auth.login.form.AuthLoginFormWidget
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.GoogleButtonWidget
import de.palm.composestateevents.EventEffect
import kotlinx.coroutines.launch
import timber.log.Timber


/**
 * Created by Niraj on 12/06/2025
 */

@Composable
fun AuthLoginPage(
    onboarding: Boolean = false,
    viewModel: AuthLoginViewModel = hiltViewModel()
) {
    Timber.d("AuthLoginPage: ")

    Timber.d("AuthLoginPage onboarding: $onboarding")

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
        AuthLoginScreen(
            viewModel.uiState,
            viewModel.loginEditFormState,
            snackbarHostState = snackbarHostState,
            navigateBack = { viewModel.onBackPress() },
            onClickSubmit = {
                viewModel.bSubmit()

//                viewModel.bSubmit()

            },
            onClickSignup = {
                viewModel.navigateToSignup()
            },
            onClickForgotPassword = {
                viewModel.navigateToForgotPassword()

            },
            onSnackbar = {
                viewModel.triggerEventSnackbar(it)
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
fun AuthLoginScreen(
    uiSate: AuthLoginUiState,
    loginEditFormState: MutableState<AuthLoginFormState>,
    snackbarHostState: SnackbarHostState,
    navigateBack: () -> Unit = {},
    onClickForgotPassword:() ->  Unit = {},
    onClickSubmit: () -> Unit = {},
    onClickGoogleLogin: () -> Unit = {},
    onClickSignup: () -> Unit = {},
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
//                    {
//
//
////                    IconButton(
////                        onClick = {
////                            onBackPress()
//////                            navController.navigateUp()
////
////                        },
//////                    modifier = Modifier.fillMaxHeight()
////                    ) {
////                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, "back")
////                    }
//
//                },

                title = {
//                    Text("Top app bar")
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
//            verticalArrangement = Arrangement.sp,
            contentPadding = it,

            verticalArrangement = Arrangement.SpaceBetween,
            state = lazyListState
        ) {

            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = TdResDimens.dp24)

                ) {
                    Text(
                        text = "Login to your account",
                        modifier = Modifier
                            .padding(0.dp),

                        style = TdResTextStyles.h3SemiBold.copy(

                        ),
                    )


                }

            }

            item {
//                Spacer(modifier = Modifier.weight(1f))

                Spacer(modifier = Modifier.height(0.dp))
            }
//            if (!imeVisible) {
//            item {
//                AnimatedVisibility(
//                    visible = !imeVisible,
//                    enter = fadeIn(),
//                    exit = fadeOut()
//                ) {
//                    Image(
//                        painter = painterResource(id = R.drawable.illustration_landing),
//                        contentDescription = "Logo tipo Splash Screen",
//                        contentScale = ContentScale.FillWidth,
//                        modifier = Modifier
//                            .fillMaxWidth()
////                    .scale(scale = scaleAnimation.value),
//                    )
//                }
//            }

//            }

            if (uiSate.tenant != null) {
                item {
                    AuthTenantOverview(
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
                        tenant = uiSate.tenant,

                        )

                }
            }

            item {

                GoogleButtonWidget(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
                    onSubmit = {
                        onClickGoogleLogin()
                    }
                )


            }

            item {

                Column(
                    modifier = Modifier

                        .fillMaxWidth()
                        .padding(start = TdResDimens.dp24, end = TdResDimens.dp24),
                    verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)
//        horizontalAlignment =
                ) {
                    AuthLoginFormWidget(
                        loginEditFormState,

                        modifier = Modifier,
                    )


                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = TdResDimens.dp8),
                        horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp8, Alignment.End),
                        verticalAlignment = Alignment.CenterVertically
                    ) {


                        TextButton(
                            colors = ButtonDefaults.textButtonColors(

//                            containerColor = MaterialTheme.colorScheme.primary,
//                            contentColor = Color.White.copy(alpha = 0.9f),

                                contentColor = MaterialTheme.colorScheme.error,
                                disabledContentColor = Color.White.copy(alpha = 0.48f),
//                            disabledContainerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.26f)
                            ),
                            contentPadding = PaddingValues(0.dp),

                            modifier = Modifier
                                .height(TdResDimens.dp28),

                            shape = RoundedCornerShape(TdResDimens.dp20),

                            onClick = {
                                onClickForgotPassword()
                            }) {
                            Text(
                                modifier = Modifier.padding(bottom = 0.dp),
//                            color = Color.White.copy(alpha = 0.9f),
                                text = "Forgot Password?",
//                text = "Ds",
                                textAlign = TextAlign.Center,
                                style = TdResTextStyles.buttonSmall,
                            )
                        }


                    }
                }

            }

            item {



            }

            item {
                Row(
                    modifier = Modifier
                        .padding(top = 16.dp)
                        .fillMaxWidth()
                        .padding(horizontal = TdResDimens.dp24),
                    horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp8, Alignment.End),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Button(
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary,
                            contentColor = Color.White.copy(alpha = 0.9f),
                            disabledContentColor = Color.White.copy(alpha = 0.48f),
                            disabledContainerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.26f)
                        ),
                        modifier = Modifier
                            .height(TdResDimens.dp48)
                            .defaultMinSize(minWidth = TdResDimens.dp132),
                        shape = RoundedCornerShape(TdResDimens.dp20),
                        enabled = loginEditFormState.value.isEnabled,
                        onClick = {
                            onClickSubmit()
                        }) {
                        Text(
                            modifier = Modifier.padding(bottom = 0.dp),
                            text = "Submit",
                            textAlign = TextAlign.Center,
                            style = TdResTextStyles.button,
                        )
                    }


//                    Button(
//                        colors = ButtonDefaults.buttonColors(
//
//                            containerColor = MaterialTheme.colorScheme.primary,
//                            contentColor = Color.White.copy(alpha = 0.9f),
//                            disabledContentColor = Color.White.copy(alpha = 0.48f),
//                            disabledContainerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.26f)
//                        ),
//
//                        modifier = Modifier
//                            .height(TdResDimens.dp48)
//                            .defaultMinSize(minWidth = TdResDimens.dp132),
//
//                        shape = RoundedCornerShape(TdResDimens.dp20),
//                        enabled = loginEditFormState.value.isEnabled,
//
//                        onClick = {
//                            //loginEditFormState
//
//                            onClickSubmit()
//                        }) {
//                        Text(
//                            modifier = Modifier.padding(bottom = 0.dp),
////                            color = Color.White.copy(alpha = 0.9f),
//                            text = "Submit",
////                text = "Ds",
//                            textAlign = TextAlign.Center,
//                            style = TdResTextStyles.button,
//                        )
//                    }


                }


            }


            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentWidth(Alignment.CenterHorizontally)
                        .padding(horizontal = TdResDimens.dp24),
                    horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp8, Alignment.CenterHorizontally),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "Don't have account?",
                        style = TdResTextStyles.h6.copy(
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.64f)
                        )
                    )


                    TextButton(
                        colors = ButtonDefaults.textButtonColors(
                            contentColor = MaterialTheme.colorScheme.primary,
                            disabledContentColor = Color.White.copy(alpha = 0.48f),
                        ),

                        modifier = Modifier
                            .height(TdResDimens.dp28),

                        contentPadding = PaddingValues(0.dp),

                        shape = RoundedCornerShape(TdResDimens.dp20),

                        onClick = {

                            onClickSignup()

                        }) {
                        Text(
                            modifier = Modifier.padding(bottom = 0.dp),
//                            color = Color.White.copy(alpha = 0.9f),
                            text = "Signup",
//                text = "Ds",
                            textAlign = TextAlign.Center,
                            style = TdResTextStyles.buttonSmall,
                        )
                    }


                }


            }

            item {
                Spacer(modifier = Modifier.height(0.dp))
            }
        }

    }

}

@Preview()
@Composable
fun AuthLoginScreenPreview() {
    var formState = remember {
        mutableStateOf(AuthLoginFormState())
    }

    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        AuthLoginScreen(AuthLoginUiState(), formState, snackbarHostState)
    }
}