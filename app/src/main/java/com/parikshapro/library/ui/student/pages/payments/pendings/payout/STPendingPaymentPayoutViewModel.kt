package com.parikshapro.library.ui.student.pages.payments.pendings.payout

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.core.net.toUri
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.data.remote.api.branch.student.payments.dto.STPaymentRequest
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.parts.upload.UploadImageRepository
import com.parikshapro.library.domain.student.offices.STOfficesRepository
import com.parikshapro.library.domain.student.payments.STStudentPaymentsRepository
import com.parikshapro.library.domain.student.tenants.STTenantsRepository
import com.parikshapro.library.types.branch.student.STLibraryUpiRM
import com.parikshapro.library.types.branch.student.STOfficePaymentSettingRM
import com.parikshapro.library.types.branch.student.STStudentLockerAllocationRM
import com.parikshapro.library.types.branch.student.STStudentSeatAllocationRM
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.utils.UtilDate
import dagger.hilt.android.lifecycle.HiltViewModel
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import de.palm.composestateevents.triggered
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import java.util.Date
import javax.inject.Inject
import javax.inject.Named

/**
 * Created by Niraj Agent on 09-09-2026
 */
data class STPendingPaymentPayoutUiState(
    val isInProgress: Boolean = false,
    val tenantId: String = "",
    val seatId: Int? = null,
    val lockerId: Int? = null,
    val upiDetails: STLibraryUpiRM? = null,
    val paymentSetting: STOfficePaymentSettingRM? = null,
    val seatAllocation: STStudentSeatAllocationRM? = null,
    val lockerAllocation: STStudentLockerAllocationRM? = null,
    val localScreenshotUri: String? = null,
    val screenshotPath: String? = null,
    val isUploading: Boolean = false,
    val isExpanded: Boolean = false,
    val eventSnackbar: StateEventWithContent<String> = consumed(),
    val eventSuccess: StateEventWithContent<Unit> = consumed(),
)

@HiltViewModel
class STPendingPaymentPayoutViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    private val paymentsRepository: STStudentPaymentsRepository,
    private val officesRepository: STOfficesRepository,
    private val tenantsRepository: STTenantsRepository,
    private val uploadImageRepository: UploadImageRepository,
    private val preferenceStorage: PreferenceStorage,
    savedStateHandle: SavedStateHandle,
) : ViewModel() {

    var uiState by mutableStateOf(STPendingPaymentPayoutUiState())
        private set

    init {
        val tenantId = savedStateHandle.get<String>("tenantId") ?: ""
        val seatId = savedStateHandle.get<String>("seatId")?.toIntOrNull()
        val lockerId = savedStateHandle.get<String>("lockerId")?.toIntOrNull()

        uiState = uiState.copy(tenantId = tenantId, seatId = seatId, lockerId = lockerId)
        loadData()
    }

    fun loadData() {
        viewModelScope.launch {
            uiState = uiState.copy(isInProgress = true)

            // Load UPI
            val upiResult = officesRepository.getLibraryUpi(uiState.tenantId)
            if (upiResult is DomainResult.Success) {
                uiState = uiState.copy(upiDetails = upiResult.value)
            }

            // Load Tenant Details (which includes allocations)
            val userId = preferenceStorage.studentUserId.first() ?: 0
            val emailId = preferenceStorage.studentEmailId.first() ?: ""
            val tenantResult = tenantsRepository.getTenantDetails(userId, emailId, uiState.tenantId)
            if (tenantResult is DomainResult.Success) {
                val tenant = tenantResult.value
                uiState = uiState.copy(
                    seatAllocation = tenant.seatAllocation,
                    lockerAllocation = tenant.lockerAllocation,
                )
            }

            // Load Settings
            if (uiState.seatId != null) {
                val settingResult = paymentsRepository.getSeatPaymentSetting(uiState.seatId!!)
                if (settingResult is DomainResult.Success) {
                    uiState = uiState.copy(paymentSetting = settingResult.value)
                }
            } else if (uiState.lockerId != null) {
                val settingResult = paymentsRepository.getLockerPaymentSetting(uiState.lockerId!!)
                if (settingResult is DomainResult.Success) {
                    uiState = uiState.copy(paymentSetting = settingResult.value)
                }
            }

            uiState = uiState.copy(isInProgress = false)
        }
    }

    fun onToggleExpand() {
        uiState = uiState.copy(isExpanded = !uiState.isExpanded)
    }

    fun onScreenshotUploaded(uriString: String) {
        // Store local URI string for UI display without uploading immediately
        uiState = uiState.copy(
            localScreenshotUri = uriString,
            screenshotPath = null,
        )
    }

    fun onConfirmPaid() {
        val localUri = uiState.localScreenshotUri
        if (localUri.isNullOrBlank() && uiState.screenshotPath.isNullOrBlank()) {
            uiState = uiState.copy(eventSnackbar = triggered("Please upload a payment screenshot first"))
            return
        }

        viewModelScope.launch {
            uiState = uiState.copy(isInProgress = true)

            // Step 1: Upload image screenshot if not already uploaded to server
            var uploadedServerPath = uiState.screenshotPath
            if (uploadedServerPath.isNullOrBlank() && !localUri.isNullOrBlank()) {
                val uploadResult = uploadImageRepository.uploadImageV2(
                    uri = localUri.toUri(),
                    type = DataConstants.ImageUpload.TYPE_PAYMENT_SCREENSHOT,
                )

                when (uploadResult) {
                    is DomainResult.Success -> {
                        uploadedServerPath = uploadResult.value.path
                        uiState = uiState.copy(screenshotPath = uploadedServerPath)
                    }
                    is DomainResult.Failure -> {
                        uiState = uiState.copy(
                            isInProgress = false,
                            eventSnackbar = triggered(uploadResult.throwable?.message ?: "Failed to upload screenshot"),
                        )
                        return@launch
                    }
                }
            }

            if (uploadedServerPath.isNullOrBlank()) {
                uiState = uiState.copy(
                    isInProgress = false,
                    eventSnackbar = triggered("Failed to upload screenshot"),
                )
                return@launch
            }

            // Step 2: Submit payment request with uploaded screenshot server path
            val studentId = preferenceStorage.studentUserId.first() ?: 0

            val request = STPaymentRequest(
                tenantId = uiState.tenantId,
                studentId = studentId,
                seatAllocationId = uiState.seatId,
                lockerAllocationId = uiState.lockerId,
                officeId = uiState.paymentSetting?.officeId,
                seatNumber = uiState.seatAllocation?.seatNumber,
                lockerNumber = uiState.lockerAllocation?.lockerNumber,
                shiftId = uiState.seatAllocation?.office?.shifts?.firstOrNull()?.id?.toString(),
                validTo = uiState.seatAllocation?.validTo ?: uiState.lockerAllocation?.validTo,
                validFrom = uiState.seatAllocation?.validFrom ?: uiState.lockerAllocation?.validFrom,
                transactionId = "pp_upi_${System.currentTimeMillis()}",
                transactionAmount = uiState.paymentSetting?.amount,
                paymentMode = "UPI",
                paymentDate = UtilDate.formatQueryDate(Date()),
                paymentType = uiState.paymentSetting?.paymentType,
                screenshotPath = uploadedServerPath,
            )

            val result = if (uiState.seatId != null) {
                paymentsRepository.requestSeatPayment(studentId, request)
            } else {
                paymentsRepository.requestLockerPayment(studentId, request)
            }

            uiState = when (result) {
                is DomainResult.Success -> {
                    uiState.copy(isInProgress = false, eventSuccess = triggered(Unit))
                }
                is DomainResult.Failure -> {
                    uiState.copy(
                        isInProgress = false,
                        eventSnackbar = triggered(result.throwable?.message ?: "Failed to confirm payment"),
                    )
                }
            }
        }
    }

    fun navigateBack() {
        appNavigator.tryNavigateBack<Unit>()
    }

    fun onConsumedEventSnackbar() {
        uiState = uiState.copy(eventSnackbar = consumed())
    }

    fun onConsumedEventSuccess() {
        uiState = uiState.copy(eventSuccess = consumed())
        navigateBack()
    }
}
