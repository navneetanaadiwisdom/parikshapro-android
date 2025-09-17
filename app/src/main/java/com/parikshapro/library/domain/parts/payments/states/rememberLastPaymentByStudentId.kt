package com.parikshapro.library.domain.parts.payments.states

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import com.parikshapro.library.data.dummy.DummyDataPayment
import com.parikshapro.library.di.entries.OfficesRepositoryEntryPoint
import com.parikshapro.library.di.entries.PaymentsRepositoryEntryPoint
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.payments.PaymentRM
import dagger.hilt.android.EntryPointAccessors
import timber.log.Timber


/**
 * Created by Niraj on 14/07/2025
 */

@Composable
fun rememberLastPaymentByStudentId(
    studentId: Int?,
    paymentType: String? = null,
    initialPayment: PaymentRM? = null,
    optionalPaymentType: Boolean = false
): MutableState<PaymentRM?> {

    val isInPreview = LocalInspectionMode.current
    val paymentState = remember { mutableStateOf(initialPayment) }

    if (!isInPreview) {
        val context = LocalContext.current.applicationContext
        val paymentsRepository = remember {
            EntryPointAccessors.fromApplication(
                context,
                PaymentsRepositoryEntryPoint::class.java
            ).paymentsRepository()
        }
//
//
        LaunchedEffect(studentId, paymentType, optionalPaymentType) {
            Timber.d("#22 rememberLastPaymentByStudentId: ${paymentType}")
            if (studentId != null && (optionalPaymentType || paymentType!=null)) {
                when (val result = paymentsRepository.lastByStudentId(studentId,
                    paymentType)) {
                    is DomainResult.Success -> {
                        paymentState.value = result.value
                    }

                    is DomainResult.Failure -> {
                        paymentState.value = null;
                        Timber.e(
                            result.throwable,
                            "Failed to fetch payment by studentID: $studentId"
                        )
                    }
                }
            }
        }
    }else {
        paymentState.value = DummyDataPayment.PAYMENT
    }

    return paymentState
}