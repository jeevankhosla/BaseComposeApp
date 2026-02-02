package com.autodemo.basecomposeapp.core.components


import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.autodemo.basecomposeapp.core.network.InternetManager
import com.autodemo.basecomposeapp.core.network.InternetState
import kotlinx.coroutines.flow.collectLatest


val LocalInternetState = staticCompositionLocalOf<InternetState> {
    InternetState.Available
}

@Composable
fun rememberInternetState(
    internetManager: InternetManager
): State<InternetState> {
    val state = remember {
        mutableStateOf<InternetState>(InternetState.Available)
    }

    LaunchedEffect(Unit) {
        internetManager.networkState.collectLatest {
            state.value = it
        }
    }

    return state
}

@Composable
fun NoInternetBanner(
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        color = Color.Red
    ) {
        Text(
            text = "No Internet Connection",
            color = Color.White,
            modifier = Modifier.padding(12.dp)
        )
    }
}

/* ---------------------------------------------------
   PERMISSION HANDLING
--------------------------------------------------- */

@Composable
fun AppSnackbar(
    snackbarHostState: SnackbarHostState
) {
    SnackbarHost(
        hostState = snackbarHostState,
        snackbar = { data ->
            Snackbar(
                snackbarData = data,
                containerColor = MaterialTheme.colorScheme.inverseSurface,
                contentColor = MaterialTheme.colorScheme.inverseOnSurface
            )
        }
    )
}