package com.parikshapro.library.domain.parts.shifts.states

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import com.parikshapro.library.data.dummy.DummyDataShift
import com.parikshapro.library.di.entries.ShiftsRepositoryEntryPoint
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.types.shifts.ShiftRM
import dagger.hilt.android.EntryPointAccessors
import timber.log.Timber


/**
 * Created by Niraj on 12/07/2025
 */
@Composable
fun  rememberShiftsByIdStr(shiftIdStr: String?, shifts: List<ShiftRM>, isLocalFirst: Boolean = false): MutableState<List<ShiftRM>> {
    val isInPreview = LocalInspectionMode.current
    val shiftsState = remember { mutableStateOf(shifts) }

    if (!isInPreview) {
        val context = LocalContext.current.applicationContext
        val shiftsRepository = remember {
            EntryPointAccessors.fromApplication(
                context,
                ShiftsRepositoryEntryPoint::class.java
            ).shiftRepository()
        }

        LaunchedEffect(shiftIdStr) {
            if (shiftIdStr?.isNotBlank()==true && shiftsState.value.isEmpty()) {

                val shiftIds = shiftIdStr.split(",").mapNotNull {
                    it.trim().toIntOrNull()
                }

                val loadedShifts = mutableListOf<ShiftRM>()
                for (shiftId in shiftIds) {
                    when (val result = shiftsRepository.byId(shiftId, isLocalFirst = isLocalFirst)) {
                        is DomainResult.Success -> loadedShifts.add(result.value)
                        is DomainResult.Failure -> Timber.e(
                            result.throwable,
                            "Failed to fetch shift by ID: $shiftId"
                        )
                    }
                }
                shiftsState.value = loadedShifts

            }
        }
    }else {
        shiftsState.value = DummyDataShift.SHIFTS
    }

    return shiftsState
}