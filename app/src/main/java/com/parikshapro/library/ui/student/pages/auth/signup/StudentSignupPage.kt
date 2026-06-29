package com.parikshapro.library.ui.student.pages.auth.signup

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.R
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.GoogleButtonWidget
import com.parikshapro.library.ui.student.pages.auth.signup.forms.StudentSignupFormWidget
import com.parikshapro.library.ui.widgets.v2.buttons.AppIconButtonV2Widget

/**
 * Created by Niraj on 20-06-2026
 */
@Composable
fun StudentSignupPage(
    onSignupClick: (StudentSignupFormState) -> Unit = {},
    onGoogleSignupClick: () -> Unit = {},
    onLoginClick: () -> Unit = {}
) {

    val snackbarHostState = remember { SnackbarHostState() }

    StudentSignupScreen(snackbarHostState)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudentSignupScreen(

    snackbarHostState: SnackbarHostState,
    navigateBack: () -> Unit = {},
    onSignupClick: (StudentSignupFormState) -> Unit = {},
    onGoogleSignupClick: () -> Unit = {},
    onLoginClick: () -> Unit = {}
) {


    val formState = remember { mutableStateOf(StudentSignupFormState()) }
    val isDarkTheme = isSystemInDarkTheme()
    val backgroundColor = if (isDarkTheme) Color(0xFF26252D) else Color(0xFFE5E1E7)
    val contentColor = if (isDarkTheme) Color.White else TdResColors.ParikshaProPurple10
    val subContentColor =
        if (isDarkTheme) Color.White.copy(alpha = 0.7f) else TdResColors.ParikshaProPurple10.copy(
            alpha = 0.6f
        )
    val lazyListState = rememberLazyListState()
    val firstVisibleItemIndex = remember {
        lazyListState.firstVisibleItemIndex
    }

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .imePadding(),
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        topBar = {
            TopAppBar(
                windowInsets = WindowInsets(right = 20.dp),

//                modifier = Modifier.padding(horizontal = 16.dp),
                colors = if (firstVisibleItemIndex > 0) TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.1f), //Add your own color here, just to clarify.
                ) else TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent //Add your own color here, just to clarify.
                ),
//                colors =  TopAppBarDefaults.topAppBarColors(
//                    containerColor = Color.Red //Add your own color here, just to clarify.
//                ),

                navigationIcon = {
//                    IconButton(onClick = navigateBack) {
//                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null)
//                    }
                },
                actions = {
                    AppIconButtonV2Widget(
                        icon = {
                            Icon(
                                painterResource(id = R.drawable.ic_if_cancel),
                                modifier = Modifier.size(TdResDimens.dp24),
                                contentDescription = null,
                            )
                        }
                    )
                },


                title = {
//                    Text("Top app bar")
                }
            )
        }
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = it,
//            contentPadding = PaddingValues(horizontal = TdResDimens.dp24, vertical = TdResDimens.dp48),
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
                        text = "Create Account",
                        style = TdResTextStyles.h1Bold,
                        color = contentColor,
                        textAlign = TextAlign.Center
                    )

                    Text(
                        text = "Join us and start your study journey",
                        style = TdResTextStyles.p1,
                        color = subContentColor,
                        textAlign = TextAlign.Center
                    )
                }
            }

            item {
//                Spacer(modifier = Modifier.weight(1f))

                Spacer(modifier = Modifier.height(0.dp))
            }
            item {
                GoogleButtonWidget(
                    modifier = Modifier.fillMaxWidth()
                        .padding(horizontal = TdResDimens.dp24),
                    submitLabel = "Sign up with Google",
                    onSubmit = onGoogleSignupClick
                )
            }

            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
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

                Column(
                    modifier = Modifier

                        .fillMaxWidth()
                        .padding(start = TdResDimens.dp24, end = TdResDimens.dp24),
                    verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)
//        horizontalAlignment =
                ) {
                    StudentSignupFormWidget(
                        formState = formState,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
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
                            containerColor = TdResColors.ParikshaProPurple,
                            contentColor = Color.White.copy(alpha = 0.9f),
                            disabledContentColor = Color.White.copy(alpha = 0.48f),
                            disabledContainerColor = TdResColors.ParikshaProPurple.copy(alpha = 0.26f)
                        ),
                        modifier = Modifier
                            .height(TdResDimens.dp48)
                            .defaultMinSize(minWidth = TdResDimens.dp132),
                        shape = RoundedCornerShape(TdResDimens.dp20),
                        enabled = formState.value.isEnabled,
                        onClick = { onSignupClick(formState.value) }
                    ) {
                        Text(
                            text = "Create Account",
                            style = TdResTextStyles.button,
                        )
                    }
                }
            }

            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentWidth(Alignment.CenterHorizontally),
                    horizontalArrangement = Arrangement.spacedBy(
                        TdResDimens.dp8,
                        Alignment.CenterHorizontally
                    ),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Already have an account?",
                        style = TdResTextStyles.h6.copy(color = subContentColor)
                    )

                    TextButton(
                        onClick = onLoginClick,
                        contentPadding = PaddingValues(0.dp),
                        modifier = Modifier.height(TdResDimens.dp28)
                    ) {
                        Text(
                            text = "Login",
                            style = TdResTextStyles.buttonSmall.copy(
                                color = TdResColors.ParikshaProPurple,
                                fontWeight = FontWeight.Bold
                            )
                        )
                    }
                }
            }
        }
    }

}


@Preview(showBackground = true)
@Composable
fun StudentSignupPagePreview() {
    ParikshaProLibraryTheme {
        StudentSignupPage()
    }
}
