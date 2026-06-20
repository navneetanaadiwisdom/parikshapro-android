package com.parikshapro.library.ui.owner.pages.auth.password.changev2

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.hilt.navigation.compose.hiltViewModel
import com.parikshapro.library.ui.owner.pages.auth.password.change.AuthChangePasswordScreen
import com.parikshapro.library.ui.owner.pages.auth.password.change.AuthChangePasswordUiState
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import de.palm.composestateevents.EventEffect

/**
 * Created by Niraj on 04-03-2025
 */

@Composable
fun AuthChangePasswordV2Page(
    viewModel: AuthChangePasswordV2ViewModel = hiltViewModel()
) {
    val snackbarHostState = remember { SnackbarHostState() }

    EventEffect(
        event = viewModel.uiState.eventSnackbar,
        onConsumed = viewModel::onConsumedEventSnackbar
    ) {
        snackbarHostState.showSnackbar(it)
    }

    Box {
        AuthChangePasswordScreen(
            uiSate = AuthChangePasswordUiState(
                isInProgress = viewModel.uiState.isInProgress
            ),
            snackbarHostState = snackbarHostState,
            formState = viewModel.changePasswordFormState,
            navigateBack = { viewModel.onBackPress() },
            onClickSubmit = { viewModel.bSubmit() }
        )

        if (viewModel.uiState.showOtpDialog) {
            AuthChangePasswordOtpDialog(viewModel)
        }

        if (viewModel.uiState.isInProgress && !viewModel.uiState.showOtpDialog) {
            Column(
                Modifier
                    .fillMaxSize()
                    .clickable { }
                    .background(color = Color.Black.copy(alpha = 0.5f)),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                CircularProgressIndicator(
                    modifier = Modifier.width(64.dp),
                )
            }
        }
    }
}

@Composable
fun AuthChangePasswordOtpDialog(
    viewModel: AuthChangePasswordV2ViewModel
) {
    val state = viewModel.uiState
    
    Dialog(onDismissRequest = { viewModel.dismissOtpDialog() }) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            tonalElevation = 8.dp,
            color = MaterialTheme.colorScheme.surface
        ) {
            Column(
                modifier = Modifier
                    .padding(24.dp)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Verify OTP",
                    style = TdResTextStyles.h5SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "An OTP has been sent to your email. Please enter it to change your password.",
                    style = TdResTextStyles.h6,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(20.dp))

                OutlinedTextField(
                    value = state.otpCode,
                    onValueChange = { viewModel.onOtpCodeChange(it) },
                    label = { Text("Enter OTP") },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(24.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    TextButton(
                        onClick = { viewModel.dismissOtpDialog() },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Cancel")
                    }

                    Button(
                        onClick = { viewModel.verifyOtpAndSubmit() },
                        enabled = state.otpCode.isNotBlank() && !state.isOtpVerifying,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        if (state.isOtpVerifying) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(20.dp),
                                strokeWidth = 2.dp,
                                color = MaterialTheme.colorScheme.onPrimary
                            )
                        } else {
                            Text("Verify")
                        }
                    }
                }
            }
        }
    }
}
