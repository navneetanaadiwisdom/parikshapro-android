package com.parikshapro.library.ui.student.pages.dashboard.home.parts

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.parikshapro.library.types.branch.student.STNotificationRM
import com.parikshapro.library.ui.resources.values.TdResDimens

/**
 * Created by Niraj Agent on 11-09-2026
 */
@Composable
fun STHomeRecentActivitiesSection(
    recentActivities: List<STNotificationRM>,
    onSeeAll: () -> Unit,
    modifier: Modifier = Modifier
) {
    if (recentActivities.isNotEmpty()) {
        Column(
            modifier = modifier
                .fillMaxWidth()
                .background(
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.03f),
                    shape = RoundedCornerShape(TdResDimens.dp24)
                )
                .border(
                    BorderStroke(
                        1.dp,
                        MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f)
                    ),
                    shape = RoundedCornerShape(TdResDimens.dp24)
                )
                .padding(TdResDimens.dp16)
        ) {
            STHomeSectionHeader(
                title = "Recent Activities",
                onSeeAll = onSeeAll
            )

            Spacer(modifier = Modifier.height(TdResDimens.dp12))

            recentActivities.forEach { notification ->
                STRecentActivityItem(notification = notification)
            }
        }
    }
}
