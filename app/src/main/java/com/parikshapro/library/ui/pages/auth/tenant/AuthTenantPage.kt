package com.parikshapro.library.ui.pages.auth.tenant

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
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.ime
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.parikshapro.library.R
import com.parikshapro.library.ui.pages.auth.tenant.form.AuthTenantFormState
import com.parikshapro.library.ui.pages.auth.tenant.form.AuthTenantFormWidget
import com.parikshapro.library.ui.resources.themes.TdThemeBase
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResStyles
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.utilities.keyboard.rememberImeVisible
import de.palm.composestateevents.EventEffect
import timber.log.Timber


/**
 * Created by Niraj on 10/06/2025
 */

@Composable
fun AuthTenantPage(
    onboarding: Boolean = false,
    viewModel: AuthTenantViewModel = hiltViewModel()
) {
    Timber.d("AuthTenantPage: ")

    Timber.d("AuthTenantPage onboarding: $onboarding")

    Timber.d("AuthTenantPage 2:  && ${viewModel.uiState.isOnboarding}")
    val snackbarHostState = remember { SnackbarHostState() }

//    val imeVisible = rememberImeVisible()

    LaunchedEffect(Unit) {
//        viewModel.isOnboarding(onboarding)
    }
    EventEffect(
        event = viewModel.uiState.eventSnackbar,
        onConsumed = viewModel::onConsumedEventSnackbar
    ) {
        snackbarHostState.showSnackbar(it)
    }


    Box {
        AuthTenantScreen(
            viewModel.uiState,
            viewModel.authTenantFormState,
            snackbarHostState = snackbarHostState,
            onBackPress = { viewModel.onBackPress() },
            onClickSubmit = {
                viewModel.bSubmit(it)


            },
            onSnackbar = {
//                viewModel.triggerEventSnackbar(it)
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
fun AuthTenantScreen(
    uiSate: AuthTenantUiState,
    profileEditFormState: MutableState<AuthTenantFormState>,
    snackbarHostState: SnackbarHostState,
    onBackPress: () -> Unit = {},

    onClickSubmit: (isForCreate: Boolean) -> Unit = {},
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
        modifier = Modifier,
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
                navigationIcon = { },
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

                .consumeWindowInsets(it)
                .imePadding()
                .fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween,
            contentPadding = it,
            state = lazyListState
        ) {

            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = TdResDimens.dp24)

                ) {
                    Text(
                        text = "Pariksha Pro",
                        modifier = Modifier
                            .padding(0.dp),

                        style = TdResTextStyles.h1Bold.copy(
                            brush = Brush.linearGradient(
                                Pair(0f, MaterialTheme.colorScheme.tertiary.copy(alpha = 1f)),
//                                Pair(0.6f, MaterialTheme.colorScheme.primary.copy(alpha = 1f)),
                                Pair(1f, MaterialTheme.colorScheme.primary.copy(alpha = 1f)),
//                                start = Offset(0f,0f),
//                                end = Offset(300f, 300f),
                            )
                        ),
                    )
                    Text(
                        text = "Library",
                        modifier = Modifier
                            .padding(0.dp),
                        style = TdResTextStyles.h1.copy(
                            brush = Brush.linearGradient(
                                Pair(0f, MaterialTheme.colorScheme.tertiary.copy(alpha = 1f)),
                                Pair(1f, MaterialTheme.colorScheme.primary.copy(alpha = 1f))
                            )
                        ),
                    )

                    Text(
                        text = "Manage your library seats.",
                        modifier = Modifier
                            .padding(0.dp),
                        style = TdResTextStyles.h4.copy(
                            color = MaterialTheme.colorScheme.onSurface,
                        ),
                    )


                }

            }

            item {
//                Spacer(modifier = Modifier.weight(1f))

                Spacer(modifier = Modifier.height(0.dp))
            }
//            if (!imeVisible) {
            item {
                AnimatedVisibility(
                    visible = !imeVisible,
                    enter = fadeIn(),
                    exit = fadeOut()
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.illustration_landing),
                        contentDescription = "Logo tipo Splash Screen",
                        contentScale = ContentScale.FillWidth,
                        modifier = Modifier
                            .fillMaxWidth()
//                    .scale(scale = scaleAnimation.value),
                    )
                }
            }

//            }


            item {
                AuthTenantFormWidget(
                    profileEditFormState,
                )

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

                            containerColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f),
                            contentColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.9f),
                            disabledContentColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.48f),
                            disabledContainerColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.06f)
                        ),

                        modifier = Modifier
                            .height(TdResDimens.dp48)
                            .defaultMinSize(minWidth = TdResDimens.dp132),

                        shape = RoundedCornerShape(TdResDimens.dp20),
                        enabled = profileEditFormState.value.isEnabled,

                        onClick = {
                            //profileEditFormState

                            onClickSubmit(true)
//                            onClickSubmit()
                        }) {
                        Text(
                            modifier = Modifier.padding(bottom = 0.dp),
                            text = "Create",
                            textAlign = TextAlign.Center,
                            style = TdResTextStyles.button,
                        )
                    }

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
                        enabled = profileEditFormState.value.isEnabled,

                        onClick = {
                            //profileEditFormState

                            onClickSubmit(false)
                        }) {
                        Text(
                            modifier = Modifier.padding(bottom = 0.dp),
//                            color = Color.White.copy(alpha = 0.9f),
                            text = "Continue",
//                text = "Ds",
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
fun ProfileEditPreview() {
    var formState = remember {
        mutableStateOf(AuthTenantFormState())
    }

    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        AuthTenantScreen(AuthTenantUiState(), formState, snackbarHostState)
    }
}