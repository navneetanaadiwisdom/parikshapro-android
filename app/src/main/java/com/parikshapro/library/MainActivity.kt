package com.parikshapro.library

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.parikshapro.library.ui.resources.themes.ThemeSettings
import com.parikshapro.library.ui.resources.themes.isSystemInDarkTheme
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

//        var themeSettings by mutableStateOf(
//            ThemeSettings(
//                darkTheme = resources.configuration.isSystemInDarkTheme,
//                androidTheme = Loading.shouldUseAndroidTheme,
//                disableDynamicTheming = Loading.shouldDisableDynamicTheming,
//            ),
//        )


        setContent {
            ParikshaProLibraryTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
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
        Greeting("Android")
    }
}