package com.parikshapro.library.ui.student.pages.dashboard.account

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.student.payments.STStudentPaymentsRepository
import com.parikshapro.library.domain.student.profile.STProfileApiException
import com.parikshapro.library.domain.student.profile.STProfileRepository
import com.parikshapro.library.types.branch.student.STProfileRM
import com.parikshapro.library.types.branch.student.STStudentPendingPaymentRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.student.nav.NavDirectionsStudentApp
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Named

/**
 * Created by Niraj Agent on 16-09-2026
 */
data class STStudentAccountUiState(
    val isInProgress: Boolean = false,
    val isInitialLoaded: Boolean = false,
    val profile: STProfileRM? = null,
    val nextPayment: STStudentPendingPaymentRM? = null,
    val isProfileMissing: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class STStudentAccountViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    private val profileRepository: STProfileRepository,
    private val paymentsRepository: STStudentPaymentsRepository
) : ViewModel() {

    var uiState by mutableStateOf(STStudentAccountUiState())
        private set

    init {
        loadData()
    }

    fun loadData() {
        viewModelScope.launch {
            uiState = uiState.copy(isInProgress = true)
            
            val profileResult = profileRepository.getProfile()
            if (profileResult is DomainResult.Success) {
                uiState = uiState.copy(profile = profileResult.value, isProfileMissing = false)
            } else if (profileResult is DomainResult.Failure) {
                val exception = profileResult.throwable
                if (exception is STProfileApiException && (exception.code == 404 || exception.code == 403)) {
                    uiState = uiState.copy(isProfileMissing = true)
                }
            }

            val seatPaymentsResult = paymentsRepository.getPendingSeatPayments()
            val lockerPaymentsResult = paymentsRepository.getPendingLockerPayments()

            val allPending = mutableListOf<STStudentPendingPaymentRM>()
            if (seatPaymentsResult is DomainResult.Success) allPending.addAll(seatPaymentsResult.value)
            if (lockerPaymentsResult is DomainResult.Success) allPending.addAll(lockerPaymentsResult.value)

            // Simplification: pick the first one or earliest one as "Next Payment"
            val nextPayment = allPending.minByOrNull { it.validTo ?: "" }
            
            uiState = uiState.copy(
                nextPayment = nextPayment,
                isInProgress = false,
                isInitialLoaded = true
            )
        }
    }

    fun onEditClick() {
        appNavigator.tryNavigateToInApp(NavDirectionsStudentApp.ProfileEdit.route)
    }

    fun onSettingsClick() {
        appNavigator.tryNavigateToInApp(NavDirectionsStudentApp.Settings.route)
    }
}
