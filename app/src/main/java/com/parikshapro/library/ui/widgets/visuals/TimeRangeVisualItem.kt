package com.parikshapro.library.ui.widgets.visuals

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.parikshapro.library.types.datetime.DateTimeEntity
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme


/**
 * Created by Niraj on 03-08-2025
 */
@Composable
fun TimeRangeVisualItem(
    modifier: Modifier = Modifier,
    start: DateTimeEntity, end: DateTimeEntity,

    color: Color = MaterialTheme.colorScheme.primary
) {
    val totalHours = 24
    val totalMinutes = 24 * 60f
    val start = start.timeToMinutes()
    val end = end.timeToMinutes()

    val isOvernight = end <= start


    val startPercent = start.toFloat() / totalMinutes
    val endPercent = end.toFloat() / totalMinutes


    var sliderWidth by remember { mutableIntStateOf(0) }

    Box(
        modifier = modifier
            .wrapContentHeight()
//                .padding(horizontal = TdResDimens.dp16)
//                .height(48.dp)
            .onGloballyPositioned {
                sliderWidth  = it.size.width
            }
    ) {
        if (isOvernight) {
            // 2 segments: start to 24:00, then 0:00 to end
            Box(
                modifier = Modifier
                    .fillMaxWidth(fraction = 1f - startPercent)
                    .align(Alignment.CenterEnd)
//                        .offset(x = (startPercent * 300).dp)
                    .height(32.dp)
                    .background(
                        color,
                        RoundedCornerShape(


                            topStart = TdResDimens.dp24,
                            bottomStart = TdResDimens.dp24,

                            topEnd = TdResDimens.dp8,
                            bottomEnd = TdResDimens.dp8
                        )
                    )
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth(fraction = endPercent)
                    .align(Alignment.CenterStart)
                    .height(32.dp)
                    .background(
                        color,
                        RoundedCornerShape(

                            topStart = TdResDimens.dp8,
                            bottomStart = TdResDimens.dp8,
                            topEnd = TdResDimens.dp24,
                            bottomEnd = TdResDimens.dp24
                        )
                    )
            )
        } else {

            val startPx = (startPercent * sliderWidth).toInt()
            val endPx = (endPercent * sliderWidth).toInt()
            val widthPx = endPx - startPx
            // Single segment: start to end
            Box(
                modifier = Modifier
//                        .fillMaxWidth(fraction = endPercent - startPercent)
                    .align(Alignment.CenterStart)

                    .offset { IntOffset(startPx, 0) }
                    .width(with(LocalDensity.current) { widthPx.toDp() })
                    .height(32.dp)
                    .background(
                        color, RoundedCornerShape(TdResDimens.dp24)
                    )
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun TimeRangeVisualItemPreview() {
//    var state = remember {
//        mutableStateOf(AuthTenantFormState())
//    }
    ParikshaProLibraryTheme(
        darkTheme = true,
        dynamicColor = false
    ) {
        Column(

            modifier = Modifier
                .fillMaxWidth()
                ,

            verticalArrangement = Arrangement.spacedBy(TdResDimens.dp20)
        ) {
            TimeRangeVisualItem(
                modifier = Modifier.fillMaxWidth(),
                start = DateTimeEntity(
                    hour = 21, minute = 30
                ), end = DateTimeEntity(
                    hour = 4, minute = 30
                ),
            )
            TimeRangeVisualItem(
                modifier = Modifier.fillMaxWidth(),
                start = DateTimeEntity(
                    hour = 11, minute = 30
                ), end = DateTimeEntity(
                    hour = 18, minute = 30
                ),

            )

        }

    }
}