package com.parikshapro.library

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.util.trace
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.WindowCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.parikshapro.library.ui.MainViewModel
import com.parikshapro.library.ui.nav.app.NavGraphApp
import com.parikshapro.library.ui.resources.themes.TdThemeM3
import com.parikshapro.library.ui.resources.themes.ThemeSettings
import com.parikshapro.library.ui.resources.themes.isSystemInDarkTheme
import com.parikshapro.library.ui.sections.appupdate.ForceUpdateDialog
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import timber.log.Timber

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {

        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
//        WindowCompat.setDecorFitsSystemWindows(window, false) // This is important!

        var keepSplashScreen = true
//        enableEdgeToEdge()


        splashScreen.setKeepOnScreenCondition {
            keepSplashScreen
        }

        lifecycleScope.launch {
            delay(1000)
            keepSplashScreen = false
        }

        var themeSettings by mutableStateOf(
            ThemeSettings(
                darkTheme = resources.configuration.isSystemInDarkTheme,
            ),
        )


        // Update the uiState
        lifecycleScope.launch {
            lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
//                combine(
//                    isSystemInDarkTheme()
////                    viewModel.uiState,
//                ) { systemDark ->
//                    ThemeSettings(
//                        darkTheme = systemDark)
//                }
                Timber.d("parikshaEdgeToEdge lifecycle 1: ")


                isSystemInDarkTheme().map { systemDark ->
                    ThemeSettings(
                        darkTheme = systemDark
                    )
                }
                    .onEach { themeSettings = it }
                    .map { it.darkTheme }
                    .distinctUntilChanged()
                    .collect { darkTheme ->

                        Timber.d("parikshaEdgeToEdge darkTheme 1: ${darkTheme}")

                        trace("parikshaEdgeToEdge") {
                            // Turn off the decor fitting system windows, which allows us to handle insets,
                            // including IME animations, and go edge-to-edge.
                            // This is the same parameters as the default enableEdgeToEdge call, but we manually
                            // resolve whether or not to show dark theme using uiState, since it can be different
                            // than the configuration's dark theme value based on the user preference.

                            Timber.d("parikshaEdgeToEdge darkTheme: ${darkTheme}")
                            enableEdgeToEdge(
                                statusBarStyle = SystemBarStyle.auto(
                                    lightScrim = android.graphics.Color.TRANSPARENT,
                                    darkScrim = android.graphics.Color.TRANSPARENT,
                                ) { darkTheme },
                                navigationBarStyle = SystemBarStyle.auto(
                                    lightScrim = TdThemeM3.lightScrim,
                                    darkScrim = TdThemeM3.darkScrim,
                                ) { darkTheme },
                            )
                        }
                    }
            }
        }
        // TODO uncomment viewModel.checkForceUpdate(BuildConfig.VERSION_CODE)
//        viewModel.checkForceUpdate(BuildConfig.VERSION_CODE)

        setContent {

            ParikshaProLibraryTheme(
                dynamicColor = false,
                darkTheme = themeSettings.darkTheme

            ) {

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppRoot(viewModel, openPlayStore = { openPlayStore(it) })
//                    NavGraphApp()
                }
            }
        }
    }


    fun openPlayStore(context: Context) {
        val appPackageName = context.packageName
        try {
            context.startActivity(
                Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("market://details?id=$appPackageName")
                )
            )
        } catch (e: ActivityNotFoundException) {
            context.startActivity(
                Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("https://play.google.com/store/apps/details?id=$appPackageName")
                )
            )
        }
    }
}

@Composable
fun AppRoot(viewModel: MainViewModel, openPlayStore: (Context) -> Unit) {

    val context = LocalContext.current

    Box {
        NavGraphApp()

        if (viewModel.forceUpdateRequired) {
            ForceUpdateDialog(
                onUpdateClick = {
                    openPlayStore(context)
                }
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun MainPreview() {
    ParikshaProLibraryTheme {

        NavGraphApp()
//        Greeting("Android")
    }
}