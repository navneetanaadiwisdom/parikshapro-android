package com.parikshapro.library.ui.pages.shifts.list.parts

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import com.parikshapro.library.types.shifts.ShiftRM
import kotlinx.coroutines.launch

import androidx.compose.runtime.State
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import com.parikshapro.library.data.dummy.DummyDataShared
import com.parikshapro.library.di.entries.SeatAllocationEntryPoint
import com.parikshapro.library.di.entries.SharedRepositoryEntryPoint
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.types.offices.OfficeRM
import dagger.hilt.android.EntryPointAccessors


/**
 * Created by Niraj on 03-08-2025
 */

data class ShiftItemController(
    val tryCheckDelete: () -> Unit = {},
    val confirmDelete: () -> Unit ={},
    val cancel: () -> Unit ={},
    val isChecking: State<Boolean>,
    val forDeleteDialog: State<Boolean>,
    val cantDeleteDialog: State<Boolean>
)

@Composable
fun rememberShiftItemController(
    shift: ShiftRM,
    office: OfficeRM? = null,
    onDelete: (ShiftRM) -> Unit
): ShiftItemController {
    val scope = rememberCoroutineScope()
    val forDeleteDialog = remember { mutableStateOf(false) }
    val cantDeleteDialog = remember { mutableStateOf(false) }
    val isChecking = remember { mutableStateOf(false) }
    val isInPreview = LocalInspectionMode.current


    if (isInPreview) {
        return remember(shift.id) {
            ShiftItemController(
                isChecking = isChecking,
                forDeleteDialog = forDeleteDialog,// mutableStateOf(true),
                cantDeleteDialog = cantDeleteDialog
            )
        }

    }
    val context = LocalContext.current.applicationContext
    val seatAllocationRepository = remember {
        EntryPointAccessors.fromApplication(
            context,
            SeatAllocationEntryPoint::class.java
        ).seatAllocationsRepository()
    }

    fun tryDelete() {
        scope.launch {

            if(office==null){
                return@launch
            }
            isChecking.value = true


            val isAssignedResult = seatAllocationRepository.isAssigned(office.id,shift.id) // internal call
            isChecking.value = false

            if (isAssignedResult is DomainResult.Success ) {

                if(isAssignedResult.value){
                    cantDeleteDialog.value = true
                }else {
                    forDeleteDialog.value = true
                }

            }
        }
    }

    fun confirmDelete() {
        scope.launch {
            forDeleteDialog.value = false
            cantDeleteDialog.value = false
            onDelete(shift)
        }
    }

    fun cancel() {
        scope.launch {
            forDeleteDialog.value = false
            cantDeleteDialog.value = false
        }
    }

    return remember(shift.id) {
        ShiftItemController(
            tryCheckDelete = ::tryDelete,
            confirmDelete = ::confirmDelete,
            cancel = ::cancel,
            isChecking = isChecking,
            forDeleteDialog = forDeleteDialog,
            cantDeleteDialog = cantDeleteDialog
        )
    }
}