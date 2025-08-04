package com.parikshapro.library.ui.pages.offices.list.parts

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.SuggestionChipDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.data.dummy.DummyDataOffice
import com.parikshapro.library.data.dummy.DummyDataShift
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.ui.pages.shifts.list.parts.ShiftItemAlerts
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.AlertNoButton
import com.parikshapro.library.ui.widgets.buttons.AlertOkButton


/**
 * Created by Niraj on 04-08-2025
 */
@Composable
fun OfficeItemAlerts (office: OfficeRM,
    forDelete: Boolean = false,
    cantDelete: Boolean = false, onClickDelete: () -> Unit = {}, onClickCancel: () -> Unit = {}
    ) {

        if (forDelete) {
            AlertDialog(
                onDismissRequest = onClickCancel,
                confirmButton = {

                    AlertOkButton(
                        label = "Delete",
                        onClick = onClickDelete
                    )

                },
                dismissButton = {
                    AlertNoButton(
                        label = "Cancel",
                        onClick = onClickCancel
                    )
                },
                title = { Text("Delete Shift") },
                text = {
                    Column {
                        Text(" Are you sure you want to delete it?")

                        SuggestionChip(

                            modifier =Modifier.align(Alignment.CenterHorizontally),
                            onClick = {},
                            colors = SuggestionChipDefaults.suggestionChipColors(

                                containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f),

                                labelColor = TdResColors.blendColors(
                                    MaterialTheme.colorScheme.onSurface.copy(0.8f),
                                    MaterialTheme.colorScheme.primary
                                ),
//            disabledLabelColor = MaterialTheme.colorScheme.onSurface,

                            ),


                            shape = RoundedCornerShape(12.dp),
//                        border = FilterChipDefaults.filterChipBorder(
//                            selected = selected,
//                            enabled = enabled,
//
//
//                            borderColor = colorPrimary.copy(alpha = 0.6f)
//                        ),
                            label = {
                                Text(office.name?:"", style = TdResTextStyles.h6Medium)
                            },

                            )
                    }}
            )
        }else if(cantDelete) {
            AlertDialog(
                onDismissRequest = onClickCancel,
                confirmButton = {

                    AlertOkButton(
                        label = "OK",
                        onClick = onClickCancel
                    )

                },
//            dismissButton = {
//                AlertNoButton(
//                    label = "Cancel",
//                    onClick = onClickCancel
//                )
//            },
                title = { Text("Can't Delete") },
                text = { Text("${office.name?:""} Tyt1 Office have Assigned Shift. Please Delete Shift First.") }
            )
        }
    }

    @Preview(
        widthDp = 400
    )
    @Composable
    fun OfficeItemAlertsPreview() {


        val snackbarHostState = remember { SnackbarHostState() }
        ParikshaProLibraryTheme(
            darkTheme = true,

            dynamicColor = false,
        ) {

            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OfficeItemAlerts(
                    office = DummyDataOffice.OFFICE,
                    forDelete =  true
                )
                /*ShiftItemAlerts(
                    shift = DummyDataShift.SHIFTS.first(),
                    cantDelete =  true
                )*/
            }

        }
    }