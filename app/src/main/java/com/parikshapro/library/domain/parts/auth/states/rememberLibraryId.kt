package com.parikshapro.library.domain.parts.auth.states

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import com.parikshapro.library.data.dummy.DummyDataPayment
import com.parikshapro.library.data.dummy.DummyDataShared
import com.parikshapro.library.di.entries.PaymentsRepositoryEntryPoint
import com.parikshapro.library.di.entries.SharedRepositoryEntryPoint
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.types.payments.PaymentRM
import dagger.hilt.android.EntryPointAccessors
import timber.log.Timber


/**
 * Created by Niraj on 05-08-2025
 */
@Composable
fun rememberLibraryId(
): MutableState<String?> {

    val isInPreview = LocalInspectionMode.current
    val paymentState = remember { mutableStateOf<String?>(null) }

    if (isInPreview) {
        return remember { mutableStateOf(DummyDataShared.TENANT_ID) }

    }
    val context = LocalContext.current.applicationContext
    val sharedRepository = remember {
        EntryPointAccessors.fromApplication(
            context,
            SharedRepositoryEntryPoint::class.java
        ).sharedRepository()
    }
//
//
    LaunchedEffect(Unit) {

        paymentState.value = sharedRepository.getTenantId()

    }


    return paymentState
}