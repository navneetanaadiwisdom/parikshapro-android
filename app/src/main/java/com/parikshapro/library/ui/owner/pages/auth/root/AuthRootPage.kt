package com.parikshapro.library.ui.owner.pages.auth.root

import androidx.compose.material3.Surface
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.parikshapro.library.ui.resources.values.TdResDimens

/**
 * Created by Niraj on 10/06/2025
 */

@Composable
fun AuthRootPage (navController: NavController) {
    Surface {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
        ) {

            Spacer(modifier = Modifier.height(30.dp))
            Spacer(modifier = Modifier.height(20.dp))
            Divider(color = Color.White, thickness = TdResDimens.dp1)
            Text(
                text = "Main", modifier = Modifier
                    .align(alignment = Alignment.CenterHorizontally)
                    .padding(0.dp),
                fontSize = 16.sp
            )
            Button(
                onClick = {

                    //navController.navigate(LabNavDirectionsMultiNav.Phone.route)
                          },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = TdResDimens.dp16, end = TdResDimens.dp16)
            ) {
                Text(text = "Login Root")
            }
        }
    }
}