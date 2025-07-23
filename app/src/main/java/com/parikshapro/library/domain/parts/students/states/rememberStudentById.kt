package com.parikshapro.library.domain.parts.students.states

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import com.parikshapro.library.data.dummy.DummyDataOffice
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.di.entries.StudentsRepositoryEntryPoint
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.types.students.StudentRM
import dagger.hilt.android.EntryPointAccessors
import timber.log.Timber


/**
 * Created by Niraj on 23-07-2025
 */
@Composable
fun rememberStudentById(studentId: Int?,
                          initialShift: StudentRM? = null): MutableState<StudentRM?> {

    val isInPreview = LocalInspectionMode.current
    val studentState = remember { mutableStateOf(initialShift) }

    if (!isInPreview) {
        val context = LocalContext.current.applicationContext
        val studentsRepository = remember {
            EntryPointAccessors.fromApplication(
                context,
                StudentsRepositoryEntryPoint::class.java
            ).studentsRepository()
        }
//
//
        LaunchedEffect(studentId) {
            if (studentId != null && studentState.value == null) {
                when (val result = studentsRepository.byId(studentId, isLocalFirst = true)) {
                    is DomainResult.Success -> {
                        studentState.value = result.value
                    }

                    is DomainResult.Failure -> {
                        Timber.e(result.throwable, "Failed to fetch office by ID: $studentId")
                    }
                }
            }
        }
    }else if(studentId!=null) {
        studentState.value = DummyDataStudent.STUDENT
    }

    return studentState
}