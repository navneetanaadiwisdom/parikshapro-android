package com.parikshapro.library.ui.pages.students.list.parts

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.InlineTextContent
import androidx.compose.foundation.text.appendInlineContent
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.Placeholder
import androidx.compose.ui.text.PlaceholderVerticalAlign
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.parikshapro.library.data.dummy.DummyDataOffice
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.ui.pages.offices.list.parts.OfficeItemAlerts
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.AlertNoButton
import com.parikshapro.library.ui.widgets.buttons.AlertOkButton
import com.parikshapro.library.ui.widgets.chips.SuggestionChipWidget


/**
 * Created by Niraj on 05-08-2025
 */
@Composable
fun StudentItemAlerts(
    student: StudentRM,
    forDelete: Boolean = false,
    warnForAllocationDelete: Boolean = false,
    onClickDelete: () -> Unit = {}, onClickCancel: () -> Unit = {},
    onClickWarningConfirm: () -> Unit = {},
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
            title = { Text("Delete Confirmation") },
            text = {
                Column {
                    SuggestionChipWidget(
                        modifier = Modifier.align(Alignment.CenterHorizontally),
                        label = student.getFirstAndLastName(),
                        primaryColor = MaterialTheme.colorScheme.primary,

                        onClick = {}
                    )
                    Text(
                        "Will be deregistered from Library, Are you sure?",
                        style = TdResTextStyles.p1
                    )


                }
            }
        )
    } else if (warnForAllocationDelete) {
        AlertDialog(
            onDismissRequest = onClickCancel,
            confirmButton = {
                AlertOkButton(
                    label = "Continue",
                    onClick = onClickWarningConfirm
                )
            },
            dismissButton = {
                AlertNoButton(
                    label = "Cancel",
                    onClick = onClickCancel
                )
            },
            title = { Text("Delete Confirmation") },
            text = {
                Column {


                    val inlineContent = mapOf(
                        student.getFirstAndLastName() to InlineTextContent(
                            Placeholder(
                                width = 106.sp,
                                height = 24.sp,
                                placeholderVerticalAlign = PlaceholderVerticalAlign.TextCenter
                            )
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(MaterialTheme.colorScheme.primary.copy(0.3f),
                                        shape = RoundedCornerShape(8.dp))
                                    .border(1.dp, MaterialTheme.colorScheme.onSurface.copy(0.5f),
                                        shape = RoundedCornerShape(8.dp))
                                    .padding(horizontal = 4.dp, vertical = 2.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(student.getFirstAndLastName(),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                   style = TdResTextStyles.p2)
                            }
                        }
                    )
                    Text(
                        text = buildAnnotatedString {

                            appendInlineContent(
                                student.getFirstAndLastName(), "[${student.getFirstAndLastName()}]"
                            )
                            append(" have following allocation, Want to Delete press continue!")
                        }, style = TdResTextStyles.p1,
                        inlineContent = inlineContent
                    )
                    /*Text(buildAnnotatedString {

                        withStyle(
                            SpanStyle(

//                                color = ,
                                background = MaterialTheme.colorScheme.primary.copy(0.3f),
                                fontWeight = FontWeight.Medium
                            )
                        ) {
                            append(student.getFirstAndLastName())
                        }

                        append(" have following allocation, Want to Delete press continue!")
                    }, style = TdResTextStyles.p1)*/

                    SuggestionChipWidget(
                        modifier = Modifier.align(Alignment.CenterHorizontally),
                        label = student.seatAllocation?.seatNumber.toString(),
                        primaryColor = TdResColors.StateRed,

                        onClick = {}
                    )
                }
            }
        )
    }
}

@Preview(
    widthDp = 400
)
@Composable
fun StudentItemAlertsPreview() {


    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            StudentItemAlerts(
                student = DummyDataStudent.STUDENT,
                forDelete = true
            )
            /*StudentItemAlerts(
                shift = DummyDataStudent.SHIFTS.first(),
                cantDelete =  true
            )*/
        }

    }
}

@Preview(
    widthDp = 400
)
@Composable
fun StudentItemAlertsPreview2() {


    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            StudentItemAlerts(
                student = DummyDataStudent.STUDENT,
                warnForAllocationDelete = true
            )
            /*StudentItemAlerts(
                shift = DummyDataStudent.SHIFTS.first(),
                cantDelete =  true
            )*/
        }

    }
}