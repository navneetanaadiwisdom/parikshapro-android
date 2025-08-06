package com.parikshapro.library.ui.pages.auth.signup.form

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.MailOutline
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.R
import com.parikshapro.library.ui.resources.drawable.TdResDrawable
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme


/**
 * Created by Niraj on 23/06/2025
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AuthSignupFormWidget (
    authSignupFormState: MutableState<AuthSignupFormState>,
    modifier: Modifier = Modifier
) {

    Column(
    modifier = modifier

    .fillMaxWidth(),
    verticalArrangement = Arrangement.SpaceBetween,
//        horizontalAlignment =
    ) {
        Spacer(modifier = Modifier.height(20.dp))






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
                if (!authSignupFormState.value.usernameError.isNullOrBlank()) {
                    Text(
                        text = authSignupFormState.value.usernameError ?: "",
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.labelSmall
                    )
                }
            },
            value = authSignupFormState.value.username,
            onValueChange = { it ->
                authSignupFormState.value =
                    authSignupFormState.value.copy(username = it.trimStart().trimEnd())
            },

            textStyle = TdResTextStyles.h4.copy(shadow = TdResDrawable.textShadowNormal),

            /*...*/
        )

        OutlinedTextField(

            modifier = Modifier
//                    .border(2.dp, MaterialTheme.colorScheme.onSurface.copy(0.64f), shape = RoundedCornerShape(12.dp))
//                    .background(color = TdResColors.PaheliPurple40)
                .fillMaxWidth(),
            label = {
                Text(text = "Email")
            },


            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = MaterialTheme.colorScheme.onSurface,
                cursorColor = Color.Black.copy(0.75f),
                unfocusedBorderColor = MaterialTheme.colorScheme.onSurface.copy(0.75f),
            ),
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            trailingIcon = {
                Icon(Icons.Rounded.MailOutline, contentDescription = "mail")
            },

            supportingText = {
                if (!authSignupFormState.value.emailError.isNullOrBlank()) {
                    Text(
                        text = authSignupFormState.value.emailError ?: "",
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.labelSmall
                    )
                }
            },
            value = authSignupFormState.value.email,
            onValueChange = { it ->
                authSignupFormState.value =
                    authSignupFormState.value.copy(email = it.trimStart().trimEnd())
            },

            textStyle = TdResTextStyles.h4.copy(shadow = TdResDrawable.textShadowNormal),

            /*...*/
        )


        OutlinedTextField(
            modifier = Modifier
                .fillMaxWidth(),
            label = {
                Text(text = "Password")
            },
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = MaterialTheme.colorScheme.onSurface,
                cursorColor = Color.Black.copy(0.75f),
                unfocusedBorderColor = MaterialTheme.colorScheme.onSurface.copy(0.75f),
            ),
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            trailingIcon = {
                IconButton(
                    onClick = {
                        authSignupFormState.value = authSignupFormState.value.copy(
                            obscureText = !authSignupFormState.value.obscureText
                        )
                    }
                ) {
                    Icon(
                        painterResource(id = R.drawable.ic_rounded_visibility_24),
                        contentDescription = "Password"
                    )
                }
            },
            visualTransformation = if (authSignupFormState.value.obscureText) PasswordVisualTransformation() else VisualTransformation.None,
            value = authSignupFormState.value.password,
            onValueChange = { it ->
                authSignupFormState.value =
                    authSignupFormState.value.copy(password = it.trimStart().trimEnd())
            },
            textStyle = TdResTextStyles.h4.copy(shadow = TdResDrawable.textShadowNormal),
        )
    }
}

@Preview(showBackground = true)
@Composable
fun AuthSignupFormWidgetPreview() {
    var state = remember {
        mutableStateOf(AuthSignupFormState())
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
            AuthSignupFormWidget(state)
        }

    }
}