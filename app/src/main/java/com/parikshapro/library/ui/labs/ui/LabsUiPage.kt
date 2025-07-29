package com.parikshapro.library.ui.labs.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Divider
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.parikshapro.library.data.dummy.DummyDataShift
import com.parikshapro.library.types.datetime.DateTimeEntity
import com.parikshapro.library.ui.pages.shifts.edit.forms.ShiftFormWidget
import com.parikshapro.library.ui.resources.extends.modifier.drawBoxShadow
import com.parikshapro.library.ui.resources.extends.modifier.innerShadow
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.visuals.TimeRangeVisualWidget

/**
 * Created by Niraj on 03-01-2025.
 */

@Composable
fun LabsUiPage(navController: NavController) {

    var shiftState = remember {
        mutableStateOf(DummyDataShift.FORM_EDIT)
    }
    /*  ****************************************
     *                                              Ui
     */

    Surface {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
        ) {

            Spacer(modifier = Modifier.height(30.dp))
            Spacer(modifier = Modifier.height(20.dp))
            Divider(color = Color.White, thickness = TdResDimens.dp1)
            Text(
                text = "UI", modifier = Modifier
                    .align(alignment = Alignment.CenterHorizontally)
                    .padding(0.dp),
                fontSize = 16.sp
            )
            Divider(color = Color.White, thickness = TdResDimens.dp1)









            Divider(color = Color.White, thickness = TdResDimens.dp1)

            /*Spacer(modifier = Modifier.height(TdResDimens.dp16))
            Button(
                onClick = {
                    navController.navigate(NavDirectionsLabs.ViewPager.route)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = TdResDimens.dp16, end = TdResDimens.dp16)
            ) {
                Text(text = "View Pager")
            }*/

            Spacer(modifier = Modifier.height(TdResDimens.dp16))
            Button(
                onClick = {
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = TdResDimens.dp16, end = TdResDimens.dp16)
            ) {
                Text(text = "Auth ")
            }





            Spacer(modifier = Modifier.height(TdResDimens.dp16))
            Button(
                onClick = {
//                    LocalNavigationState.dashboardNavigation.setStartDestination(
//                        NavDirectionsDashboard.Root.route
//                    )
//                    navController.navigate(NavDirectionsApp.Dashboard.route )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = TdResDimens.dp16, end = TdResDimens.dp16)
            ) {

                Text(text = "dashboard")
            }
            Spacer(modifier = Modifier.height(TdResDimens.dp16))


                ShiftFormWidget(formState = shiftState)

            Box(
                Modifier
                    .fillMaxWidth()

                    .padding(TdResDimens.dp16)
            ) {
                TimeRangeVisualWidget(
                    start = DateTimeEntity(
                        hour = 17, minute = 30
                    ), end = DateTimeEntity(
                        hour = 4, minute = 30
                    )
                )
            }

            Spacer(modifier = Modifier.height(TdResDimens.dp16))
            HorizontalDivider(color = Color.White, thickness = TdResDimens.dp1)

            Spacer(modifier = Modifier.height(TdResDimens.dp16))
           /* Box(
                Modifier
                    .fillMaxWidth()
                    .padding(24.dp)
                    .height(64.dp)
                    .align(Alignment.CenterHorizontally)
                    .drawBoxShadow(

                        blur = 11.dp,
                        spread = (-12).dp,
                        offsetY = 11.dp,
                        offsetX = 0.dp,
                        shape = RoundedCornerShape(bottomStart = 24.dp, topStart = 12.dp),
                        color = Color.Red.copy(alpha = 0.5f)
                    )
//                    .drawColoredShadow(Color.Blue, shadowRadius = 2.dp, offsetY = 12.dp)
                    .background(
                        Color.Green.copy(alpha = 0.1f), shape = RoundedCornerShape(24.dp)
                    )
                    .innerShadow(
                        shape = RoundedCornerShape(6.dp),
                        Color.White.copy(alpha = 0.96f),
                        offsetY = 6.dp,
                        offsetX = 0.dp,
                        spread = (-1).dp,
                        blur = 0.dp,
                    )
//                    .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)) // Round top corners
                    *//*                  .innerShadow(
                                          shape = RoundedCornerShape(24.dp),
                                          color = Color.Yellow.copy(alpha = 0.76f),
                                          offsetY = (-20).dp,
                                          offsetX = 0.dp,
                                          spread =10.dp,
                                          blur = 6.dp,

                                          )
                                          *//*


                    .padding(20.dp)
            ) {
                Text(
                    modifier = Modifier.fillMaxWidth(),
                    text = "Inner Blur test", textAlign = TextAlign.Center
                )
            }*/

            Spacer(modifier = Modifier.height(TdResDimens.dp36))
            Spacer(modifier = Modifier.height(TdResDimens.dp16))

        }
    }

}

@Preview(showBackground = true)
@Composable
fun LabsUiPreview() {
    ParikshaProLibraryTheme {
        LabsUiPage(rememberNavController())
    }
}