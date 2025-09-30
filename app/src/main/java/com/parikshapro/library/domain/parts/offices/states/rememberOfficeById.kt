package com.parikshapro.library.domain.parts.offices.states

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import com.parikshapro.library.data.dummy.DummyDataOffice
import com.parikshapro.library.data.dummy.DummyDataPayment
import com.parikshapro.library.di.entries.OfficesRepositoryEntryPoint
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.types.offices.OfficeRM
import dagger.hilt.android.EntryPointAccessors
import timber.log.Timber


/**
 * Created by Niraj on 10/07/2025
 */
@Composable
fun rememberOfficeById(officeId: Int?,
                       initialOffice: OfficeRM? = null, allowNullable: Boolean = false): MutableState<OfficeRM?> {


    Timber.d("#allocation rememberOfficeById formState.value.officeId: ${officeId}")
    val isInPreview = LocalInspectionMode.current
    val officeState = remember { mutableStateOf(initialOffice) }

    if (!isInPreview) {
        val context = LocalContext.current.applicationContext
        val officesRepository = remember {
            EntryPointAccessors.fromApplication(
                context,
                OfficesRepositoryEntryPoint::class.java
            ).officeRepository()
        }
//
//
        LaunchedEffect(officeId, allowNullable) {
            if (officeId != null && (officeState.value?.id != officeId || officeState.value==null)) {
                when (val result = officesRepository.byId(officeId)) {
                    is DomainResult.Success -> {
                        officeState.value = result.value
                    }

                    is DomainResult.Failure -> {
                        Timber.e(result.throwable, "Failed to fetch office by ID: $officeId")
                    }
                }
            }else if(allowNullable && officeId==null) {
                officeState.value = null
            }
        }
    }else if(officeId!=null) {
        officeState.value = DummyDataOffice.OFFICE
    }

    return officeState
}