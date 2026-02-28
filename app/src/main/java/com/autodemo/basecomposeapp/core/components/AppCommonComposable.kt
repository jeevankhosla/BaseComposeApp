package com.autodemo.basecomposeapp.core.components


import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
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

@Composable
fun BaseAlertDialog(
    title: String,
    message: String,
    confirmText: String = "OK",
    dismissText: String = "Cancel",
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            TextButton(onClick = onConfirm) {
                Text(confirmText)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(dismissText)
            }
        },
        title = { Text(title) },
        text = { Text(message) }
    )
}


@Composable
fun FullScreenLoader(
    visible: Boolean
) {
    if (visible) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
    }
}

@Composable
fun PrimaryButton(
    text: String,
    onClick: () -> Unit,
    enabled: Boolean = true,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier.fillMaxWidth()
    ) {
        Text(text)
    }
}

@Composable
fun AppText(
    text: String,
    style: TextStyle = MaterialTheme.typography.bodyMedium,
    modifier: Modifier = Modifier
) {
    Text(
        text = text,
        style = style,
        modifier = modifier
    )
}

@Composable
fun BaseSlider(
    value: Float,
    onValueChange: (Float) -> Unit,
    valueRange: ClosedFloatingPointRange<Float>,
    enabled: Boolean = true
) {
    Slider(
        value = value,
        onValueChange = onValueChange,
        valueRange = valueRange,
        enabled = enabled
    )
}


@Composable
fun EmptyState(
    message: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(message)
    }
}


@Composable
fun AppSnackbarHost(
    hostState: SnackbarHostState
) {
    SnackbarHost(hostState = hostState)
}

@Composable
fun BaseScreen(
    title: String,
    showBack: Boolean = false,
    onBack: (() -> Unit)? = null,
    loading: Boolean = false,
    content: @Composable () -> Unit
) {
    Scaffold(
        topBar = {
            BaseAppBar(
                title = title,
                showBack = showBack,
                onBackClick = onBack
            )
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding)) {
            content()
            FullScreenLoader(loading)
        }
    }
}
