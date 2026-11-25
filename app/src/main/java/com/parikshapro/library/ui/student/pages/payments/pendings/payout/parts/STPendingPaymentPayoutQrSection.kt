package com.parikshapro.library.ui.student.pages.payments.pendings.payout.parts

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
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
import coil3.compose.AsyncImage
import com.parikshapro.library.R
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme

/**
 * Created by Niraj Agent on 09-09-2026
 */
@Composable
fun STPendingPaymentPayoutQrSection(
    modifier: Modifier = Modifier,
    qrCodePath: String? = null,
    onOpenUpiApp: () -> Unit = {},
) {
    val qrUrl = qrCodePath?.takeIf { it.isNotBlank() }?.let { path ->
        if (path.startsWith("http://") || path.startsWith("https://")) path
        else DataConstants.URLS.PHOTO + path
    }
    Box(
        modifier = modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center,
    ) {
        Surface(
            modifier = Modifier
                .widthIn(max = 320.dp)
                .fillMaxWidth(),
            shape = RoundedCornerShape(TdResDimens.dp24),
            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.5f),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f)),
        ) {
            Column(
                modifier = Modifier.padding(TdResDimens.dp16),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(1f)
                        .clip(RoundedCornerShape(TdResDimens.dp16))
                        .background(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.04f)),
                    contentAlignment = Alignment.Center,
                ) {
                    if (qrUrl != null) {
                        AsyncImage(
                            model = qrUrl,
                            contentDescription = "QR Code",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Fit,
                        )
                    } else {
                        Text(
                            text = "QR code not available",
                            style = TdResTextStyles.p2,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                        )
                    }
                }

                Spacer(modifier = Modifier.height(TdResDimens.dp16))

                Button(
                    onClick = onOpenUpiApp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    shape = RoundedCornerShape(TdResDimens.dp16),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = TdResColors.ParikshaProPurple.copy(alpha = 0.15f),
                        contentColor = TdResColors.ParikshaProPurple,
                    ),
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_if_expense),
                            contentDescription = null,
                            modifier = Modifier.size(20.dp),
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Open In UPI App",
                            style = TdResTextStyles.p2SemiBold,
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun STPendingPaymentPayoutQrSectionPreview() {
    ParikshaProLibraryTheme {
        STPendingPaymentPayoutQrSection(
            modifier = Modifier.padding(16.dp),
        )
    }
}
