package com.parikshapro.library.ui.owner.pages.dashboard.home.parts.pending

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import com.parikshapro.library.di.entries.PaymentsRepositoryEntryPoint
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.parts.payments.PaymentsRepository
import com.parikshapro.library.types.dashboard.StudentPendingPaymentRM
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.utils.UtilDate
import dagger.hilt.android.EntryPointAccessors
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import java.util.Date

/**
 * Created by Niraj on 09-06-2026
 */

data class StudentsLockerPendingPaymentsState(
    val entities: List<StudentPendingPaymentRM> = emptyList(),
    val totalDue: Double? = null,
    val dueDate: Date = UtilDate.getUpcomingDueDate(),
    val selectedOffice: OfficeRM? = null,
    val isLoading: Boolean = false
) {
    fun getDueDateFormatted(): String = UtilDate.formatJsDate(dueDate)
}

class StudentsLockerPendingPaymentsController(
    private val paymentsRepository: PaymentsRepository?,
    private val scope: CoroutineScope
) {
    var state by mutableStateOf(StudentsLockerPendingPaymentsState())
        private set

    fun onFilterDueDateChange(dueDate: Date) {
        state = state.copy(dueDate = dueDate)
        loadData()
    }

    fun onFilterOfficeChange(office: OfficeRM?) {
        state = state.copy(selectedOffice = office)
        loadData()
    }

    fun loadData() {
        if (paymentsRepository == null) return
        scope.launch {
            state = state.copy(isLoading = true)
            val result = paymentsRepository.getStudentsLockerPendingFirstPage(
                dueDate = state.getDueDateFormatted(),
                officeId = state.selectedOffice?.id
            )
            state = if (result is DomainResult.Success) {
                state.copy(
                    entities = result.value.data,
                    totalDue = result.value.total,
                    isLoading = false
                )
            } else {
                state.copy(
                    entities = emptyList(),
                    totalDue = null,
                    isLoading = false
                )
            }
        }
    }
}

@Composable
fun rememberStudentsLockerPendingPaymentsController(): StudentsLockerPendingPaymentsController {
    val scope = rememberCoroutineScope()
    val isInPreview = LocalInspectionMode.current

    val context = LocalContext.current.applicationContext

    val controller = if (isInPreview) {
        // Simple mock for preview
        remember {
            StudentsLockerPendingPaymentsController(null, scope)
        }
    } else {
        val paymentsRepository = remember {
            EntryPointAccessors.fromApplication(
                context,
                PaymentsRepositoryEntryPoint::class.java
            ).paymentsRepository()
        }

        remember {
            StudentsLockerPendingPaymentsController(paymentsRepository, scope)
        }
    }

    // Load initial data
    LaunchedEffect(controller) {
        if (!isInPreview) {
            controller.loadData()
        }
    }

    return controller
}
