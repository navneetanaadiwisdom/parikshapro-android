package com.parikshapro.library.domain.parts.shared.states

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import com.parikshapro.library.data.dummy.DummyDataOffice
import com.parikshapro.library.data.dummy.DummyDataShared
import com.parikshapro.library.data.remote.api.parts.dasboard.dto.DashboardQueryDto
import com.parikshapro.library.di.entries.SharedRepositoryEntryPoint
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.types.dashboard.DashboardRM
import com.parikshapro.library.types.offices.OfficeRM
import dagger.hilt.android.EntryPointAccessors
import timber.log.Timber


/**
 * Created by Niraj on 31-07-2025
 */
@Composable
fun rememberDashboardByQuery(
    office: OfficeRM?,
    year: Int? = null,
    shiftIds: List<Int>? = null,
    forShifts: Boolean = false,
    month: Int? = null
): MutableState<DashboardRM?> {

    val isInPreview = LocalInspectionMode.current


    if (isInPreview) {
        return remember { mutableStateOf(DummyDataShared.DASHBOARD) }

    }


    val context = LocalContext.current.applicationContext
    val sharedRepository = remember {
        EntryPointAccessors.fromApplication(
            context,
            SharedRepositoryEntryPoint::class.java
        ).sharedRepository()
    }


//    val selectedOffice by sharedRepository.selectedOfficeFlow.collectAsState(initial = null)


    /*return produceState<DashboardRM?>(initialValue = null, selectedOffice, year, month, forShifts) {
        selectedOffice?.let { office ->
            val result = sharedRepository.dashboardDetails(
                DashboardQueryDto(
                    year = year,
                    month = month,
                    officeId = office.id,
                    shiftIds = if (forShifts) office.shifts?.map { it.id } else null
                )
            )
            value = if (result is DomainResult.Success) result.value else null
        }
    }*/

    val dashboardState = remember { mutableStateOf<DashboardRM?>(null) }


    val officeId = office?.id;
    Timber.d("#homeDashboard rememberDashboardByQuery ${officeId}, ${year}, $forShifts, $month, " +
            "$shiftIds")

    LaunchedEffect(officeId, year, forShifts, month, shiftIds) {
        officeId?.let { it ->

            Timber.d("#homeDashboard rememberDashboardByQuery apiCall ${it} $shiftIds")

            val result = sharedRepository.dashboardDetails(
                DashboardQueryDto(
                    year = year,
                    month = month,
                    officeId = it,
                    shiftIds = if (forShifts && !shiftIds.isNullOrEmpty()) shiftIds else if (forShifts) office?.shifts?.map { (id) -> id } else null
                )
            )
            if (result is DomainResult.Success) {
                dashboardState.value = result.value
            } else {
                dashboardState.value = null
            }
        }
    }


    return dashboardState
}