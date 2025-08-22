package com.parikshapro.library.ui.pages.auth.password.change

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.parikshapro.library.ui.pages.auth.common.AuthTenantOverview
import com.parikshapro.library.ui.pages.auth.common.forms.AuthOtpVerifyFormState
import com.parikshapro.library.ui.pages.auth.password.change.form.AuthChangePasswordFormState
import com.parikshapro.library.ui.pages.auth.password.change.form.AuthChangePasswordFormWidget
import com.parikshapro.library.ui.pages.auth.signup.AuthSignupViewModel
import com.parikshapro.library.ui.pages.auth.signup.form.AuthSignupFormWidget
import com.parikshapro.library.ui.pages.auth.signup.screens.AuthSignupOtpVerifyScreen
import com.parikshapro.library.ui.pages.auth.signup.screens.AuthSignupSubScreen
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import de.palm.composestateevents.EventEffect
import timber.log.Timber


/**
 * Created by Niraj on 22-08-2025
 */

@Composable
fun AuthChangePasswordPage(
    onboarding: Boolean = false,
    viewModel: AuthChangePasswordViewModel = hiltViewModel()
) {
    Timber.d("AuthSignupPage: ")

    Timber.d("AuthSignupPage onboarding: $onboarding")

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
        AuthChangePasswordScreen(
            viewModel.uiState,
            snackbarHostState = snackbarHostState,
            viewModel.changePasswordFormState,
            navigateBack = { viewModel.onBackPress() },
            onClickSubmit = {
                viewModel.bSubmit()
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
fun AuthChangePasswordScreen(
    uiSate: AuthChangePasswordUiState,
    snackbarHostState: SnackbarHostState,
    formState: MutableState<AuthChangePasswordFormState>,

    navigateBack: () -> Unit = {},

    onClickSubmit: () -> Unit = {},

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
                        .padding(horizontal = TdResDimens.dp24, vertical = 24.dp)

                ) {
                    Text(
                        text = "Change Password ",
                        modifier = Modifier
                            .padding(0.dp),

                        style = TdResTextStyles.h3SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )


                }

            }

            item {
//                Spacer(modifier = Modifier.weight(1f))

                Spacer(modifier = Modifier.height(0.dp))
            }



            item {

                Column(
                    modifier = Modifier

                        .fillMaxWidth()
                        .padding(start = TdResDimens.dp24, end = TdResDimens.dp24),
                    verticalArrangement = Arrangement.spacedBy(TdResDimens.dp20)
//        horizontalAlignment =
                ) {
                    AuthChangePasswordFormWidget(
                        formState,

                        modifier = Modifier,
                    )


                }

            }



            item {
                Row(
                    modifier = Modifier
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
                        enabled = formState.value.isEnabled,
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
fun AuthChangePasswordScreenPreview() {
    var signupFormState = remember {
        mutableStateOf(AuthChangePasswordFormState())
    }

    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        AuthChangePasswordScreen(
            AuthChangePasswordUiState(),
            snackbarHostState,
            signupFormState,
        )
    }
}