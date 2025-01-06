package com.parikshapro.library

import android.os.Bundle
import android.view.View
import android.view.ViewTreeObserver
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.util.trace
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.parikshapro.library.ui.MainViewModel
import com.parikshapro.library.ui.nav.NavGraphApp
import com.parikshapro.library.ui.resources.themes.ParikshaProM3Theme
import com.parikshapro.library.ui.resources.themes.TdThemeM3
import com.parikshapro.library.ui.resources.themes.ThemeSettings
import com.parikshapro.library.ui.resources.themes.isSystemInDarkTheme
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.combine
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

        var keepSplashScreen = true
//        enableEdgeToEdge()

//        val content: View = findViewById(android.R.id.content)
//        content.viewTreeObserver.addOnPreDrawListener(
//            ViewTreeObserver.OnPreDrawListener { // Check whether the initial data is ready.
////                delay(500)
//                true
//                /* TODO viewModel operation
//
//                                 return if (viewModel.isReady) {
//                                // The content is ready. Start drawing.
//                                content.viewTreeObserver.removeOnPreDrawListener(this)
//                                true
//                            } else {
//                                // The content isn't ready. Suspend.
//                                false
//                            }*/
//            }
//        )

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

//        var themeSettings by mutableStateOf(
//            ThemeSettings(
//                darkTheme = resources.configuration.isSystemInDarkTheme,
//                androidTheme = Loading.shouldUseAndroidTheme,
//                disableDynamicTheming = Loading.shouldDisableDynamicTheming,
//            ),
//        )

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


                isSystemInDarkTheme().map {systemDark ->
                    ThemeSettings(
                        darkTheme = systemDark)  }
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


        setContent {

            ParikshaProM3Theme(
                darkTheme = themeSettings.darkTheme

            ) {

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
//                    Greeting("Android")
                    NavGraphApp()

                }
//
//                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    Greeting(
//                        name = "Android",
//                        modifier = Modifier.padding(innerPadding)
//                    )
//                }

            }
//            ParikshaProLibraryTheme {
//                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    Greeting(
//                        name = "Android",
//                        modifier = Modifier.padding(innerPadding)
//                    )
//                }
//            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello H2 $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ParikshaProLibraryTheme {

        NavGraphApp()
//        Greeting("Android")
    }
}