package com.parikshapro.library.ui.pages.payments.edit.parts

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.parikshapro.library.data.remote.api.parts.permission.dto.ClientOtpDto
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.parts.permission.PermissionRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

/**
 * Created by Niraj on 04-03-2025
 */

data class PaymentEditAlertsState(
    val showOtpVerification: Boolean = false,
    val otpValue: String = "",
    val isVerifying: Boolean = false,
    val isRequesting: Boolean = false,
    val permissionId: Int? = null,
    val error: String? = null
)

class PaymentEditAlertsController(
    private val scope: CoroutineScope,
    private val permissionRepository: PermissionRepository,
    private val onVerified: () -> Unit
) {
    var state by mutableStateOf(PaymentEditAlertsState())
        private set

    fun showOtpVerification(affectedId: Int?) {
        state = state.copy(showOtpVerification = true, error = null, otpValue = "")
        requestOtp(affectedId)
    }

    fun dismiss() {
        state = state.copy(showOtpVerification = false)
    }

    fun onOtpValueChange(value: String) {
        state = state.copy(otpValue = value, error = null)
    }

    private fun requestOtp(affectedId: Int?) {
        scope.launch {
            state = state.copy(isRequesting = true)
            val result = permissionRepository.requestPermission(
                ClientOtpDto(
                    purpose = "Editing Payment",
                    affectedId = affectedId
                )
            )
            state = when (result) {
                is DomainResult.Success -> state.copy(
                    isRequesting = false,
                    permissionId = result.value.id
                )
                is DomainResult.Failure -> state.copy(
                    isRequesting = false,
                    error = result.throwable?.message ?: "Failed to request OTP"
                )
            }
        }
    }

    fun verifyOtp() {
        val permissionId = state.permissionId ?: return
        if (state.otpValue.isBlank()) return

        scope.launch {
            state = state.copy(isVerifying = true)
            val result = permissionRepository.verifyPermission(state.otpValue, permissionId)
            when (result) {
                is DomainResult.Success -> {
                    if (result.value) {
                        state = state.copy(isVerifying = false, showOtpVerification = false)
                        onVerified()
                    } else {
                        state = state.copy(isVerifying = false, error = "Invalid OTP")
                    }
                }
                is DomainResult.Failure -> {
                    state = state.copy(
                        isVerifying = false,
                        error = result.throwable?.message ?: "Verification failed"
                    )
                }
            }
        }
    }
}
