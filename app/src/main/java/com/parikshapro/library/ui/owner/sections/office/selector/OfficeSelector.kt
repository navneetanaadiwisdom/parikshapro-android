package com.parikshapro.library.ui.owner.sections.office.selector

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.parikshapro.library.domain.owner.states.rememberOWActiveOffice
import com.parikshapro.library.ui.sections.office.selector.OfficeSelectorModal
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.AddButtonWidget
import timber.log.Timber


/**
 * Created by Niraj on 26/06/2025
 */
@Composable
fun OfficeSelector(
    modifier: Modifier = Modifier,
    isSolid: Boolean =true,
    isAddMode: Boolean = true,
    isMock: Boolean = false,
    colorPrimary: Color = MaterialTheme.colorScheme.primary,
    onClickAdd: () -> Unit = {}

) {

    var showOfficeSelectorModal by remember { mutableStateOf(false) }

    val selectedOffice by rememberOWActiveOffice(isMock = isMock)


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
                isMock = isMock,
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
            colorPrimary = colorPrimary,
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