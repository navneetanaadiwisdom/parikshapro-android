package com.parikshapro.library.domain.parts.shared.states

import android.app.Application
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import com.parikshapro.library.data.dummy.DummyDataOffice
import com.parikshapro.library.data.dummy.DummyDataShared
import com.parikshapro.library.di.entries.SharedRepositoryEntryPoint
import com.parikshapro.library.types.offices.OfficeRM
import dagger.hilt.android.EntryPointAccessors


/**
 * Created by Niraj on 31-07-2025
 */
@Composable
fun rememberActiveOffice(): MutableState<OfficeRM?> {


    val isInPreview = LocalInspectionMode.current
    val selectedOfficeState = remember { mutableStateOf<OfficeRM?>(null) }

    if (!isInPreview) {
        val context = LocalContext.current.applicationContext as Application

        val repo = remember {
            EntryPointAccessors.fromApplication(
                context,
                SharedRepositoryEntryPoint::class.java
            ).sharedRepository()
        }


        LaunchedEffect(Unit) {
            repo.selectedOfficeFlow.collect { office ->
                selectedOfficeState.value = office
            }
        }
    }else {
        selectedOfficeState.value = DummyDataOffice.OFFICE
    }

    return selectedOfficeState
}