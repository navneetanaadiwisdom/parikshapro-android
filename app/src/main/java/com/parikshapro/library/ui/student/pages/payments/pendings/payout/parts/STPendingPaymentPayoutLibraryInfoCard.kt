package com.parikshapro.library.ui.student.pages.payments.pendings.payout.parts

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.R
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme

/**
 * Created by Niraj Agent on 09-09-2026
 */
@Composable
fun STPendingPaymentPayoutLibraryInfoCard(
    organizationName: String?,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(TdResDimens.dp24),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.5f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f)),
    ) {
        Row(
            modifier = Modifier.padding(TdResDimens.dp12),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(TdResDimens.dp48)
                    .clip(RoundedCornerShape(TdResDimens.dp12))
                    .background(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f)),
            ) {
                Image(
                    painter = painterResource(id = R.drawable.student_main),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop,
                )
            }
            Spacer(modifier = Modifier.width(TdResDimens.dp12))
            Column {
                Text(
                    text = "Library",
                    style = TdResTextStyles.caption,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                )
                Text(
                    text = organizationName ?: "Loading...",
                    style = TdResTextStyles.p2SemiBold,
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun STPendingPaymentPayoutLibraryInfoCardPreview() {
    ParikshaProLibraryTheme {
        STPendingPaymentPayoutLibraryInfoCard(
            organizationName = "Gyanar Library",
            modifier = Modifier.padding(16.dp),
        )
    }
}
