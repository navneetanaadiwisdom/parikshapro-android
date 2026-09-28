package com.parikshapro.library.ui.pagesv2.launcher

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.parikshapro.library.R
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.v2.buttons.SolidButtonV2Widget

/**
 * Created by Niraj on 18-06-2026
 */
@Composable
fun LauncherPage(
    viewModel: LauncherViewModel = hiltViewModel()
) {

    LaunchedEffect(key1 = true) {
        viewModel.checkAuth()
    }

    Box(){
    LauncherScreen(
        onManageLibraryClick = { viewModel.navigateToOwnerSpace() },
        onExploreSpaceClick = { viewModel.navigateToStudentSpace() }
    )

    if (viewModel.uiState.isInProgress) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clickable(enabled = false) {}
                .background(Color.Black.copy(alpha = 0.5f)),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator(modifier = Modifier.width(64.dp))
        }
    }
}
}

@Composable
fun LauncherScreen(
    onManageLibraryClick: () -> Unit,
    onExploreSpaceClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isDarkTheme = isSystemInDarkTheme()
    val backgroundColor = if (isDarkTheme) Color(0xFF0C1015) else Color.White
    val contentColor = if (isDarkTheme) Color.White else Color(0xFF1E1E1E)
    val imageRes = if (isDarkTheme) R.drawable.main2_dark else R.drawable.main2

    Box(
        modifier = modifier.fillMaxSize()
            .background(backgroundColor)
            .imePadding()
    ) {
        // Full screen background image

        Image(
            painter = painterResource(id = imageRes),
            contentDescription = null,
            contentScale = ContentScale.FillHeight,
            modifier = Modifier.fillMaxSize().padding(top = 24.dp)
        )

        // Split vertically into two halves
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Top Half: For Library Partner
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(
                            colorStops = arrayOf(
                                0.0f to Color.Transparent,
                                0.5f to Color.Transparent,
                                1.0f to MaterialTheme.colorScheme.secondary.copy(alpha = 0.2f)
                            )
                        )
                    )
                    .statusBarsPadding(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "For Library Partner",
                    style = TextStyle(
                        fontFamily = TdResTextStyles.fontsAlbert,
                        fontWeight = FontWeight.Bold,
                        fontSize = 32.sp,
                        color = contentColor
                    )
                )

                Spacer(modifier = Modifier.weight(1f))

                SolidButtonV2Widget(
                    onClick = onManageLibraryClick,
                    label = "Manage Library",
                    enabled = true,

                    colorPrimary = MaterialTheme.colorScheme.secondary, // raspberry pink/red
                )

                Spacer(modifier = Modifier.height(28.dp))
            }

            // Divider line between the two sections
            Canvas(
                Modifier
                    .fillMaxWidth()
//                    .padding(horizontal = 20.dp)
                    .height(3.dp)
            ) {

                drawLine(
                    strokeWidth = size.height,
                    color = contentColor.copy(alpha = 0.5f), start = Offset(0f, 0f),
                    end = Offset(size.width, 0f),
                )

            }

            // Bottom Half: For Student Space
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(
                            colorStops = arrayOf(
                                0.0f to Color.Transparent,
                                0.5f to Color.Transparent,
                                1.0f to backgroundColor.copy(alpha = 0.9f)
                            )
                        )
                    )
                    .navigationBarsPadding(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.weight(1f))

                Text(
                    text = "For Student Space",
                    style = TextStyle(
                        fontFamily = TdResTextStyles.fontsAlbert,
                        fontWeight = FontWeight.Bold,
                        fontSize = 32.sp,
                        color = contentColor
                    )
                )

                Spacer(modifier = Modifier.height(26.dp))

                SolidButtonV2Widget(
                    onClick = onExploreSpaceClick,
                    label = "Explore your Space",
                    enabled = true,
                    colorPrimary = MaterialTheme.colorScheme.primary,
                )


                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LauncherPagePreview() {
    ParikshaProLibraryTheme {
        LauncherScreen(
            onManageLibraryClick = {},
            onExploreSpaceClick = {}
        )
    }
}
