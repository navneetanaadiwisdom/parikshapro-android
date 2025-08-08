package com.parikshapro.library.ui.shared.office

import android.app.Application
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.di.entries.SharedRepositoryEntryPoint
import com.parikshapro.library.domain.parts.shared.states.rememberActiveOffice
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.ui.sections.office.OfficeSelectorModal
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.AddButtonWidget
import com.parikshapro.library.ui.widgets.pickers.YearPickerWidget
import dagger.hilt.android.EntryPointAccessors
import timber.log.Timber


/**
 * Created by Niraj on 26/06/2025
 */
@Composable
fun OfficeSelector(
    modifier: Modifier = Modifier,
    isSolid: Boolean =true,
    isAddMode: Boolean = true,
    onClickAdd: () -> Unit = {}

) {

    var showOfficeSelectorModal by remember { mutableStateOf(false) }

    val selectedOffice by rememberActiveOffice()


   /* val repo = remember {
        EntryPointAccessors.fromApplication(
            context,
            SharedRepositoryEntryPoint::class.java
        ).sharedRepository()
    }

    var selectedOffice by remember { mutableStateOf<OfficeRM?>(null) }
    LaunchedEffect(Unit) {
        repo.selectedOfficeFlow.collect { office ->
            selectedOffice = office
        }
    }*/

    if(isAddMode && selectedOffice==null){
        AddButtonWidget(
            modifier = modifier,
            label = "Add Office",
            onClick = onClickAdd
        )
    }else {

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
            isSolid = isSolid,
            onClick = {

                showOfficeSelectorModal = true
            }
        )
    }

}



@Preview()
@Composable
fun OfficeSelectorPreview() {


    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        OfficeSelector(
//            modifier = Modifier.height(300.dp),
        )
    }
}