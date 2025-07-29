package com.parikshapro.library.ui.pages.dashboard.scaffold

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.UiConstants.DashboardRoutes.ROUTE_ICONS
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme


/**
 * Created by Niraj on 29-07-2025
 */
@Composable
fun DrawerNavItem(
    item: DashboardNavigationItem,
    selectedRoute: String? = null,
    onClick: () -> Unit = {}
) {
    val isSelected = item.route == selectedRoute
    val background = if (isSelected) MaterialTheme.colorScheme.primary.copy(0.3f) else Color.Transparent
    val contentColor = TdResColors.blendColors(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
        MaterialTheme.colorScheme.primary)

//        if (isSelected) Color(0xFF6C3EFF) else Color(0xFF1A133E)
//
    val iconRes = ROUTE_ICONS[item.route]

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .clickable { onClick() }
            .background(background)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        iconRes?.let {
            Icon(
                painter = painterResource(id = it),
                contentDescription = item.label,
                tint = contentColor
            )
        }
        Spacer(Modifier.width(12.dp))
        Text(item.label, color = contentColor, style = TdResTextStyles.h5)
    }
}


@Preview(showBackground =false)
@Composable
fun DrawerNavItemPreview() {
    var selectedRoute = UiConstants.DashboardRoutes.HOME
    ParikshaProLibraryTheme(darkTheme = true, dynamicColor = false)  {

        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            UiConstants.DashboardTabs.TAB_ITEMS.map { drawerItem -> DrawerNavItem(
                item = drawerItem,
                selectedRoute = selectedRoute,
                onClick = {}
            ) }

        }


    }
}