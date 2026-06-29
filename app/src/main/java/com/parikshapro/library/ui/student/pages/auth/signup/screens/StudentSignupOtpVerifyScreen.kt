package com.parikshapro.library.ui.student.pages.auth.signup.screens

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.ui.owner.pages.auth.common.forms.AuthOtpVerifyFormState
import com.parikshapro.library.ui.owner.pages.auth.common.forms.AuthOtpVerifyFormWidget
import com.parikshapro.library.ui.owner.pages.auth.signup.screens.AuthSignupOtpVerifyScreen
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.SubmitButtonWidget

/**
 * Created by Niraj on 20-06-2026
 */
@Composable
fun StudentSignupOtpVerifyScreen(
    paddingValues: PaddingValues = PaddingValues(),
    editFormState: MutableState<AuthOtpVerifyFormState>,
    snackbarHostState: SnackbarHostState,
    onClickSubmit: () -> Unit = {},
    onClickCancel: () -> Unit = {},
    onClickResendCode: () -> Unit = {}
) {
    val isDarkTheme = isSystemInDarkTheme()
    val contentColor = if (isDarkTheme) Color.White else TdResColors.ParikshaProPurple10
    val subContentColor = if (isDarkTheme) Color.White.copy(alpha = 0.7f) else TdResColors.ParikshaProPurple10.copy(alpha = 0.6f)
    val lazyListState = rememberLazyListState()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .consumeWindowInsets(paddingValues),
        contentPadding = paddingValues,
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
                    text = "Verify your account",
                    style = TdResTextStyles.h3SemiBold,
                    color = contentColor
                )
            }
        }

        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = TdResDimens.dp24),
                verticalArrangement = Arrangement.spacedBy(TdResDimens.dp20)
            ) {
                AuthOtpVerifyFormWidget(
                    editFormState = editFormState,
                    modifier = Modifier.fillMaxWidth(),
                    onSubmitVerify = onClickSubmit
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp8, Alignment.End),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Didn't receive code?",
                        style = TdResTextStyles.h6.copy(color = subContentColor)
                    )

                    TextButton(
                        onClick = onClickResendCode,
                        colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error),
                        contentPadding = PaddingValues(0.dp),
                        modifier = Modifier.height(TdResDimens.dp28),
                        shape = RoundedCornerShape(TdResDimens.dp20)
                    ) {
                        Text(
                            text = "Resend Now",
                            style = TdResTextStyles.buttonSmall,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }

        item {
            SubmitButtonWidget(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp)
                    .padding(horizontal = 20.dp),
                isSubmitEnabled = editFormState.value.isEnabled,
                onSubmit = onClickSubmit,
                onCancel = onClickCancel
            )
        }

        item {
            Spacer(modifier = Modifier.height(0.dp))
        }
    }
}



@Preview()
@Composable
fun AuthSignupOtpVerifyScreenPreview() {
    var formState = remember {
        mutableStateOf(AuthOtpVerifyFormState())
    }

    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        StudentSignupOtpVerifyScreen(
            paddingValues = PaddingValues(),
            formState, snackbarHostState
        )
    }
}