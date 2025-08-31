package com.parikshapro.library.domain.parts.shifts.states

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import com.parikshapro.library.di.entries.OfficesRepositoryEntryPoint
import com.parikshapro.library.di.entries.ShiftsRepositoryEntryPoint
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.types.shifts.ShiftRM
import dagger.hilt.android.EntryPointAccessors
import timber.log.Timber


/**
 * Created by Niraj on 23-07-2025
 */
@Composable
fun rememberShiftById(shiftId: Int?,
                        initialShift: ShiftRM? = null,
                      isLocalFirst: Boolean = false
                      ): MutableState<ShiftRM?> {

    val isInPreview = LocalInspectionMode.current
    val shiftState = remember { mutableStateOf(initialShift) }

    if (!isInPreview) {
        val context = LocalContext.current.applicationContext
        val shiftsRepository = remember {
            EntryPointAccessors.fromApplication(
                context,
                ShiftsRepositoryEntryPoint::class.java
            ).shiftRepository()
        }
//
//
        LaunchedEffect(shiftId) {
            if (shiftId != null && shiftState.value == null) {
                when (val result = shiftsRepository.byId(shiftId, isLocalFirst = isLocalFirst)) {
                    is DomainResult.Success -> {
                        shiftState.value = result.value
                    }

                    is DomainResult.Failure -> {
                        Timber.e(result.throwable, "Failed to fetch office by ID: $shiftId")
                    }
                }
            }
        }
    }

    return shiftState
}