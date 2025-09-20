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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme


/**
 * Created by Niraj on 19-07-2025
 */
@Composable
fun SeatBoxWidget(
    seatNumber: Int = 0,
    seatState: SeatVisualState,
    enabled: Boolean = false,
    onClick: (() -> Unit)? = null,
    seatSize: Dp = 48.dp
) {
    val backgroundColor = when (seatState) {
        SeatVisualState.AVAILABLE -> TdResColors.ParikshaProGreen40 // Green
        SeatVisualState.ALLOCATED -> MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f)// Grey
        SeatVisualState.SELECTED -> MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)
        SeatVisualState.DiSABLED -> TdResColors.ParikshaProGreen40.copy(alpha = 0.2f)
    }

    val borderColor =
        if (seatState == SeatVisualState.SELECTED) MaterialTheme.colorScheme.primary else Color.Transparent

    Box(
        modifier = Modifier
            .size(seatSize)
            .border(BorderStroke(1.dp, borderColor), RoundedCornerShape(12.dp))
            .background(backgroundColor, RoundedCornerShape(12.dp))
            .then(
                if (onClick == null) Modifier else Modifier
                    .clickable(enabled = enabled, onClick = onClick)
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