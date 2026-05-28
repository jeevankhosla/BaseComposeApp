package com.autodemo.basecomposeapp.core.components


import android.app.Activity
import android.os.Build
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewDynamicColors
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import com.autodemo.basecomposeapp.core.network.InternetManager
import com.autodemo.basecomposeapp.core.network.InternetState
import com.autodemo.basecomposeapp.ui.theme.BaseComposeAppTheme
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
fun SystemBarsStyle(
    darkTheme: Boolean,
    color: Color
) {
    val context = LocalContext.current
    val view = LocalView.current

    DisposableEffect(darkTheme) {
        if (context is Activity) {
            val window = context.window
            val controller = WindowCompat.getInsetsController(window, view)

            window.statusBarColor = color.toArgb()
            controller.isAppearanceLightStatusBars = !darkTheme
        }
        onDispose {}
    }
}

@Composable
fun SystemUiController(
    statusBarColor: Color,
    navigationBarColor: Color,
    darkTheme: Boolean,
    isEdgeToEdge: Boolean
) {
    val context = LocalContext.current
    val view = LocalView.current

    DisposableEffect(statusBarColor, navigationBarColor, darkTheme, isEdgeToEdge) {
        if (context is Activity) {
            val window = context.window
            val controller = WindowCompat.getInsetsController(window, view)

            // ✅ Status bar color logic
            window.statusBarColor =
                if (isEdgeToEdge) Color.Transparent.toArgb()
                else statusBarColor.toArgb()

            // ✅ Navigation bar color
            window.navigationBarColor = navigationBarColor.toArgb()

            // ✅ Icon colors (light/dark)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                controller.isAppearanceLightStatusBars = !darkTheme
            }

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                controller.isAppearanceLightNavigationBars = !darkTheme
            }
        }

        onDispose {}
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
/**
 * Very large header text, typically used for prominent screens or hero sections.
 */
@Composable
fun HeaderText(
    text: String,
    modifier: Modifier = Modifier,
    style : TextStyle = MaterialTheme.typography.headlineMedium,
    color: Color = MaterialTheme.colorScheme.background,
    textAlign: TextAlign? = null,
    maxLines: Int = Int.MAX_VALUE,
    overflow: TextOverflow = TextOverflow.Clip
) {
    Text(
        text = text,
        modifier = modifier,
        color = color,
        style = style,
        textAlign = textAlign,
        maxLines = maxLines,
        overflow = overflow
    )
}

/**
 * Standard Title text, generally used for App Bars or Top-level section headings.
 */
@Composable
fun TitleText(
    text: String,
    modifier: Modifier = Modifier,
    style : TextStyle = MaterialTheme.typography.titleLarge,
    color: Color = MaterialTheme.colorScheme.background,
    textAlign: TextAlign? = null,
    maxLines: Int = Int.MAX_VALUE,
    overflow: TextOverflow = TextOverflow.Clip
) {
    Text(
        text = text,
        modifier = modifier,
        color = color,
        style = style,
        textAlign = textAlign,
        maxLines = maxLines,
        overflow = overflow
    )
}

/**
 * Primary body text, typically used for main readable content and descriptions.
 */
@Composable
fun BodyText(
    text: String,
    modifier: Modifier = Modifier,
    style : TextStyle = MaterialTheme.typography.bodyLarge,
    color: Color = MaterialTheme.colorScheme.background,
    textAlign: TextAlign? = null,
    maxLines: Int = Int.MAX_VALUE,
    overflow: TextOverflow = TextOverflow.Clip
) {
    Text(
        text = text,
        modifier = modifier,
        color = color,
        style = style,
        textAlign = textAlign,
        maxLines = maxLines,
        overflow = overflow
    )
}

/**
 * Smaller detail text, often used for captions, timestamps, or secondary info.
 */
@Composable
fun SubText(
    text: String,
    modifier: Modifier = Modifier,
    style : TextStyle = MaterialTheme.typography.bodySmall,
    color: Color = MaterialTheme.colorScheme.onSurfaceVariant,
    textAlign: TextAlign? = null,
    maxLines: Int = Int.MAX_VALUE,
    overflow: TextOverflow = TextOverflow.Clip
) {
    Text(
        text = text,
        modifier = modifier,
        color = color,
        style = style,
        textAlign = textAlign,
        maxLines = maxLines,
        overflow = overflow
    )
}

/**
 * Prominent small text, used inside Buttons, Tags, or small structured UI elements.
 */
@Composable
fun LabelText(
    text: String,
    modifier: Modifier = Modifier,
    style : TextStyle = MaterialTheme.typography.labelMedium,
    color: Color = MaterialTheme.colorScheme.onSurface,
    textAlign: TextAlign? = null,
    maxLines: Int = 1,
    overflow: TextOverflow = TextOverflow.Ellipsis
) {
    Text(
        text = text,
        modifier = modifier,
        color = color,
        style = style,
        textAlign = textAlign,
        maxLines = maxLines,
        overflow = overflow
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
@PreviewLightDark
@PreviewScreenSizes
@Preview(showBackground = true)
@Composable
fun AppTextPreview() {
    BaseComposeAppTheme {
        Column() {
            HeaderText(text = "Hello, AppText!", color = Color(0xFF5F6368))
            HeaderText(text = "Hello, AppText!", color = Color(0xFF9AA0A6))
            TitleText(text = "Hello, AppText!")
            BodyText(text = "Hello, AppText!")
            SubText(text = "Hello, AppText!")
            LabelText(text = "Hello, AppText!")
        }
    }
}
