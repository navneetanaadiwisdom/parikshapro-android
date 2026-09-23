package com.parikshapro.library.ui.student.pages.dashboard.scaffold

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.owner.pages.dashboard.scaffold.DashboardNavigationItem
import com.parikshapro.library.ui.resources.drawable.TdResDrawable
import com.parikshapro.library.ui.resources.values.TdResColors

@Composable
fun StudentDashboardScaffold(
    currentTabRoute: String? = null,
    tabList: List<DashboardNavigationItem> = listOf(),
    snackbarHost: @Composable () -> Unit = {},
    onTabSelected: (tab: DashboardNavigationItem) -> Unit = {},
    content: @Composable () -> Unit,
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(TdResDrawable.surfaceRadialGradient(MaterialTheme.colorScheme))
    ) {
        Scaffold(
            containerColor = Color.Transparent,
            snackbarHost = snackbarHost,
            bottomBar = {
                Surface(
                    modifier = Modifier
                        .windowInsetsPadding(WindowInsets.navigationBars)
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    shape = RoundedCornerShape(32.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                    tonalElevation = 8.dp
                ) {
                    NavigationBar(
                        containerColor = Color.Transparent,
                        tonalElevation = 0.dp,
                        modifier = Modifier.height(72.dp).padding(horizontal = 8.dp),
                        windowInsets = WindowInsets(0),
                        contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                    ) {
                        tabList.forEach { item ->
                            val isSelected = currentTabRoute == item.route
                            NavigationBarItem(
                                selected = isSelected,
                                onClick = { onTabSelected(item) },
                                icon = {
                                    Box(
                                        modifier = if (isSelected) {
                                            Modifier
                                                .background(
                                                    color = TdResColors.ParikshaProPurple,
                                                    shape = RoundedCornerShape(24.dp)
                                                )
                                                .padding(horizontal = 16.dp, vertical = 8.dp)
                                        } else {
                                            Modifier
                                        },
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.Center
                                        ) {
                                            val iconId = UiConstants.OwnerDashboardRoutes.ROUTE_ICONS[item.route]
                                            if (iconId != null) {
                                                Icon(
                                                    painter = painterResource(id = iconId),
                                                    contentDescription = item.label,
                                                    tint = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                                                    modifier = Modifier.size(24.dp)
                                                )
                                            }
                                            if (isSelected) {
                                                Spacer(modifier = Modifier.width(8.dp))
                                                Text(
                                                    text = item.label,
                                                    style = MaterialTheme.typography.labelLarge,
                                                    color = Color.White,
                                                    maxLines = 1,
                                                )
                                            }
                                        }
                                    }
                                },
                                label = null, // We handle label inside icon box for the pill effect
                                colors = NavigationBarItemDefaults.colors(
                                    indicatorColor = Color.Transparent
                                )
                            )
                        }
                    }
                }
            },
            modifier = Modifier.fillMaxSize(),
            contentWindowInsets = WindowInsets(0)
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
            ) {
                content()
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun StudentDashboardScaffoldPreview() {
    val tabs = UiConstants.StudentDashboardTabs.TAB_ITEMS
    ParikshaProLibraryTheme {
        StudentDashboardScaffold(
            currentTabRoute = UiConstants.OwnerDashboardRoutes.STUDENT_PAYMENTS,
            tabList = tabs
        ) {
            Box(Modifier.fillMaxSize())
        }
    }
}
