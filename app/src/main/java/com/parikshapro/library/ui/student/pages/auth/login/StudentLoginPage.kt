package com.parikshapro.library.ui.student.pages.auth.login

import androidx.activity.compose.LocalActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.parikshapro.library.R
import com.parikshapro.library.providers.google.GoogleCredentialSignInResult
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.GoogleButtonWidget
import com.parikshapro.library.ui.student.pages.auth.login.forms.StudentLoginFormState
import com.parikshapro.library.ui.student.pages.auth.login.forms.StudentLoginFormWidget
import com.parikshapro.library.ui.widgets.v2.buttons.AppIconButtonV2Widget
import de.palm.composestateevents.EventEffect
import kotlinx.coroutines.launch
import timber.log.Timber

/**
 * Created by Niraj on 20-06-2026
 */
@Composable
fun StudentLoginPage(
    viewModel: StudentLoginViewModel = hiltViewModel()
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
        StudentLoginScreen(
            uiState = viewModel.uiState,
            formState = viewModel.loginEditFormState.value,
            onFormStateChange = { viewModel.loginEditFormState.value = it },
            onSubmitClick = { viewModel.bSubmit() },
            onGoogleLoginClick = {
                scope.launch {
                    try {
                        if (activity != null) {
                            when (val result = viewModel.launchCredentialManager(activity)) {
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
            },
            navigateBack = { viewModel.onBackPress() },
            onForgotPasswordClick = { viewModel.navigateToForgotPassword() },
            onSignupClick = { viewModel.navigateToSignup() },
            snackbarHostState = snackbarHostState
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
fun StudentLoginScreen(
    uiState: StudentLoginUiState,
    formState: StudentLoginFormState,
    onFormStateChange: (StudentLoginFormState) -> Unit,
    onSubmitClick: () -> Unit = {},
    onGoogleLoginClick: () -> Unit = {},
    onForgotPasswordClick: () -> Unit = {},
    onSignupClick: () -> Unit = {},
    navigateBack: () -> Unit = {},
    snackbarHostState: SnackbarHostState

) {
    val isDarkTheme = isSystemInDarkTheme()
    val backgroundColor = if (isDarkTheme) Color(0xFF26252D) else Color(0xFFE5E1E7)
    val contentColor = if (isDarkTheme) Color.White else TdResColors.ParikshaProPurple10
    val subContentColor =
        if (isDarkTheme) Color.White.copy(alpha = 0.7f) else TdResColors.ParikshaProPurple10.copy(
            alpha = 0.6f
        )
    val lazyListState = rememberLazyListState()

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
        LazyColumn(
            modifier = Modifier.fillMaxSize()
                .consumeWindowInsets(paddingValues),
            contentPadding = paddingValues,
            verticalArrangement = Arrangement.spacedBy(TdResDimens.dp24),
            state = lazyListState
        ) {
            item {
                Column(
                    modifier = Modifier.fillMaxWidth()
                        .padding(top = TdResDimens.dp20)
                        .padding(horizontal = TdResDimens.dp24),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Login to your account",
                        style = TdResTextStyles.h1Bold,
                        color = contentColor,
                        textAlign = TextAlign.Center
                    )

                    Text(
                        text = "Enter your details to access your study space",
                        style = TdResTextStyles.p1,
                        color = subContentColor,
                        textAlign = TextAlign.Center
                    )
                }
            }

            item {
                GoogleButtonWidget(
                    modifier = Modifier.fillMaxWidth()
                        .padding(horizontal = TdResDimens.dp24),
                    submitLabel = "Login with Google",
                    onSubmit = onGoogleLoginClick
                )
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth()
                        .padding(horizontal = TdResDimens.dp24),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    HorizontalDivider(
                        modifier = Modifier.weight(1f),
                        color = subContentColor.copy(alpha = 0.2f)
                    )
                    Text(
                        text = " OR ",
                        style = TdResTextStyles.caption,
                        color = subContentColor,
                        modifier = Modifier.padding(horizontal = TdResDimens.dp8)
                    )
                    HorizontalDivider(
                        modifier = Modifier.weight(1f),
                        color = subContentColor.copy(alpha = 0.2f)
                    )
                }
            }

            item {
                val formStateMutable = remember(formState) { mutableStateOf(formState) }
                StudentLoginFormWidget(
                    formState = formStateMutable,
                    modifier = Modifier.fillMaxWidth()
                        .padding(horizontal = TdResDimens.dp24)
                )
                // Sync back if changed internally (though widget should ideally take callbacks)
                if (formStateMutable.value != formState) {
                    onFormStateChange(formStateMutable.value)
                }
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth()
                        .padding(horizontal = TdResDimens.dp24),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(
                        onClick = onForgotPasswordClick,
                        contentPadding = PaddingValues(0.dp),
                        modifier = Modifier.height(TdResDimens.dp28)
                    ) {
                        Text(
                            text = "Forgot Password?",
                            style = TdResTextStyles.buttonSmall.copy(
                                color = MaterialTheme.colorScheme.error
                            )
                        )
                    }
                }
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth()
                        .padding(horizontal = TdResDimens.dp24),
                    horizontalArrangement = Arrangement.End
                ) {
                    Button(
                        colors = ButtonDefaults.buttonColors(
                            containerColor = TdResColors.ParikshaProPurple,
                            contentColor = Color.White.copy(alpha = 0.9f),
                            disabledContentColor = Color.White.copy(alpha = 0.48f),
                            disabledContainerColor = TdResColors.ParikshaProPurple.copy(alpha = 0.26f)
                        ),
                        modifier = Modifier
                            .height(TdResDimens.dp48)
                            .defaultMinSize(minWidth = TdResDimens.dp132),
                        shape = RoundedCornerShape(TdResDimens.dp20),
                        enabled = formState.isEnabled,
                        onClick = onSubmitClick
                    ) {
                        Text(
                            text = "Submit",
                            style = TdResTextStyles.button,
                        )
                    }
                }
            }

            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentWidth(Alignment.CenterHorizontally)
                        .padding(horizontal = TdResDimens.dp24),
                    horizontalArrangement = Arrangement.spacedBy(
                        TdResDimens.dp8,
                        Alignment.CenterHorizontally
                    ),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Don't have an account?",
                        style = TdResTextStyles.h6.copy(color = subContentColor)
                    )

                    TextButton(
                        onClick = onSignupClick,
                        contentPadding = PaddingValues(0.dp),
                        modifier = Modifier.height(TdResDimens.dp28)
                    ) {
                        Text(
                            text = "Signup",
                            style = TdResTextStyles.buttonSmall.copy(
                                color = TdResColors.ParikshaProPurple,
                                fontWeight = FontWeight.Bold
                            )
                        )
                    }
                }
            }
        }

//        SnackbarHost(
//            hostState = snackbarHostState,
//            modifier = Modifier.align(Alignment.BottomCenter)
//        )

    }
}

@Preview(showBackground = true)
@Composable
fun StudentLoginPagePreview() {
    ParikshaProLibraryTheme {
        StudentLoginScreen(
            uiState = StudentLoginUiState(),
            formState = StudentLoginFormState(),
            onFormStateChange = {},
            snackbarHostState = remember { SnackbarHostState() }
        )
    }
}
