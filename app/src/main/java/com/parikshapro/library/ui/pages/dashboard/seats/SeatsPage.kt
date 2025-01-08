package com.parikshapro.library.ui.pages.dashboard.seats

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.parikshapro.library.ui.resources.drawable.TdResDrawable
import com.parikshapro.library.ui.resources.extends.modifier.innerShadow
import com.parikshapro.library.ui.resources.themes.ParikshaProM3Theme
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import de.palm.composestateevents.EventEffect

/**
 * Created by Niraj on 8-01-2025.
 */
@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun SeatsPage(
    snackbarHostState: SnackbarHostState,

    viewModel: SeatsViewModel = hiltViewModel()

) {


    val context = LocalContext.current

//    val lazyListState = rememberLazyListState()
//    val snackbarHostState = remember { SnackbarHostState() }


    EventEffect(
        event = viewModel.uiState.eventSnackbar,
        onConsumed = viewModel::onConsumedEventSnackbar
    ) {
        snackbarHostState.showSnackbar(it)
    }



    Box() {

        SeatsScreen(
            viewModel.uiState,


        )

        if (viewModel.uiState.isInProgress) {
            Column(

                Modifier
                    .fillMaxSize()
                    .clickable { }
                    .background(color = Color.Black.copy(alpha = 0.5f)),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                CircularProgressIndicator(
                    modifier = Modifier.width(64.dp),
                )

            }
        }



    }


}

@Composable
fun SeatsScreen(


    uiState: SeatsUiState,
) {

    Column(

        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.SpaceBetween,
    ) {

        /*Column(modifier = Modifier
            .verticalScroll(rememberScrollState())
            .weight(1f)
        ) {


        }*/

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(4.dp)
                .background(
                    TdResDrawable.primaryRadialGradient, shape = RoundedCornerShape(24.dp)
                )
                .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)) // Round top corners
                .innerShadow(
                    shape = RoundedCornerShape(24.dp),
                    color = Color.White.copy(alpha = 0.56f),
                    offsetY = (-3).dp,
                    offsetX = 0.dp,
                    spread = -1.dp,
                    blur = 0.dp,

                    )
                .padding(horizontal = 12.dp)
                .padding(bottom = 12.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {


            Text(
                text = "Seats",
                modifier = Modifier
                    .align(alignment = Alignment.CenterHorizontally)
                    .padding(0.dp),
                style = TdResTextStyles.h2SemiBold.merge(
                    other = TextStyle(
                        color = Color.White,
                        textAlign = TextAlign.Center,
                        shadow = Shadow(
                            color = Color.Black.copy(0.38f),
                            offset = Offset(0f, 4f),
                            blurRadius = 4f
                        )

                    )
                ),
            )


        }





        Box(
            Modifier
                .fillMaxWidth()
                .padding(4.dp)
                .background(
                    TdResDrawable.primaryRadialGradient, shape = RoundedCornerShape(24.dp)
                )
                .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)) // Round top corners
                .innerShadow(
                    shape = RoundedCornerShape(24.dp),
                    color = Color.White.copy(alpha = 0.56f),
                    offsetY = (-3).dp,
                    offsetX = 0.dp,
                    spread = -1.dp,
                    blur = 0.dp,

                    )


                .padding(horizontal = 20.dp, vertical = 12.dp)
        ) {



        }


    }
}

@Preview(showBackground = true)
@Composable
fun SeatsPreview() {
//    var profileEditFormState = remember {
//        mutableStateOf(ProfileEditFormState())
//    }
    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProM3Theme {
        SeatsScreen(uiState = SeatsUiState())
    }
}