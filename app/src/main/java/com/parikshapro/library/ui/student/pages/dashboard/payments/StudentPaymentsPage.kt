package com.parikshapro.library.ui.student.pages.dashboard.payments

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.R
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResTextStyles

@Composable
fun StudentPaymentsPage(paddingValues: PaddingValues = PaddingValues()) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp)
    ) {
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = "Payments",
            style = TdResTextStyles.h1,
            color = MaterialTheme.colorScheme.onSurface
        )

        Spacer(modifier = Modifier.height(32.dp))

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Total Amount",
                style = TdResTextStyles.caption.copy(fontSize = 14.sp),
                color = Color.Gray
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "₹",
                    style = TdResTextStyles.h2.copy(fontSize = 24.sp),
                    modifier = Modifier.padding(top = 8.dp)
                )
                Text(
                    text = "10,500",
                    style = TdResTextStyles.h1.copy(fontSize = 40.sp, fontWeight = FontWeight.Bold)
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Search Bar
        OutlinedTextField(
            value = "",
            onValueChange = {},
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("type name, transaction ..", color = Color.LightGray) },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = null,
                    tint = TdResColors.ParikshaProPurple
                )
            },
            trailingIcon = {
                Icon(
                    painter = painterResource(id = R.drawable.ic_if_filter_search),
                    contentDescription = null,
                    tint = TdResColors.ParikshaProPurple
                )
            },
            shape = RoundedCornerShape(24.dp),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = TdResColors.ParikshaProPurple.copy(alpha = 0.3f),
                focusedBorderColor = TdResColors.ParikshaProPurple
            ),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(24.dp))

        val dummyPayments = listOf(
            PaymentItem("Seat No: 12", "8 Nov • Gyan Library", "1,000", "CASH", R.drawable.ic_if_book_saved),
            PaymentItem("Seat No: 12", "8 Nov • Gyan Library", "1,000", "CASH", R.drawable.ic_if_book_saved),
            PaymentItem("Locker No: 4", "7 Oct • Gyan Library", "500", "UPI", R.drawable.ic_if_lock),
            PaymentItem("Seat No: 12", "8 Sept • Gyan Library", "1,000", "CASH", R.drawable.ic_if_book_saved)
        )

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            items(dummyPayments) { payment ->
                PaymentCard(payment)
            }
        }
    }
}

data class PaymentItem(
    val title: String,
    val subtitle: String,
    val amount: String,
    val method: String,
    val iconId: Int
)

@Composable
fun PaymentCard(payment: PaymentItem) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        color = Color.White,
        shadowElevation = 2.dp
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    painter = painterResource(id = payment.iconId),
                    contentDescription = null,
                    modifier = Modifier.size(24.dp),
                    tint = Color.Black
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(text = payment.title, style = TdResTextStyles.h4, color = Color.Black)
                    Text(text = payment.subtitle, style = TdResTextStyles.caption, color = Color.Gray)
                }
            }

            Column(horizontalAlignment = Alignment.End) {
                Text(text = "₹${payment.amount}", style = TdResTextStyles.h4, color = Color.Black)
                Surface(
                    color = if (payment.method == "UPI") Color(0xFFE8F5E9) else Color(0xFFFFF3E0),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = payment.method,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                        style = TdResTextStyles.caption.copy(fontWeight = FontWeight.Bold),
                        color = if (payment.method == "UPI") Color(0xFF4CAF50) else Color(0xFFFF9800)
                    )
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun StudentPaymentsPreview() {
    ParikshaProLibraryTheme {
        StudentPaymentsPage()
    }
}
