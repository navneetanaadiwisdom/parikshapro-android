package com.parikshapro.library.ui.pages.auth.signup.screens

import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.pager.PagerSnapDistance
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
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
import com.parikshapro.library.ui.pages.auth.common.AuthTenantOverview
import com.parikshapro.library.ui.pages.auth.common.forms.AuthOtpVerifyFormState
import com.parikshapro.library.ui.pages.auth.common.forms.AuthOtpVerifyFormWidget
import com.parikshapro.library.ui.pages.auth.signup.AuthSignupUiState
import com.parikshapro.library.ui.pages.auth.signup.form.AuthSignupFormState
import com.parikshapro.library.ui.pages.auth.signup.form.AuthSignupFormWidget
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.SubmitButtonWidget


/**
 * Created by Niraj on 06-08-2025
 */

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun AuthSignupOtpVerifyScreen(
    paddingValues: PaddingValues =  PaddingValues(),
    editFormState: MutableState<AuthOtpVerifyFormState>,
    snackbarHostState: SnackbarHostState,
    onBackPress: () -> Unit = {},

    onClickSubmit: () -> Unit = {},
    onClickCancel: () -> Unit = {},
    onClickLogin: () -> Unit = {},
    onSnackbar: (message: String) -> Unit = {}
) {
    val lazyListState = rememberLazyListState()




        LazyColumn(

            modifier = Modifier
                .fillMaxSize()

                .consumeWindowInsets(paddingValues)
            ,
//            verticalArrangement = Arrangement.sp,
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
                        text = "Verify you account",
                        modifier = Modifier
                            .padding(0.dp),

                        style = TdResTextStyles.h3SemiBold.copy(

                        ),
                        color = MaterialTheme.colorScheme.onSurface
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



            item {

                Column(
                    modifier = Modifier

                        .fillMaxWidth()
                        .padding(start = TdResDimens.dp24, end = TdResDimens.dp24),
                    verticalArrangement = Arrangement.spacedBy(TdResDimens.dp20)
//        horizontalAlignment =
                ) {
                    AuthOtpVerifyFormWidget(
                        editFormState,

                        modifier = Modifier,
                    )

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = TdResDimens.dp24),
                        horizontalArrangement = Arrangement.spacedBy(
                            TdResDimens.dp8,
                            Alignment.End
                        ),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            "Didn't receive code?",
//                            modifier = Modifier.weight(1f),
                            style = TdResTextStyles.h6.copy(
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.64f)
                            )
                        )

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
                            }) {
                            Text(
                                modifier = Modifier.padding(bottom = 0.dp),
//                            color = Color.White.copy(alpha = 0.9f),
                                text = "Resend Now",
//                text = "Ds",
                                textAlign = TextAlign.Center,
                                style = TdResTextStyles.buttonSmall,
                            )
                        }


                    }
                }

            }

            /*item {


            }*/

            item {

                SubmitButtonWidget(
                    Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    isSubmitEnabled = editFormState.value.isEnabled,
                    onSubmit = {
                        onClickSubmit()
                    },
                    onCancel = {onClickCancel()}
                )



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
                        "Already have an account?",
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
                            onClickLogin()

                        }) {
                        Text(
                            modifier = Modifier.padding(bottom = 0.dp),
//                            color = Color.White.copy(alpha = 0.9f),
                            text = "Login",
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

@Preview()
@Composable
fun AuthSignupOtpVerifyScreenPreview() {
    var formState = remember {
        mutableStateOf(AuthOtpVerifyFormState())
    }

    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        AuthSignupOtpVerifyScreen( paddingValues = PaddingValues(),
            formState, snackbarHostState)
    }
}