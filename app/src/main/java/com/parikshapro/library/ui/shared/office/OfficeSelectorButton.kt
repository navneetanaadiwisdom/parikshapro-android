package com.parikshapro.library.ui.shared.office

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.R
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme


/**
 * Created by Niraj on 25/06/2025
 */
@Composable
fun OfficeSelectorButton(
    modifier: Modifier = Modifier,
    office: OfficeRM? = null,
    isSolid: Boolean = true,

    onClick: () -> Unit = {}

) {


    if(!isSolid){

        OutlinedButton(
            onClick = onClick,
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = Color.Transparent, // Purple
                contentColor = MaterialTheme.colorScheme.primary
            ),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary),
            modifier = modifier
                .fillMaxWidth()
//            .height(TdResDimens.dp44)
                .defaultMinSize(minWidth = TdResDimens.dp168),
            contentPadding = PaddingValues(0.dp),
            shape = RoundedCornerShape(TdResDimens.dp20),
            ) {

            Row(
                Modifier.padding(4.dp).padding(end = TdResDimens.dp16),
                horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp16),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Box(
                    Modifier
                        .size(TdResDimens.dp44),
//                .align(Alignment.Center),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painterResource(R.drawable.ic_if_book_saved),
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                        tint = MaterialTheme.colorScheme.primary

                    )
                }
                Text(
                    office?.name ?: "Select Office",
                    modifier = Modifier.weight(1f),

                    style = TdResTextStyles.button.copy(
                        color = MaterialTheme.colorScheme.onSurface
                    )
                )
                Icon(
                    painterResource(R.drawable.ic_if_arrow_down),
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                    tint = MaterialTheme.colorScheme.primary
                )

            }
        }

    }else {
        Button(
            colors = ButtonDefaults.buttonColors(

                containerColor = Color.Transparent,
                contentColor = Color.Black.copy(alpha = 0.9f),
                disabledContentColor = Color.Black.copy(alpha = 0.48f),
                disabledContainerColor = Color.Transparent
            ),
            contentPadding = PaddingValues(0.dp),
//                colors = ButtonDefaults.buttonColors(
//                    containerColor = Color(0xFFDE1D34)),

            modifier = modifier
                .fillMaxWidth()
//            .height(TdResDimens.dp44)
                .defaultMinSize(minWidth = TdResDimens.dp168)
                .background(
                    color = MaterialTheme.colorScheme.primary,
//            TdResDrawable.cameraLinearGradient,
                    shape = CircleShape//(20.dp)
                )
                .padding(vertical = 0.dp, horizontal = 4.dp),

            shape = CircleShape,
//        enabled = profileEditFormState.value.isEnabled,

            onClick = {
                onClick()
                // //
                //
//            onClickImage()
            }) {
            Row(
                Modifier.padding(end = TdResDimens.dp16),
                horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp16),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Box(
                    Modifier
                        .size(TdResDimens.dp44)
                        .background(color = Color.Black.copy(alpha = 0.1f), shape = CircleShape),
//                .align(Alignment.Center),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painterResource(R.drawable.ic_if_book_saved),
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                        tint = Color.White

                    )
                }
                Text(
                    office?.name ?: "Select Office",
                    modifier = Modifier.weight(1f),

                    style = TdResTextStyles.button.copy(
                        color = Color.White
                    )
                )
                Icon(
                    painterResource(R.drawable.ic_if_arrow_down),
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                    tint = Color.White
                )

            }
        }
    }

}

@Preview()
@Composable
fun OfficeSelectorButtonPreview() {


    ParikshaProLibraryTheme(darkTheme = true) {

        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            OfficeSelectorButton()

            OfficeSelectorButton(
                isSolid =  false
            )

        }

    }
}