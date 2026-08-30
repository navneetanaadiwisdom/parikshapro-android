package com.parikshapro.library.domain.owner.states

import android.app.Application
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import com.parikshapro.library.data.dummy.branch.owner.OWDummyDataOffice
import com.parikshapro.library.di.entries.OWSharedRepositoryEntryPoint
import com.parikshapro.library.di.entries.SharedRepositoryEntryPoint
import com.parikshapro.library.types.offices.OfficeRM
import dagger.hilt.android.EntryPointAccessors
import kotlinx.coroutines.flow.collect

/**
 * Created by Niraj Agent on 28-08-2026
 */
@Composable
fun rememberOWActiveOffice(isMock: Boolean? = null): MutableState<OfficeRM?> {

    val isInPreview = LocalInspectionMode.current
    if (isInPreview) return remember { mutableStateOf(OWDummyDataOffice.OFFICE) }

    val context = LocalContext.current.applicationContext as Application
    
    val entryPoint = remember {
        object {
//            val pref = EntryPointAccessors.fromApplication(context, PreferenceStorageEntryPoint::class.java)
            val real = EntryPointAccessors.fromApplication(context, SharedRepositoryEntryPoint::class.java)
            val mock = EntryPointAccessors.fromApplication(context, OWSharedRepositoryEntryPoint::class.java)
        }
    }

//    val isMockFromStorage by entryPoint.pref.preferenceStorage().isMockMode.collectAsState(initial = true)
//
//    val activeIsMock = isMock ?: isMockFromStorage
    val selectedOfficeState = remember { mutableStateOf<OfficeRM?>(null) }

    LaunchedEffect(isMock) {
        if (isMock == true) {
            entryPoint.mock.owMockSharedRepository().selectedOfficeFlow.collect { office ->
                selectedOfficeState.value = office
            }
        } else {
            entryPoint.real.sharedRepository().selectedOfficeFlow.collect { office ->
                selectedOfficeState.value = office
            }
        }
    }

    return selectedOfficeState
}
