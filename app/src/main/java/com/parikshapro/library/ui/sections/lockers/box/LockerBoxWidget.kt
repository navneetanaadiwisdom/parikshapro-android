package com.parikshapro.library.ui.sections.lockers.box

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.parikshapro.library.R
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.seats.box.SeatBoxWidget
import com.parikshapro.library.ui.sections.seats.box.SeatVisualState
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import timber.log.Timber
import kotlin.Boolean


/**
 * Created by Niraj on 27-08-2025
 */
@Composable
fun LockerBoxWidget(
    lockerNumber: Int = 0,
    lockerState: LockerVisualState,
    enabled: Boolean = false,
    onClick: (() -> Unit)? = null,
    lockerSize: Dp = 48.dp,
    hasAlert: Boolean = false,
    onAlert: (() -> Unit) = {},
) {
    val backgroundColor = when (lockerState) {
        LockerVisualState.AVAILABLE -> TdResColors.ParikshaProGreen40 // Green
        LockerVisualState.ALLOCATED -> MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f)// Grey
        LockerVisualState.SELECTED -> MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)
        LockerVisualState.DiSABLED -> TdResColors.ParikshaProGreen40.copy(alpha = 0.2f)
    }

//    val borderColor = if (lockerState == LockerVisualState.SELECTED) MaterialTheme.colorScheme.primary else Color.Transparent

    val borderColor =
        if (lockerState == LockerVisualState.SELECTED) MaterialTheme.colorScheme.primary
        else if (hasAlert) when (lockerState) {
            LockerVisualState.ALLOCATED -> TdResColors.StateSand
            LockerVisualState.AVAILABLE -> TdResColors.ParikshaProYellow
            LockerVisualState.DiSABLED -> TdResColors.ParikshaProYellow.copy(0.3f)
            else -> Color.Transparent
        } else Color.Transparent


    Box(
        modifier = Modifier
            .size(lockerSize)
            .border(BorderStroke(1.dp, borderColor), RoundedCornerShape(12.dp))
            .background(backgroundColor, RoundedCornerShape(12.dp))
            .then(
                if (onClick != null && enabled) Modifier.clickable(enabled = enabled) {
                    Timber.d("LockerBoxWidget onClick: lockerNumber=$lockerNumber")
                    onClick.invoke()
                } else Modifier.clickable(enabled = !enabled && hasAlert) {
                    Timber.d("LockerBoxWidget onAlert: lockerNumber=$lockerNumber")
                    onAlert.invoke()
                }
            ),
//        .then(
//
//            if (onClick == null) Modifier else Modifier
//                .clickable(enabled = enabled, onClick = onClick)
//        ),
//    .clickable(enabled = enabled, onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = lockerNumber.toString(),
            color = when (lockerState) {
                LockerVisualState.AVAILABLE -> Color.White
                LockerVisualState.DiSABLED -> MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
                else -> MaterialTheme.colorScheme.onSurface
            },
            style = TdResTextStyles.h5
        )

        // Small Dot (Top-right)
        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(12.dp)
                .size(2.dp)
                .background(
                    color = when (lockerState) {
                        LockerVisualState.ALLOCATED -> Color.Red
                        LockerVisualState.SELECTED -> MaterialTheme.colorScheme.primary
                        LockerVisualState.DiSABLED -> MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
                        else -> Color.White
                    },
                    shape = CircleShape
                )
        )


        // Alert indicator (Top-left)

        if (hasAlert)
            Box(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .background(
                        color = when (lockerState) {
                            LockerVisualState.ALLOCATED -> TdResColors.StateSand
                            LockerVisualState.SELECTED -> MaterialTheme.colorScheme.primary
                            LockerVisualState.AVAILABLE -> TdResColors.ParikshaProYellow
                            LockerVisualState.DiSABLED -> TdResColors.ParikshaProYellow.copy(0.3f)
                            else -> Color.White
                        },
                        shape = RoundedCornerShape(topStart = 12.dp, bottomEnd = 8.dp)
                    )

                    .padding(2.dp)

//                .size(18.dp)

            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_if_alert_danger),
                    contentDescription = null,
                    tint = when (lockerState) {
                        LockerVisualState.DiSABLED -> TdResColors.ParikshaProGreen10
                        LockerVisualState.ALLOCATED -> Color.Black
                        LockerVisualState.AVAILABLE -> TdResColors.ParikshaProGreen20
                        else -> Color.White
                    },
                    modifier = Modifier.size(14.dp)
                )
            }
    }
}


@Preview()
@Composable
fun LockerBoxWidgetPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    val student = DummyDataStudent.STUDENT
    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)) {
            LockerBoxWidget(
                lockerState = LockerVisualState.SELECTED,

                )
            LockerBoxWidget(
                lockerState = LockerVisualState.ALLOCATED,

                )
            LockerBoxWidget(
                lockerState = LockerVisualState.AVAILABLE,

                )
            LockerBoxWidget(
                lockerState = LockerVisualState.DiSABLED,

                )

        }
    }
}


@Preview()
@Composable
fun LockerBoxAlertWidgetPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    val student = DummyDataStudent.STUDENT
    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)) {

            LockerBoxWidget(
                lockerState = LockerVisualState.SELECTED,
                hasAlert = true
            )
            LockerBoxWidget(
                lockerState = LockerVisualState.ALLOCATED,
                hasAlert = true
            )
            LockerBoxWidget(
                lockerState = LockerVisualState.AVAILABLE,
                hasAlert = true
            )
            LockerBoxWidget(
                lockerState = LockerVisualState.DiSABLED,
                hasAlert = true
            )


        }
    }
}