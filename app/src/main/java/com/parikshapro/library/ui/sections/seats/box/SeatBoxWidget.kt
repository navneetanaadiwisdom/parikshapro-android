package com.parikshapro.library.ui.sections.seats.box

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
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
import com.parikshapro.library.ui.sections.lockers.box.LockerVisualState
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import timber.log.Timber


/**
 * Created by Niraj on 19-07-2025
 */
@Composable
fun SeatBoxWidget(
    seatNumber: Int = 0,
    seatState: SeatVisualState,
    enabled: Boolean = false,
    onClick: (() -> Unit)? = null,
    seatSize: Dp = 48.dp,
    hasAlert: Boolean = false,
    onAlert: (() -> Unit) = {},
) {
    val backgroundColor = when (seatState) {

        SeatVisualState.AVAILABLE -> TdResColors.ParikshaProGreen40 // Green
        SeatVisualState.ALLOCATED -> MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f)// Grey
        SeatVisualState.SELECTED -> MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)
        SeatVisualState.DiSABLED -> TdResColors.ParikshaProGreen40.copy(alpha = 0.2f)
    }

    val borderColor =
        if (seatState == SeatVisualState.SELECTED) MaterialTheme.colorScheme.primary
        else if (hasAlert) when (seatState) {
            SeatVisualState.ALLOCATED -> TdResColors.StateSand
            SeatVisualState.AVAILABLE -> TdResColors.ParikshaProYellow
            SeatVisualState.DiSABLED -> TdResColors.ParikshaProYellow.copy(0.3f)
//            SeatVisualState.ALLOCATED -> Color.Red
//            SeatVisualState.DiSABLED -> Color.Black.copy(0.5f)
            else -> Color.Transparent
        } else Color.Transparent

    Box(
        modifier = Modifier
            .size(seatSize)
            .border(BorderStroke(1.dp, borderColor), RoundedCornerShape(12.dp))
            .background(backgroundColor, RoundedCornerShape(12.dp))
            .then(
                if (onClick != null && enabled) Modifier.clickable(enabled = enabled) {
                    Timber.d("SeatBoxWidget onClick: seatNumber=$seatNumber")
                    onClick.invoke()
                } else Modifier.clickable(enabled = !enabled && hasAlert) {
                        Timber.d("SeatBoxWidget onAlert: seatNumber=$seatNumber")
                        onAlert.invoke()
                    }
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = seatNumber.toString(),
            color = when (seatState) {
                SeatVisualState.AVAILABLE -> Color.White
                SeatVisualState.DiSABLED -> MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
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
                    color = when (seatState) {
                        SeatVisualState.ALLOCATED -> Color.Red
                        SeatVisualState.SELECTED -> MaterialTheme.colorScheme.primary
                        SeatVisualState.DiSABLED -> MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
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
                    color = when (seatState) {
                        SeatVisualState.ALLOCATED -> TdResColors.StateSand
                        SeatVisualState.SELECTED -> MaterialTheme.colorScheme.primary
                        SeatVisualState.AVAILABLE -> TdResColors.ParikshaProYellow
                        SeatVisualState.DiSABLED -> TdResColors.ParikshaProYellow.copy(0.3f)

//                        SeatVisualState.ALLOCATED -> Color.Red
//                        SeatVisualState.SELECTED -> MaterialTheme.colorScheme.primary
//                        SeatVisualState.AVAILABLE -> Color.Black.copy(0.5f)
//                        SeatVisualState.DiSABLED -> Color.Black.copy(0.5f)
                        else -> Color.White
                    },
                    shape = RoundedCornerShape(topStart = 12.dp, bottomEnd = 8.dp)
                )

                .padding(2.dp)

//                .size(18.dp)

        ) {
            Icon(
                painter =painterResource(id = R.drawable.ic_if_alert_danger),
                contentDescription = null,
                tint = when (seatState) {
                    SeatVisualState.DiSABLED -> TdResColors.ParikshaProGreen10
                    SeatVisualState.ALLOCATED -> Color.Black
                    SeatVisualState.AVAILABLE -> TdResColors.ParikshaProGreen20
                    else -> Color.White
                },
                modifier = Modifier.size(14.dp)
            )
        }
    }
}


@Preview()
@Composable
fun SeatBoxWidgetPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    val student = DummyDataStudent.STUDENT
    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)) {
            SeatBoxWidget(
                seatState = SeatVisualState.SELECTED,

                )
            SeatBoxWidget(
                seatState = SeatVisualState.ALLOCATED,

                )
            SeatBoxWidget(
                seatState = SeatVisualState.AVAILABLE,

                )
            SeatBoxWidget(
                seatState = SeatVisualState.DiSABLED,

                )
            SeatBoxWidget(
                seatState = SeatVisualState.SELECTED,
                enabled = false

            )


        }
    }
}



@Preview()
@Composable
fun SeatBoxAlertWidgetPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    val student = DummyDataStudent.STUDENT
    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)) {
            SeatBoxWidget(
                seatState = SeatVisualState.SELECTED,
                hasAlert = true

                )
            SeatBoxWidget(
                seatState = SeatVisualState.ALLOCATED,
                hasAlert = true
                )
            SeatBoxWidget(
                seatState = SeatVisualState.AVAILABLE,
                hasAlert = true
                )
            SeatBoxWidget(
                seatState = SeatVisualState.DiSABLED,
                hasAlert = true
                )
            SeatBoxWidget(
                seatState = SeatVisualState.SELECTED,
                enabled = false,
                hasAlert = true

            )


        }
    }
}