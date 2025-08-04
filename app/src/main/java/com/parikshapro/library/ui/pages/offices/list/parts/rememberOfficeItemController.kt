package com.parikshapro.library.ui.pages.offices.list.parts

import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import com.parikshapro.library.di.entries.SeatAllocationEntryPoint
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.ui.pages.shifts.list.parts.ShiftItemController
import dagger.hilt.android.EntryPointAccessors
import kotlinx.coroutines.launch


/**
 * Created by Niraj on 04-08-2025
 */

data class OfficeItemController(
    val tryCheckDelete: () -> Unit = {},
    val confirmDelete: () -> Unit ={},
    val cancel: () -> Unit ={},
    val isChecking: State<Boolean>,
    val forDeleteDialog: State<Boolean>,
    val cantDeleteDialog: State<Boolean>
)

@Composable
fun rememberOfficeItemController(
    office: OfficeRM,
    onDelete: (OfficeRM) -> Unit
): OfficeItemController {
    val scope = rememberCoroutineScope()
    val forDeleteDialog = remember { mutableStateOf(false) }
    val cantDeleteDialog = remember { mutableStateOf(false) }
    val isChecking = remember { mutableStateOf(false) }
    val isInPreview = LocalInspectionMode.current


    if (isInPreview) {
        return remember(office.id) {
            OfficeItemController(
                isChecking = isChecking,
                forDeleteDialog = forDeleteDialog,// mutableStateOf(true),
                cantDeleteDialog = cantDeleteDialog
            )
        }

    }
    val context = LocalContext.current.applicationContext
   /* val seatAllocationRepository = remember {
        EntryPointAccessors.fromApplication(
            context,
            SeatAllocationEntryPoint::class.java
        ).seatAllocationsRepository()
    }*/

    fun tryDelete() {
        scope.launch {


//            isChecking.value = true

            if(!office.shifts.isNullOrEmpty()){
                cantDeleteDialog.value = true
            }else {
                forDeleteDialog.value = true
            }



        }
    }

    fun confirmDelete() {
        scope.launch {
            forDeleteDialog.value = false
            cantDeleteDialog.value = false
            onDelete(office)
        }
    }

    fun cancel() {
        scope.launch {
            forDeleteDialog.value = false
            cantDeleteDialog.value = false
        }
    }

    return remember(office.id) {
        OfficeItemController(
            tryCheckDelete = ::tryDelete,
            confirmDelete = ::confirmDelete,
            cancel = ::cancel,
            isChecking = isChecking,
            forDeleteDialog = forDeleteDialog,
            cantDeleteDialog = cantDeleteDialog
        )
    }
}