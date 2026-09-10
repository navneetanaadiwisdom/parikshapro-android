package com.parikshapro.library.ui.student.pages.dashboard.home.parts

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.parikshapro.library.R
import com.parikshapro.library.types.branch.student.STNotificationRM
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles

/**
 * Created by Niraj Agent on 08-09-2026
 */
@Composable
fun STRecentActivityItem(
    notification: STNotificationRM,
    modifier: Modifier = Modifier
) {
    STRecentActivityItem(
        title = notification.title ?: "",
        date = notification.dateDisplay,
        icon = notification.iconRes,
        modifier = modifier
    )
}

@Composable
fun STRecentActivityItem(
    title: String,
    date: String,
    icon: Int,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = TdResDimens.dp8),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Activity Icon
        Box(
            modifier = Modifier
                .size(TdResDimens.dp40)
                .background(
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f),
                    shape = CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(id = icon),
                contentDescription = null,
                modifier = Modifier.size(TdResDimens.dp18),
                tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )
        }

        Spacer(modifier = Modifier.width(TdResDimens.dp12))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = TdResTextStyles.p1SemiBold,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(2.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_if_calendar),
                    contentDescription = null,
                    modifier = Modifier.size(12.dp),
                    tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = date,
                    style = TdResTextStyles.p2,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
                )
            }
        }

        Spacer(modifier = Modifier.width(TdResDimens.dp12))

        // Library Image
        Image(
            painter = painterResource(id = R.drawable.student_main),
            contentDescription = null,
            modifier = Modifier
                .size(TdResDimens.dp40)
                .clip(RoundedCornerShape(TdResDimens.dp10)),
            contentScale = ContentScale.Crop
        )
    }
}
