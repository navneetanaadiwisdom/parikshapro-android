package com.parikshapro.library.ui.student.pages.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import com.parikshapro.library.R
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.GoogleButtonWidget
import com.parikshapro.library.ui.widgets.v2.buttons.SolidButtonV2Widget

/**
 * Created by Niraj on 20-06-2026
 */
@Composable
fun StudentAuthSelectorPage(
    onGoogleSignIn: () -> Unit = {},
    onCreateAccount: () -> Unit = {},
    onLogin: () -> Unit = {},
) {
    val isDarkTheme = isSystemInDarkTheme()
    val backgroundColor = if (isDarkTheme) Color(0xFF26252D) else Color(0xFFE5E1E7)
    val contentColor = if (isDarkTheme) Color.White else TdResColors.ParikshaProPurple10
    val subContentColor = if (isDarkTheme) Color.White.copy(alpha = 0.7f) else TdResColors.ParikshaProPurple10.copy(alpha = 0.6f)
    val imageRes = if (isDarkTheme) R.drawable.student_main_dark else R.drawable.student_main

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = backgroundColor
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding( vertical = TdResDimens.dp48),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .weight(1f)
                    .height(TdResDimens.dp350),

            )

            Spacer(modifier = Modifier.height(TdResDimens.dp48))

            Text(
                text = "Access Your Study Space",
                style = TdResTextStyles.h1Bold,
                textAlign = TextAlign.Center,
                color = contentColor,
                modifier = Modifier.padding(horizontal = TdResDimens.dp24)
            )

            Spacer(modifier = Modifier.height(TdResDimens.dp12))

            Text(
                text = "Your study schedule, simplified.",
                style = TdResTextStyles.p1,
                textAlign = TextAlign.Center,
                color = subContentColor
            )

            Spacer(modifier = Modifier.height(TdResDimens.dp48))

            Column(modifier = Modifier.wrapContentHeight()
                .navigationBarsPadding().padding(horizontal = TdResDimens.dp24),
                horizontalAlignment = Alignment.CenterHorizontally) {


                GoogleButtonWidget(
                    modifier = Modifier.fillMaxWidth(),
                    submitLabel = "Continue with Google",
                    onSubmit = onGoogleSignIn
                )

                Spacer(modifier = Modifier.height(TdResDimens.dp16))

                SolidButtonV2Widget(
                    modifier = Modifier.fillMaxWidth(),
                    label = "Create an account",
                    colorPrimary = TdResColors.ParikshaProPurple,
                    enabled = true,
                    onClick = onCreateAccount
                )

                Spacer(modifier = Modifier.height(TdResDimens.dp24))

                val annotatedString = buildAnnotatedString {
                    withStyle(style = SpanStyle(color = subContentColor)) {
                        append("Already have an account? ")
                    }
                    withStyle(style = SpanStyle(color = TdResColors.ParikshaProPurple, fontWeight = FontWeight.Bold)) {
                        append("Login")
                    }
                }

                Text(
                    text = annotatedString,
                    style = TdResTextStyles.p1,
                    modifier = Modifier.clickable { onLogin() }
                )
            }

        }
    }
}

@Preview(showBackground = true)
@Composable
fun StudentAuthSelectorPagePreview() {
    ParikshaProLibraryTheme {
        StudentAuthSelectorPage()
    }
}
