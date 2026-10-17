package com.parikshapro.library.ui.student.pages.auth.password.change.forms

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.R
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme

/**
 * Created by Niraj on 17-10-2026
 */
@Composable
fun StudentChangePasswordFormWidget(
    changePasswordFormState: MutableState<StudentChangePasswordFormState>,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.SpaceBetween,
    ) {
        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            label = {
                Text(text = "Old Password")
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
                        changePasswordFormState.value = changePasswordFormState.value.copy(
                            obscureTextOld = !changePasswordFormState.value.obscureTextOld
                        )
                    }
                ) {
                    Icon(
                        painterResource(id = R.drawable.ic_rounded_visibility_24),
                        contentDescription = "Old Password"
                    )
                }
            },
            visualTransformation = if (changePasswordFormState.value.obscureTextOld) PasswordVisualTransformation() else VisualTransformation.None,
            value = changePasswordFormState.value.passwordOld,
            onValueChange = {
                changePasswordFormState.value =
                    changePasswordFormState.value.copy(passwordOld = it.trimStart().trimEnd())
            },
            textStyle = TdResTextStyles.h4,
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            label = {
                Text(text = "New Password")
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
                        changePasswordFormState.value = changePasswordFormState.value.copy(
                            obscureTextNew = !changePasswordFormState.value.obscureTextNew
                        )
                    }
                ) {
                    Icon(
                        painterResource(id = R.drawable.ic_rounded_visibility_24),
                        contentDescription = "New Password"
                    )
                }
            },
            visualTransformation = if (changePasswordFormState.value.obscureTextNew) PasswordVisualTransformation() else VisualTransformation.None,
            value = changePasswordFormState.value.passwordNew,
            onValueChange = {
                changePasswordFormState.value =
                    changePasswordFormState.value.copy(passwordNew = it.trimStart().trimEnd())
            },
            textStyle = TdResTextStyles.h4,
        )
    }
}

@Preview(showBackground = true)
@Composable
fun StudentChangePasswordFormWidgetPreview() {
    val state = remember {
        mutableStateOf(StudentChangePasswordFormState())
    }
    ParikshaProLibraryTheme(
        darkTheme = true
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(color = MaterialTheme.colorScheme.surface),
        ) {
            StudentChangePasswordFormWidget(state)
        }
    }
}
