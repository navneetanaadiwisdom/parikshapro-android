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
import com.parikshapro.library.data.remote.api.branch.student.payments.dto.STPaymentRequestEdit
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.student.upload.STUploadImageRepository
import com.parikshapro.library.domain.student.offices.STOfficesRepository
import com.parikshapro.library.domain.student.payments.STPaymentRequestRepository
import com.parikshapro.library.domain.student.payments.STStudentPaymentsRepository
import com.parikshapro.library.domain.student.tenants.STTenantsRepository
import com.parikshapro.library.types.branch.student.STLibraryUpiRM
import com.parikshapro.library.types.branch.student.STOfficePaymentSettingRM
import com.parikshapro.library.types.branch.student.STPaymentRequestRM
import com.parikshapro.library.types.branch.student.STStudentLockerAllocationRM
import com.parikshapro.library.types.branch.student.STStudentPendingPaymentRM
import com.parikshapro.library.types.branch.student.STStudentSeatAllocationRM
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.utils.UtilDate
import com.parikshapro.library.utils.UtilDate.toIndiaIsoString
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
    val paymentRequestId: Int? = null,
    val kind: String? = null,
    val paymentRequest: STPaymentRequestRM? = null,
    val pendingPayment: STStudentPendingPaymentRM? = null,
    val upiDetails: STLibraryUpiRM? = null,
    val paymentSetting: STOfficePaymentSettingRM? = null,
    val seatAllocation: STStudentSeatAllocationRM? = null,
    val lockerAllocation: STStudentLockerAllocationRM? = null,
    val localScreenshotUri: String? = null,
    val screenshotPath: String? = null,
    val amountInput: String = "",
    val paymentValidFrom: String? = null,
    val paymentValidTo: String? = null,
    val isUploading: Boolean = false,
    val isExpanded: Boolean = false,
    val eventSnackbar: StateEventWithContent<String> = consumed(),
    val eventSuccess: StateEventWithContent<Unit> = consumed(),
)

@HiltViewModel
class STPendingPaymentPayoutViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    private val paymentsRepository: STStudentPaymentsRepository,
    private val paymentRequestRepository: STPaymentRequestRepository,
    private val officesRepository: STOfficesRepository,
    private val tenantsRepository: STTenantsRepository,
    private val uploadImageRepository: STUploadImageRepository,
    private val preferenceStorage: PreferenceStorage,
    savedStateHandle: SavedStateHandle,
) : ViewModel() {

    var uiState by mutableStateOf(STPendingPaymentPayoutUiState())
        private set

    init {
        val pendingPayment = STStudentPendingPaymentRM.fromEncodedJson(
            savedStateHandle.get<String>("pendingPayment")
        )
        val tenantId = (savedStateHandle.get<String>("tenantId") ?: "").ifBlank {
            pendingPayment?.tenantId ?: ""
        }
        val seatId = savedStateHandle.get<String>("seatId")?.toIntOrNull()
            ?: pendingPayment?.seatAllocationId
        val lockerId = savedStateHandle.get<String>("lockerId")?.toIntOrNull()
            ?: pendingPayment?.lockerAllocationId
        val paymentRequestId = savedStateHandle.get<String>("paymentRequestId")?.toIntOrNull()
            ?: pendingPayment?.paymentRequestId
        val kind = savedStateHandle.get<String>("kind")?.takeIf {
            it.isNotBlank() && it != "{kind}"
        } ?: when {
            seatId != null -> "SEAT"
            lockerId != null -> "LOCKER"
            else -> null
        }

        uiState = uiState.copy(
            tenantId = tenantId,
            seatId = seatId,
            lockerId = lockerId,
            paymentRequestId = paymentRequestId,
            kind = kind,
            pendingPayment = pendingPayment,
        )
        loadData()
    }

    fun loadData() {
        viewModelScope.launch {
            uiState = uiState.copy(isInProgress = true)

            if (uiState.paymentRequestId != null) {
                fetchPaymentRequestById(uiState.paymentRequestId!!, uiState.kind)
            }

            val activeTenantId = uiState.tenantId.ifBlank { uiState.paymentRequest?.tenantId ?: "" }
            if (activeTenantId.isNotBlank()) {
                fetchLibraryUpi(activeTenantId)

                val userId = preferenceStorage.studentUserId.first() ?: 0
                val emailId = preferenceStorage.studentEmailId.first() ?: ""
                fetchTenantDetails(userId, emailId, activeTenantId)
            }

            val activeSeatId = uiState.seatId ?: uiState.paymentRequest?.seatAllocationId
            val activeLockerId = uiState.lockerId ?: uiState.paymentRequest?.lockerAllocationId

            if (activeSeatId != null) {
                fetchSeatPaymentSetting(activeSeatId)
            } else if (activeLockerId != null) {
                fetchLockerPaymentSetting(activeLockerId)
            }

            val defaultAmount = defaultPayoutAmount()
            val paymentPeriod = nextPaymentPeriod()
            uiState = uiState.copy(
                isInProgress = false,
                amountInput = uiState.amountInput.ifBlank { defaultAmount?.toInt()?.toString().orEmpty() },
                paymentValidFrom = paymentPeriod.first,
                paymentValidTo = paymentPeriod.second,
            )
        }
    }

    fun onAmountChange(value: String) {
        if (value.isEmpty() || value.all { it.isDigit() }) {
            uiState = uiState.copy(amountInput = value)
        }
    }

    fun onToggleExpand() {
        uiState = uiState.copy(isExpanded = !uiState.isExpanded)
    }

    fun onScreenshotUploaded(uriString: String) {
        uiState = uiState.copy(
            localScreenshotUri = uriString,
            screenshotPath = null,
        )
    }

    fun onConfirmPaid() {
        val localUri = uiState.localScreenshotUri
        if (localUri.isNullOrBlank() && uiState.screenshotPath.isNullOrBlank()) {
            triggerEventSnackbar("Please upload a payment screenshot first")
            return
        }
        val amount = uiState.amountInput.toDoubleOrNull()
        if (amount == null || amount <= 0.0) {
            triggerEventSnackbar("Enter an amount greater than zero")
            return
        }

        viewModelScope.launch {
            uiState = uiState.copy(isInProgress = true)

            var uploadedServerPath = uiState.screenshotPath
            if (uploadedServerPath.isNullOrBlank() && !localUri.isNullOrBlank()) {
                uploadedServerPath = uploadPaymentScreenshot(localUri)
            }

            if (uploadedServerPath.isNullOrBlank()) {
                uiState = uiState.copy(isInProgress = false)
                return@launch
            }

            val studentId = preferenceStorage.studentUserId.first() ?: 0
            val paymentPeriod = nextPaymentPeriod()
            uiState = uiState.copy(
                paymentValidFrom = paymentPeriod.first,
                paymentValidTo = paymentPeriod.second,
            )

            val request = STPaymentRequestEdit(
                tenantId = uiState.tenantId.ifBlank {
                    uiState.pendingPayment?.tenantId ?: uiState.paymentRequest?.tenantId
                },
                studentId = studentId,
                seatAllocationId = uiState.seatId ?: uiState.paymentRequest?.seatAllocationId,
                lockerAllocationId = uiState.lockerId ?: uiState.paymentRequest?.lockerAllocationId,
                officeId = uiState.paymentSetting?.officeId
                    ?: uiState.pendingPayment?.officeId
                    ?: uiState.paymentRequest?.officeId,
                seatNumber = uiState.seatAllocation?.seatNumber
                    ?: uiState.pendingPayment?.seatNumber
                    ?: uiState.paymentRequest?.seatNumber,
                lockerNumber = uiState.lockerAllocation?.lockerNumber
                    ?: uiState.pendingPayment?.lockerNumber
                    ?: uiState.paymentRequest?.lockerNumber,
                shiftId = uiState.seatAllocation?.office?.shifts?.firstOrNull()?.id?.toString()
                    ?: uiState.pendingPayment?.shiftIds
                    ?: uiState.paymentRequest?.shiftId,
                validTo = uiState.paymentValidTo,
                validFrom = uiState.paymentValidFrom,
                transactionId = uiState.paymentRequest?.transactionId ?: "pp_upi_${System.currentTimeMillis()}",
                transactionAmount = amount,
                paymentMode = "UPI",
                paymentDate = UtilDate.formatQueryDate(Date()),
                paymentType = uiState.paymentSetting?.paymentType
                    ?: uiState.pendingPayment?.paymentType
                    ?: uiState.paymentRequest?.paymentType,
                screenshotPath = uploadedServerPath,
                status = "PENDING",
            )

            val success = if (uiState.paymentRequestId != null) {
                updatePaymentRequest(uiState.paymentRequestId!!, request, uiState.kind ?: uiState.paymentRequest?.kind)
            } else if (uiState.seatId != null) {
                submitSeatPaymentRequest(studentId, request)
            } else {
                submitLockerPaymentRequest(studentId, request)
            }

            uiState = uiState.copy(isInProgress = false)
            if (success) {
                uiState = uiState.copy(eventSuccess = triggered(Unit))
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

    fun triggerEventSnackbar(message: String) {
        uiState = uiState.copy(eventSnackbar = triggered(message))
    }

    /* ********************************************************************
     *                              Domain
     */

    private suspend fun fetchPaymentRequestById(requestId: Int, kind: String?) {
        val result = when {
            kind.equals("SEAT", ignoreCase = true) || uiState.seatId != null -> {
                paymentRequestRepository.getSeatPaymentRequestById(requestId)
            }
            kind.equals("LOCKER", ignoreCase = true) || uiState.lockerId != null -> {
                paymentRequestRepository.getLockerPaymentRequestById(requestId)
            }
            else -> {
                paymentRequestRepository.getStudentPaymentRequestById(requestId, kind = kind)
            }
        }
        if (result is DomainResult.Success) {
            val req = result.value
            uiState = uiState.copy(
                paymentRequest = req,
                tenantId = uiState.tenantId.ifBlank { req.tenantId ?: "" },
                screenshotPath = req.screenshotPath ?: uiState.screenshotPath,
                seatId = uiState.seatId ?: req.seatAllocationId,
                lockerId = uiState.lockerId ?: req.lockerAllocationId,
                kind = uiState.kind ?: req.kind,
            )
        } else if (result is DomainResult.Failure) {
            result.throwable?.printStackTrace()
            triggerEventSnackbar(result.throwable?.message ?: "Failed to load payment request")
        }
    }

    private suspend fun updatePaymentRequest(requestId: Int, request: STPaymentRequestEdit, kind: String?): Boolean {
        val result = when {
            kind.equals("SEAT", ignoreCase = true) || uiState.seatId != null -> {
                paymentRequestRepository.updateSeatPaymentRequest(requestId, request)
            }
            kind.equals("LOCKER", ignoreCase = true) || uiState.lockerId != null -> {
                paymentRequestRepository.updateLockerPaymentRequest(requestId, request)
            }
            else -> {
                paymentRequestRepository.updateStudentPaymentRequest(requestId, request, kind = kind)
            }
        }
        return when (result) {
            is DomainResult.Success -> {
                uiState = uiState.copy(paymentRequest = result.value)
                true
            }
            is DomainResult.Failure -> {
                result.throwable?.printStackTrace()
                triggerEventSnackbar(result.throwable?.message ?: "Failed to update payment request")
                false
            }
        }
    }

    private suspend fun fetchLibraryUpi(tenantId: String) {
        val upiResult = officesRepository.getLibraryUpi(tenantId)
        if (upiResult is DomainResult.Success) {
            uiState = uiState.copy(upiDetails = upiResult.value)
        } else if (upiResult is DomainResult.Failure) {
            upiResult.throwable?.printStackTrace()
        }
    }

    private suspend fun fetchTenantDetails(userId: Int, emailId: String, tenantId: String) {
        val tenantResult = tenantsRepository.getTenantDetails(userId, emailId, tenantId)
        if (tenantResult is DomainResult.Success) {
            val tenant = tenantResult.value
            uiState = uiState.copy(
                seatAllocation = tenant.seatAllocation,
                lockerAllocation = tenant.lockerAllocation,
            )
        } else if (tenantResult is DomainResult.Failure) {
            tenantResult.throwable?.printStackTrace()
        }
    }

    private suspend fun fetchSeatPaymentSetting(seatId: Int) {
        val settingResult = paymentsRepository.getSeatPaymentSetting(seatId)
        if (settingResult is DomainResult.Success) {
            uiState = uiState.copy(paymentSetting = settingResult.value)
        } else if (settingResult is DomainResult.Failure) {
            settingResult.throwable?.printStackTrace()
        }
    }

    private suspend fun fetchLockerPaymentSetting(lockerId: Int) {
        val settingResult = paymentsRepository.getLockerPaymentSetting(lockerId)
        if (settingResult is DomainResult.Success) {
            uiState = uiState.copy(paymentSetting = settingResult.value)
        } else if (settingResult is DomainResult.Failure) {
            settingResult.throwable?.printStackTrace()
        }
    }

    private suspend fun uploadPaymentScreenshot(localUri: String): String? {
        val uploadResult = uploadImageRepository.uploadImageV2(
            uri = localUri.toUri(),
            type = DataConstants.ImageUpload.TYPE_PAYMENT_SCREENSHOT,
        )
        return when (uploadResult) {
            is DomainResult.Success -> {
                val serverPath = uploadResult.value.path
                uiState = uiState.copy(screenshotPath = serverPath)
                serverPath
            }
            is DomainResult.Failure -> {
                uploadResult.throwable?.printStackTrace()
                triggerEventSnackbar(uploadResult.throwable?.message ?: "Failed to upload screenshot")
                null
            }
        }
    }

    private fun defaultPayoutAmount(): Double? {
        val existingRequestAmount = uiState.paymentRequest?.transactionAmount
        if (uiState.paymentRequestId != null || uiState.paymentRequest != null) {
            return existingRequestAmount
        }
        return uiState.paymentSetting?.amount
            ?: uiState.pendingPayment?.payableAmount
            ?: uiState.pendingPayment?.amountDue
    }

    private fun nextPaymentPeriod(): Pair<String, String> {
        val lockerPayment = uiState.kind?.equals("LOCKER", ignoreCase = true) == true
            || (uiState.lockerId != null && uiState.seatId == null)
            || (uiState.pendingPayment?.lockerAllocationId != null && uiState.pendingPayment?.seatAllocationId == null)
        val previousValidTo = if (lockerPayment) {
            uiState.lockerAllocation?.validTo ?: uiState.pendingPayment?.validTo
        } else {
            uiState.seatAllocation?.validTo ?: uiState.pendingPayment?.validTo
        }
        val period = UtilDate.nextPaymentPeriod(previousValidTo)
        return period.first.toIndiaIsoString() to period.second.toIndiaIsoString()
    }

    private suspend fun submitSeatPaymentRequest(studentId: Int, request: STPaymentRequestEdit): Boolean {
        val result = paymentRequestRepository.requestSeatPayment(studentId, request)
        return when (result) {
            is DomainResult.Success -> {
                uiState = uiState.copy(paymentRequest = result.value)
                true
            }
            is DomainResult.Failure -> {
                result.throwable?.printStackTrace()
                triggerEventSnackbar(result.throwable?.message ?: "Failed to confirm payment")
                false
            }
        }
    }

    private suspend fun submitLockerPaymentRequest(studentId: Int, request: STPaymentRequestEdit): Boolean {
        val result = paymentRequestRepository.requestLockerPayment(studentId, request)
        return when (result) {
            is DomainResult.Success -> {
                uiState = uiState.copy(paymentRequest = result.value)
                true
            }
            is DomainResult.Failure -> {
                result.throwable?.printStackTrace()
                triggerEventSnackbar(result.throwable?.message ?: "Failed to confirm payment")
                false
            }
        }
    }
}
