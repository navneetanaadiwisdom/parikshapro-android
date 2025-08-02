package com.parikshapro.library.ui.pages.shifts.list.parts

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.tooling.preview.Preview
import com.parikshapro.library.data.dummy.DummyDataShift
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme


/**
 * Created by Niraj on 03-08-2025
 */
@Composable
fun ShiftItemAlerts(
    forDelete: Boolean = false,

    cantDelete: Boolean = false, onClickDelete: () -> Unit = {}, onClickCancel: () -> Unit = {}
) {

    if (forDelete) {
        AlertDialog(
            onDismissRequest = onClickCancel,
            confirmButton = {
                TextButton(onClick = onClickDelete) {
                    Text("Delete", )
                }
            },
            dismissButton = {
                TextButton(onClick = onClickCancel) {
                    Text("Cancel")
                }
            },
            title = { Text("Delete Shift") },
            text = { Text("This shift is currently assigned. Are you sure you want to delete it?") }
        )
    }else if(cantDelete) {

    }
}

@Preview()
@Composable
fun ShiftItemAlertsPreview() {


    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {
        ShiftItemAlerts(
            forDelete =  true
        )
    }
}