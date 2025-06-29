package com.parikshapro.library.ui.labs

import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable

import androidx.navigation.compose.navigation
import com.parikshapro.library.ui.labs.root.LabsPage
import com.parikshapro.library.ui.labs.ui.LabsUiPage
import com.parikshapro.library.ui.labs.widgets.LabsWidgetsPage

/**
 * Created by Niraj on 15-12-2023.
 */
sealed class NavDirectionsLabs (val route: String) {
    object Root: NavDirectionsLabs("labsRoot")
//    object MutliNav: NavDirectionsLabs("multi-nav")
    object Widgets: NavDirectionsLabs("widgets")

    object Ui: NavDirectionsLabs("ui")

}

//@OptIn(ExperimentalPagerApi::class)
fun NavGraphBuilder.labsGraph(navController: NavController){
    navigation(startDestination = NavDirectionsLabs.Root.route, route = "labs1") {
//        composable(NavDirectionsLabs.Root.route) { LabsPage(navController) }
        composable(NavDirectionsLabs.Root.route) { LabsPage(
            viewModel = hiltViewModel(it), it
        ) }
        composable(NavDirectionsLabs.Ui.route) { LabsUiPage(navController) }
//        composable(NavDirectionsLabs.MutliNav.route) { LabMultiNavPage() }
        composable(NavDirectionsLabs.Widgets.route) { LabsWidgetsPage() }

    }
}