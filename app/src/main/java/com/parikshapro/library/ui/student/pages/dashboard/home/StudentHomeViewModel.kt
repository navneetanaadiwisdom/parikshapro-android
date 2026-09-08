package com.parikshapro.library.ui.student.pages.dashboard.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.student.payments.STStudentPaymentsRepository
import com.parikshapro.library.types.branch.student.STStudentPendingSeatPaymentRM
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.student.nav.NavDirectionsStudentApp
import dagger.hilt.android.lifecycle.HiltViewModel
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import de.palm.composestateevents.triggered
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Named

/**
 * Created by Niraj Agent on 08-09-2026
 */
data class StudentHomeUiState(
    val isInProgress: Boolean = false,
    val pendingSeatPayments: List<STStudentPendingSeatPaymentRM> = emptyList(),
    val eventSnackbar: StateEventWithContent<String> = consumed()
)

@HiltViewModel
class StudentHomeViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    private val paymentsRepository: STStudentPaymentsRepository
) : ViewModel() {

    var uiState by mutableStateOf(StudentHomeUiState())
        private set

    init {
        loadData()
    }

    fun loadData() {
        viewModelScope.launch {
            uiState = uiState.copy(isInProgress = true)
            val result = paymentsRepository.getPendingSeatPayments()
            uiState = when (result) {
                is DomainResult.Success -> {
                    uiState.copy(
                        isInProgress = false,
                        pendingSeatPayments = result.value
                    )
                }
                is DomainResult.Failure -> {
                    uiState.copy(
                        isInProgress = false,
                        eventSnackbar = triggered(result.throwable?.message ?: "Failed to load payments")
                    )
                }
            }
        }
    }

    fun onJoinNewSpace() {
        appNavigator.tryNavigateToInApp(NavDirectionsStudentApp.JoinLibrary.route)
    }

    fun onSeeAllPendingSeatPayments() {
        appNavigator.tryNavigateToInApp(NavDirectionsStudentApp.PendingSeatPayment.route)
    }

    fun onConsumedEventSnackbar() {
        uiState = uiState.copy(eventSnackbar = consumed())
    }
}
