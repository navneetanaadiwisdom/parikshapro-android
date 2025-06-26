package com.parikshapro.library.ui.shared.office

import android.app.Application
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.parikshapro.library.di.entries.SharedRepositoryEntryPoint
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.ui.sections.office.OfficeSelectorModal
import dagger.hilt.android.EntryPointAccessors
import timber.log.Timber


/**
 * Created by Niraj on 26/06/2025
 */
@Composable
fun OfficeSelector(
    modifier: Modifier = Modifier,
    isSolid: Boolean =false
) {

    var showOfficeSelectorModal by remember { mutableStateOf(false) }


    val context = LocalContext.current.applicationContext as Application

    val repo = remember {
        EntryPointAccessors.fromApplication(
            context,
            SharedRepositoryEntryPoint::class.java
        ).getRepo()
    }

    var selectedOffice by remember { mutableStateOf<OfficeRM?>(null) }
    LaunchedEffect(Unit) {
        repo.selectedOfficeFlow.collect { office ->
            selectedOffice = office
        }
    }

    if (showOfficeSelectorModal) {
        OfficeSelectorModal(
            dismissTouchOutside = {
                Timber.d("Dismiss called")
                showOfficeSelectorModal = false
//                    showSearchFriendsDialog =false
            },

            onDone = {

                showOfficeSelectorModal = false
            }
        )
    }

    OfficeSelectorButton(
        modifier = modifier,
        selectedOffice,
        onClick = {

            showOfficeSelectorModal = true
        }
    )

}