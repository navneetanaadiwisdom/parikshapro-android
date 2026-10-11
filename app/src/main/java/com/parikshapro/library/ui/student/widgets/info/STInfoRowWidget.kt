package com.parikshapro.library.ui.student.widgets.info

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles

/**
 * Created by Niraj Agent on 24-08-2026
 */
@Composable
fun STInfoRowWidget(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 2.dp),
        horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp12)
    ) {
        Text(
            text = label,
            style = TdResTextStyles.h6,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.width(80.dp)
        )

        Text(
                text = ": ",
        style = TdResTextStyles.h6,
        color = MaterialTheme.colorScheme.onSurface,
        )
        Text(
            text = "$value",
            style = TdResTextStyles.h6,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.87f),
            modifier = Modifier.weight(1f)
        )
    }
}
