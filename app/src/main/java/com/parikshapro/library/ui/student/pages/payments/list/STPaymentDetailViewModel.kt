package com.parikshapro.library.ui.student.pages.payments.list

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.student.offices.STOfficesRepository
import com.parikshapro.library.domain.student.payments.STStudentPaymentsRepository
import com.parikshapro.library.domain.student.tenants.STTenantsRepository
import com.parikshapro.library.types.branch.student.STPaymentRM
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.tenants.TenantRM
import com.parikshapro.library.ui.nav.base.AppNavigator
import dagger.hilt.android.lifecycle.HiltViewModel
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import de.palm.composestateevents.triggered
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Named

/**
 * Created by Niraj Agent on 12-09-2026
 */
data class STPaymentDetailUiState(
    val isLoading: Boolean = false,
    val payment: STPaymentRM? = null,
    val office: OfficeRM? = null,
    val tenant: TenantRM? = null,
    val eventSnackbar: StateEventWithContent<String> = consumed(),
)

@HiltViewModel
class STPaymentDetailViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    private val paymentsRepository: STStudentPaymentsRepository,
    private val officesRepository: STOfficesRepository,
    private val tenantsRepository: STTenantsRepository,
    private val preferenceStorage: PreferenceStorage,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    var uiState by mutableStateOf(STPaymentDetailUiState())
        private set

    init {
        val paymentId = savedStateHandle.get<String>("paymentId")?.toIntOrNull()
        if (paymentId != null) {
            loadStates(paymentId)
        }
    }

    fun loadStates(paymentId: Int) {
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true)
            val studentId = preferenceStorage.studentUserId.first() ?: 0

            val result = paymentsRepository.getPaymentById(paymentId, studentId)
            if (result is DomainResult.Success) {
                val payment = result.value
                uiState = uiState.copy(
                    payment = payment,
                    tenant = TenantRM(
                        tenantId = payment.tenantId ?: "",
                        organizationName = payment.libraryName,
                        logoPath = null,
                        isActive = true
                    )
                )

                if (!payment.tenantId.isNullOrBlank()) {
                    loadOffice(payment.tenantId, payment.officeId)
                    loadTenant(payment.tenantId)
                }
            } else if (result is DomainResult.Failure) {
                Timber.e(result.throwable, "STPaymentDetailViewModel loadStates failed for paymentId=$paymentId")
                uiState = uiState.copy(
                    isLoading = false,
                    eventSnackbar = triggered(result.throwable?.message ?: "Failed to load payment details")
                )
            }
            uiState = uiState.copy(isLoading = false)
        }
    }

    private suspend fun loadOffice(tenantId: String, officeId: Int) {
        val result = officesRepository.getOfficeById(tenantId, officeId)
        if (result is DomainResult.Success) {
            uiState = uiState.copy(office = result.value)
        } else if (result is DomainResult.Failure) {
            Timber.w(result.throwable, "STPaymentDetailViewModel loadOffice failed for officeId=$officeId")
        }
    }

    private suspend fun loadTenant(tenantId: String) {
        val result = tenantsRepository.getTenantById(tenantId)
        if (result is DomainResult.Success) {
            val tenantRM = result.value
            uiState = uiState.copy(
                tenant = TenantRM(
                    tenantId = tenantRM.tenantId ?: tenantId,
                    organizationName = tenantRM.organizationName ?: uiState.payment?.libraryName,
                    logoPath = tenantRM.logoPath,
                    isActive = tenantRM.isActive ?: true
                )
            )
        } else if (result is DomainResult.Failure) {
            Timber.w(result.throwable, "STPaymentDetailViewModel loadTenant failed for tenantId=$tenantId")
        }
    }

    fun navigateBack() {
        appNavigator.tryNavigateBack<Unit>()
    }

    fun onConsumedEventSnackbar() {
        uiState = uiState.copy(eventSnackbar = consumed())
    }

    fun getShareableMessage(): String {
        val payment = uiState.payment ?: return ""
        return "Payment of ${payment.amountFormatted} for ${payment.resourceLabel} in ${payment.libraryName ?: "Library"} on ${payment.dateDisplayFull} was successful. Transaction ID: ${payment.transactionId}"
    }
}
