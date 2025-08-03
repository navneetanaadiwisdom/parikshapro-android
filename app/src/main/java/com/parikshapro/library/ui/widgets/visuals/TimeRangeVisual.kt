package com.parikshapro.library.ui.widgets.visuals

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.parikshapro.library.data.dummy.DummyDataShift
import com.parikshapro.library.types.datetime.DateTimeEntity
import com.parikshapro.library.ui.pages.auth.tenant.form.AuthTenantFormState
import com.parikshapro.library.ui.pages.auth.tenant.form.AuthTenantFormWidget
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import org.intellij.lang.annotations.JdkConstants
import java.time.Duration
import java.time.LocalTime

//import java.time.Duration
//import java.time.LocalTime


/**
 * Created by Niraj on 7/07/2025
 */
@Composable
fun TimeRangeVisualWidget(
    start: DateTimeEntity,
    end: DateTimeEntity,
    others: List<Pair<DateTimeEntity, DateTimeEntity>> = emptyList()
) {
    val totalHours = 24

//    var sliderWidth by remember { mutableIntStateOf(0) }
    /*
     val totalMinutes = 24 * 60f
     val start = start.timeToMinutes()
     val end = end.timeToMinutes()

     val isOvernight = end <= start

     val startPercent = start.toFloat() / totalMinutes
     val endPercent = end.toFloat() / totalMinutes*/

    Column(
        Modifier
            .fillMaxWidth()
            .border(
                width = TdResDimens.dp1,
                color = MaterialTheme.colorScheme.primary,
                shape = RoundedCornerShape(16.dp)
            )
            .clip(RoundedCornerShape(16.dp))
            .background(
                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)
            )
            .padding(horizontal = 16.dp)
            .padding(top = TdResDimens.dp16, bottom = TdResDimens.dp12),
        verticalArrangement = Arrangement.spacedBy(TdResDimens.dp8)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight()
//                .padding(horizontal = TdResDimens.dp16)
//                .height(48.dp)
            /*.onGloballyPositioned {
                sliderWidth  = it.size.width
            }*/
        ) {

            // Tick Marks
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.Center),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                repeat(totalHours + 1) {
                    Box(
                        modifier = Modifier
                            .width(1.dp)
                            .height(16.dp)
                            .background(
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)
                            )
                    )
                }
            }

            others.forEach { otherRange ->
                TimeRangeVisualItem(
                    Modifier
                        .fillMaxWidth(),

                    start = otherRange.first, end = otherRange.second,
                    color = TdResColors.StateRed.copy(0.3f)

                )
            }

            TimeRangeVisualItem(
                Modifier
                    .fillMaxWidth(),

                start = start, end = end

            )



            /* if (isOvernight) {
                 // 2 segments: start to 24:00, then 0:00 to end
                 Box(
                     modifier = Modifier
                         .fillMaxWidth(fraction = 1f - startPercent)
                         .align(Alignment.CenterEnd)
 //                        .offset(x = (startPercent * 300).dp)
                         .height(32.dp)
                         .background(
                             MaterialTheme.colorScheme.primary,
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
                             MaterialTheme.colorScheme.primary,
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
                             MaterialTheme.colorScheme.primary, RoundedCornerShape(TdResDimens.dp24))
                 )
             }*/
        }
        // Labels
        Row(
            Modifier
                .fillMaxWidth()
                .wrapContentHeight(),

            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "0:00",
                fontSize = 12.sp,
                color =
                    MaterialTheme.colorScheme.primary,
                modifier = Modifier
            )
            Text(
                text = "24:00",
                fontSize = 12.sp,
                color =
                    MaterialTheme.colorScheme.primary,
                modifier = Modifier
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TimeRangeVisualWidgetPreview() {
//    var state = remember {
//        mutableStateOf(AuthTenantFormState())
//    }
    var otherTimes = DummyDataShift.SHIFTS.map { Pair(DateTimeEntity.fromDto(it.startTime!!)!!, DateTimeEntity.fromDto(it.endTime!!)!!) }
    ParikshaProLibraryTheme {
        Column(

            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = MaterialTheme.colorScheme.surface
                ),

            verticalArrangement = Arrangement.spacedBy(TdResDimens.dp20)
        ) {
            TimeRangeVisualWidget(
                start = DateTimeEntity(
                    hour = 21, minute = 30
                ), end = DateTimeEntity(
                    hour = 4, minute = 30
                )
            )
            TimeRangeVisualWidget(
                start = DateTimeEntity(
                    hour = 11, minute = 30
                ), end = DateTimeEntity(
                    hour = 18, minute = 30
                ),
                others = otherTimes
            )

        }

    }
}