package com.parikshapro.library.ui.pages.dashboard.scaffold

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.R
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.students.parts.StudentAvatarWidget
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.line.DottedLine


/**
 * Created by Niraj on 29-07-2025
 */

@Composable
fun DashboardScaffoldDrawer(
    selectedRoute: String? = null,
    otherList: List<DashboardNavigationItem> = listOf(),

    onRouteSelected: (tab: DashboardNavigationItem) -> Unit = {},
    tabList: List<DashboardNavigationItem> = listOf(),
) {
    ModalDrawerSheet {
        Column(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState())
        ) {

            Spacer(Modifier.height(24.dp))


            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.pariksha_pro),
                    contentDescription = "Logo tipo Splash Screen",
                    modifier = Modifier
                        .fillMaxWidth(0.6f)
//                    .scale(scale = scaleAnimation.value),
                )

            }

            Spacer(Modifier.height(24.dp))

            // Profile
            Row(verticalAlignment = Alignment.CenterVertically) {
                StudentAvatarWidget(
                    size = 64.dp
                )
                Spacer(Modifier.width(12.dp))
                Column {
                    Text("Pariksha Pro", style = TdResTextStyles.h5,
                        color = MaterialTheme.colorScheme.onSurface)
                    Text(
                        "DemoLib",
                        style = TdResTextStyles.h5,
                        color = MaterialTheme.colorScheme.onSurface.copy(0.7f)
                    )
                }
            }

            Spacer(Modifier.height(24.dp))
            DottedLine(
                Modifier
                    .fillMaxWidth(),
                lineColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)
            )

            Spacer(Modifier.height(16.dp))

            var currentSection: String? = null

            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                tabList.forEachIndexed { index, item ->
//                if (item.route != currentSection) {
//                    if (index != 0) Spacer(modifier = Modifier.height(16.dp))
//                    if (currentSection != null) HorizontalDivider(color = Color(0xFFE5E5E5))
//
//                    currentSection = item.route
//                }

                    DrawerNavItem(
                        item = item,
                        selectedRoute = selectedRoute,
                        onClick = {
                            onRouteSelected(
                               item
                            )
                        }
                    )
                }

                DottedLine(
                    Modifier
                        .fillMaxWidth(),
                    lineColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)
                )

                otherList.forEachIndexed { index, item ->
//                if (item.route != currentSection) {
//                    if (index != 0) Spacer(modifier = Modifier.height(16.dp))
//                    if (currentSection != null) HorizontalDivider(color = Color(0xFFE5E5E5))
//
//                    currentSection = item.route
//                }

                    DrawerNavItem(
                        item = item,
//                        selectedRoute = selectedRoute,
                        onClick = {
                            onRouteSelected(
                                item
                            )
                        }
                    )
                }
            }







            Spacer(Modifier.height(24.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFFF4D6D), RoundedCornerShape(20.dp))
                    .padding(16.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(
                            "Unable to\nunderstand app?",
                            style = MaterialTheme.typography.bodySmall.copy(color = Color.White)
                        )
                    }

                    Icon(
                        imageVector = Icons.AutoMirrored.Default.ArrowForward,
                        contentDescription = null,
                        tint = Color.White
                    )
                }
            }




            Spacer(Modifier.height(12.dp))
        }
    }


}

@Preview(showBackground = true)
@Composable
fun DashboardScaffoldDrawerPreview() {
    ParikshaProLibraryTheme(darkTheme = true) {
        DashboardScaffoldDrawer(
            tabList = UiConstants.DashboardTabs.TAB_ITEMS,
            otherList = UiConstants.DashboardDrawers.DRAWER_OTHERS,

            )

    }
}