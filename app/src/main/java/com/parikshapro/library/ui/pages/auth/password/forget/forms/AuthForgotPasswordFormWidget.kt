package com.parikshapro.library.ui.pages.auth.password.forget.forms

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.R
import com.parikshapro.library.ui.pages.auth.password.change.form.AuthChangePasswordFormState
import com.parikshapro.library.ui.pages.auth.password.change.form.AuthChangePasswordFormWidget
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.inputs.TdOtpTextField


/**
 * Created by Niraj on 22-08-2025
 */
@Composable
fun AuthForgotPasswordFormWidget (
    authResetPasswordFormState: MutableState<AuthForgotPasswordFormState>,
    modifier: Modifier = Modifier
) {

    Column(
    modifier = modifier

    .fillMaxWidth(),
    verticalArrangement = Arrangement.SpaceBetween,
//        horizontalAlignment =
    ) {
        Spacer(modifier = Modifier.height(20.dp))




        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp20)
        ) {

            Text(
                "Get a password reset link on your mail", modifier = Modifier.weight(1f),
                color = MaterialTheme.colorScheme.onSurface
            )

        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(

            modifier = Modifier
                .fillMaxWidth(),
            label = {
                Text(text = "Username")
            },


            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = MaterialTheme.colorScheme.onSurface,
                cursorColor = Color.Black.copy(0.75f),
                unfocusedBorderColor = MaterialTheme.colorScheme.onSurface.copy(0.75f),
            ),
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Ascii),


            supportingText = {
                if (!authResetPasswordFormState.value.usernameError.isNullOrBlank()) {
                    Text(
                        text = authResetPasswordFormState.value.usernameError ?: "",
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.labelSmall
                    )
                }
            },
            value = authResetPasswordFormState.value.username,
            onValueChange = { it ->
                authResetPasswordFormState.value =
                    authResetPasswordFormState.value.copy(username = it.trimStart().trimEnd())
            },

            textStyle = TdResTextStyles.h4,

            /*...*/
        )




    }
}

@Preview(showBackground = true)
@Composable
fun AuthForgotPasswordFormWidgetPreview() {
    var state = remember {
        mutableStateOf(AuthForgotPasswordFormState())
    }
    ParikshaProLibraryTheme(
        darkTheme = true
    ) {
        Box(

            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = MaterialTheme.colorScheme.surface
                ),
        ) {
            AuthForgotPasswordFormWidget(state)
        }

    }
}