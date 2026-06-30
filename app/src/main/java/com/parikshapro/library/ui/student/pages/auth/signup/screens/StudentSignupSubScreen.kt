package com.parikshapro.library.ui.student.pages.auth.signup.screens

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.student.pages.auth.signup.forms.StudentSignupFormState
import com.parikshapro.library.ui.student.pages.auth.signup.StudentSignupUiState
import com.parikshapro.library.ui.student.pages.auth.signup.forms.StudentSignupFormWidget
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.GoogleButtonWidget

/**
 * Created by Niraj on 20-06-2026
 */
@Composable
fun StudentSignupSubScreen(
    uiState: StudentSignupUiState,
    paddingValues: PaddingValues = PaddingValues(),
    editFormState: MutableState<StudentSignupFormState>,
    snackbarHostState: SnackbarHostState,
    onClickSubmit: () -> Unit = {},
    onClickLogin: () -> Unit = {},
    onClickGoogleLogin: () -> Unit = {}
) {
    val isDarkTheme = isSystemInDarkTheme()
//    val contentColor = if (isDarkTheme) Color.White else TdResColors.ParikshaProPurple10
    val subContentColor =
        if (isDarkTheme) Color.White.copy(alpha = 0.7f) else TdResColors.ParikshaProPurple10.copy(
            alpha = 0.6f
        )
    val lazyListState = rememberLazyListState()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .consumeWindowInsets(paddingValues),
        contentPadding = paddingValues,
        verticalArrangement = Arrangement.spacedBy(TdResDimens.dp24),
        state = lazyListState
    ) {
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = TdResDimens.dp20)
                    .padding(horizontal = TdResDimens.dp24),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Create Account",
                    style = TdResTextStyles.h1Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center
                )

                Text(
                    text = "Join us and start your study journey",
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.75f),
                    style = TdResTextStyles.p1,
                    textAlign = TextAlign.Center
                )
            }
        }

        item {
            GoogleButtonWidget(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = TdResDimens.dp24),
                submitLabel = "Sign up with Google",
                onSubmit = onClickGoogleLogin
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
                    color =  MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f)
                )
                Text(
                    text = " OR ",
                    style = TdResTextStyles.caption,
 color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.56f),
                    modifier = Modifier.padding(horizontal = TdResDimens.dp8)
                )
                HorizontalDivider(
                    modifier = Modifier.weight(1f),
                    color =  MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f)
                )
            }
        }

        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = TdResDimens.dp24),
                verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)
            ) {
                StudentSignupFormWidget(
                    formState = editFormState,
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
                    enabled = editFormState.value.isEnabled,
                    onClick = onClickSubmit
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
                    .wrapContentWidth(Alignment.CenterHorizontally)
                    .padding(horizontal = TdResDimens.dp24),
                horizontalArrangement = Arrangement.spacedBy(
                    TdResDimens.dp8,
                    Alignment.CenterHorizontally
                ),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Already have an account?",
                    style = TdResTextStyles.h6.copy(
                        color = MaterialTheme.colorScheme.onSurface.copy(
                            alpha = 0.75f
                        ),
                    )
                )

                TextButton(
                    onClick = onClickLogin,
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

        item {
            Spacer(modifier = Modifier.height(0.dp))
        }
    }
}

@Preview()
@Composable
fun StudentSignupSubScreenPreview() {
    var formState = remember {
        mutableStateOf(StudentSignupFormState())
    }

    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        StudentSignupSubScreen(
            StudentSignupUiState(),
            paddingValues = PaddingValues(),
            formState,
            snackbarHostState
        )
    }
}
