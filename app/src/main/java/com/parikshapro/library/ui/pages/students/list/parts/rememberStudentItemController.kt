package com.parikshapro.library.ui.pages.students.list.parts

import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.ui.pages.offices.list.parts.OfficeItemController
import kotlinx.coroutines.launch
import timber.log.Timber


/**
 * Created by Niraj on 05-08-2025
 */

data class StudentItemController(
    val tryCheckDelete: () -> Unit = {},
    val confirmDelete: () -> Unit ={},
    val cancel: () -> Unit ={},
    val isChecking: State<Boolean>,
    val forDeleteDialog: State<Boolean>,
    val warnForAllocationDeleteDialog: State<Boolean>
)

@Composable
fun  rememberStudentItemController(student: StudentRM,
                                   onDelete: (StudentRM) -> Unit
) : StudentItemController {

    val scope = rememberCoroutineScope()
    val forDeleteDialog = remember { mutableStateOf(false) }
    val warnForAllocationDeleteDialog = remember { mutableStateOf(false) }
    val isChecking = remember { mutableStateOf(false) }
    val isInPreview = LocalInspectionMode.current


    if (isInPreview) {
        return remember(student.id) {
            StudentItemController(
                isChecking = isChecking,
                forDeleteDialog = forDeleteDialog,// mutableStateOf(true),
                warnForAllocationDeleteDialog = warnForAllocationDeleteDialog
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


            Timber.d("#2650 tryDelete : ${student}")


//            isChecking.value = true

            if((student.seatAllocation!=null && student.seatAllocation.isActive)){
                warnForAllocationDeleteDialog.value = true
            }else {
                forDeleteDialog.value = true
            }



        }
    }

    fun confirmDelete() {
        scope.launch {
            forDeleteDialog.value = false
            warnForAllocationDeleteDialog.value = false
            onDelete(student)
        }
    }

    fun cancel() {
        scope.launch {
            forDeleteDialog.value = false
            warnForAllocationDeleteDialog.value = false
        }
    }

    return remember(student) {
        StudentItemController(
            tryCheckDelete = ::tryDelete,
            confirmDelete = ::confirmDelete,
            cancel = ::cancel,
            isChecking = isChecking,
            forDeleteDialog = forDeleteDialog,
            warnForAllocationDeleteDialog = warnForAllocationDeleteDialog
        )
    }
}