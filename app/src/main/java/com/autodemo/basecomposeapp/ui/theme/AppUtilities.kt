package com.autodemo.basecomposeapp.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.remember

@Composable
fun AppUtilities(
    appDimensions: Dimensions,
    content: @Composable () -> Unit,
) {

    CompositionLocalProvider(
        LocalAppDimensions provides appDimensions
    ) {
        content()
    }
}

val LocalAppDimensions = compositionLocalOf {
    CompactDimension
}
