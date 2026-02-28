package com.autodemo.basecomposeapp.core.components

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.compose.rememberNavController
import com.autodemo.basecomposeapp.core.network.InternetManager
import com.autodemo.basecomposeapp.core.network.InternetState
import com.autodemo.basecomposeapp.navigation.AppNavGraph
import com.autodemo.basecomposeapp.ui.theme.BaseComposeAppTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
abstract class BaseComposeActivity : ComponentActivity() {

    @Inject lateinit var internetManager: InternetManager

    @Composable
    abstract fun ScreenContent()

    override fun onCreate(savedInstanceState: Bundle?) {
        // Handle the splash screen transition.
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)

        internetManager.enable()

        setContent {
            val internetState by internetManager.networkState.collectAsState()

            BaseComposeAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {

                    Column(modifier = Modifier.fillMaxSize()) {

                        // ✅ Banner ALWAYS on top
                        if (internetManager.isEnabled()
                            && internetState is InternetState.Unavailable
                        ) {
                            NoInternetBanner()
                        }

                        CompositionLocalProvider(
                            LocalInternetState provides internetState
                        ) {
                            ScreenContent()
                        }
                    }
                }
            }
        }
    }
}