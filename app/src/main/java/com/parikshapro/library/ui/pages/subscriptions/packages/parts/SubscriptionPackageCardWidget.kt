package com.parikshapro.library.ui.pages.subscriptions.packages.parts

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.ButtonDefaults
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.line.DottedLine

/**
 * Created by Niraj on 06-09-2025
 */
@Composable
fun SubscriptionPackageCardWidget(

    modifier: Modifier = Modifier,
    primaryColor: Color = MaterialTheme.colorScheme.primary,
    badgeColor: Color = TdResColors.StateGreen,
    priceText: String = "\u20B910/seat/year",
    badgeText: String? = null,
    ctaText: String = "Unlock Yearly Access",
    features: List<String> = listOf(
        "Shift & Office Entry Feature",
        "Student Entry Feature",
        "Payment & Due Entry Feature",
        "Expense Entry Feature",
        "Dashboard for Analytics Feature",
        "Seat Allocation Feature",
        "16.67% Saving"
    ),
    onClickButton: ()-> Unit = {}
) {

    Box(
        modifier = modifier
            .wrapContentHeight()
            .border(1.dp, primaryColor, RoundedCornerShape(20.dp)),
//        shape = cardShape,
//        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),

//        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(vertical = 14.dp)) {
            // header row: price (left) and badge (right)
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = priceText,
                    style = TdResTextStyles.h5SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.weight(1f))


                if(badgeText!=null) {
                    Box(
                        modifier = Modifier
                            .background(color = badgeColor, shape = RoundedCornerShape(14.dp))
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = badgeText,
                            color = Color.White,
                            style = TdResTextStyles.caption
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // CTA Button (centered)
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement =
                Arrangement.Center) {
                Button(
                    onClick = { onClickButton() },
                    colors = ButtonDefaults.buttonColors(containerColor = primaryColor),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .height(56.dp)
                        .fillMaxWidth(0.9f)
                ) {
                    Text(text = ctaText, color = Color.White, style = TdResTextStyles.button)
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            DottedLine(
                Modifier
                    .fillMaxWidth()

                    .padding(vertical = TdResDimens.dp6),
                dash = 8f,
                lineColor = MaterialTheme.colorScheme.onSurface.copy(0.4f)
            )


            Spacer(modifier = Modifier.height(12.dp))

            // Feature list
            Column {
                features.forEach { feature ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp, horizontal = 20.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Check,
                            contentDescription = "Included",
                            tint = MaterialTheme.colorScheme.onSurface,

                            modifier = Modifier.size(20.dp)
                        )

                        Spacer(modifier = Modifier.width(10.dp))

                        Text(
                            text = feature,
                            style = TdResTextStyles.h5,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }
}

@Preview()
@Composable
fun SubscriptionPackageCardPreview() {

    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(TdResDimens.dp32)
        ) {
            SubscriptionPackageCardWidget()

            SubscriptionPackageCardWidget(
                primaryColor = MaterialTheme.colorScheme.secondary,
                badgeColor = TdResColors.StateSand,
                features = listOf(
                    "Shift & Office Entry Feature",
                    "Student Entry Feature",
                    "Payment & Due Entry Feature",
                    "Expense Entry Feature",
                    "Dashboard for Analytics Feature",
                    "Seat Allocation Feature",
                    "Access for 1 month"
                )
            )
        }
    }

}