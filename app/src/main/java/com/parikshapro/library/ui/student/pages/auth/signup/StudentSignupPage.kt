package com.parikshapro.library.ui.student.pages.auth.signup

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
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
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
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
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.GoogleButtonWidget
import com.parikshapro.library.ui.student.pages.auth.signup.forms.StudentSignupFormWidget

/**
 * Created by Niraj on 20-06-2026
 */
@Composable
fun StudentSignupPage(
    onSignupClick: (StudentSignupFormState) -> Unit = {},
    onGoogleSignupClick: () -> Unit = {},
    onLoginClick: () -> Unit = {}
) {
    val formState = remember { mutableStateOf(StudentSignupFormState()) }
    val isDarkTheme = isSystemInDarkTheme()
    val backgroundColor = if (isDarkTheme) Color(0xFF26252D) else Color(0xFFE5E1E7)
    val contentColor = if (isDarkTheme) Color.White else TdResColors.ParikshaProPurple10
    val subContentColor = if (isDarkTheme) Color.White.copy(alpha = 0.7f) else TdResColors.ParikshaProPurple10.copy(alpha = 0.6f)
    val lazyListState = rememberLazyListState()

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = backgroundColor
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = TdResDimens.dp24, vertical = TdResDimens.dp48),
            verticalArrangement = Arrangement.spacedBy(TdResDimens.dp24),
            state = lazyListState
        ) {
            item {
                Column(
                    modifier = Modifier.fillMaxWidth(),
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
                GoogleButtonWidget(
                    modifier = Modifier.fillMaxWidth(),
                    submitLabel = "Sign up with Google",
                    onSubmit = onGoogleSignupClick
                )
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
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
                StudentSignupFormWidget(
                    formState = formState,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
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
                    horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp8, Alignment.CenterHorizontally),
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
