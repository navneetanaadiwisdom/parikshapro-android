package com.parikshapro.library.ui.pages.auth.common.forms

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.wrapContentWidth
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.R
import com.parikshapro.library.ui.pages.auth.signup.form.AuthSignupFormState
import com.parikshapro.library.ui.pages.auth.signup.form.AuthSignupFormWidget
import com.parikshapro.library.ui.resources.drawable.TdResDrawable
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.inputs.TdOtpTextField


/**
 * Created by Niraj on 06-08-2025
 */
//@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AuthOtpVerifyFormWidget(
    editFormState: MutableState<AuthOtpVerifyFormState>,

    onSubmitVerify: () -> Unit = {},
    modifier: Modifier = Modifier
) {

    val focusRequester = remember { FocusRequester() }
    Column(
        modifier = modifier

            .fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp),
//        horizontalAlignment = Alignment.CenterHorizontally
//        horizontalAlignment =
    ) {
        Spacer(modifier = Modifier.height(20.dp))



        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp20)
        ) {

            Text(
                "Enter Otp code sent on mail", modifier = Modifier.weight(1f),
                color = MaterialTheme.colorScheme.onSurface
            )

        }
        TdOtpTextField(
            modifier = Modifier
                .wrapContentWidth().focusRequester(focusRequester),
            otpText = editFormState.value.otpCode,
            onOtpTextChange = { value, otpInputFilled ->
                editFormState.value = editFormState.value.copy(otpCode = value)
            },
            onOtpSubmit = { onSubmitVerify() }
        )


    }

    // Request focus on the first input once when the screen loads
    LaunchedEffect(Unit) {
        focusRequester.requestFocus()
    }
}

@Preview(showBackground = true)
@Composable
fun AuthOtpVerifyFormWidgetPreview() {
    var state = remember {
        mutableStateOf(AuthOtpVerifyFormState())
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
            AuthOtpVerifyFormWidget(state)
        }

    }
}