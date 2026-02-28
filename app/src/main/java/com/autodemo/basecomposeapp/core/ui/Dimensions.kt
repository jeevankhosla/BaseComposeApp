package com.autodemo.basecomposeapp.core.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Scalable DP extension for Int
 */
val Int.sdp: Dp
    @Composable
    get() = this.sdpGet()

/**
 * Scalable SP extension for Int
 */
val Int.ssp: TextUnit
    @Composable
    get() = this.sspGet()

/**
 * Scalable DP extension for Double
 */
val Double.sdp: Dp
    @Composable
    get() = this.sdpGet()

/**
 * Scalable SP extension for Double
 */
val Double.ssp: TextUnit
    @Composable
    get() = this.sspGet()

@Composable
private fun Int.sdpGet(): Dp {
    val configuration = LocalConfiguration.current
    // Use smallestScreenWidthDp to handle landscape mode appropriately
    val screenWidth = configuration.smallestScreenWidthDp
    val ratio = screenWidth / 360f
    return (this * ratio).dp
}

@Composable
private fun Int.sspGet(): TextUnit {
    val configuration = LocalConfiguration.current
    val screenWidth = configuration.smallestScreenWidthDp
    val ratio = screenWidth / 360f
    return (this * ratio).sp
}

@Composable
private fun Double.sdpGet(): Dp {
    val configuration = LocalConfiguration.current
    val screenWidth = configuration.smallestScreenWidthDp
    val ratio = screenWidth / 360f
    return (this * ratio).dp
}

@Composable
private fun Double.sspGet(): TextUnit {
    val configuration = LocalConfiguration.current
    val screenWidth = configuration.smallestScreenWidthDp
    val ratio = screenWidth / 360f
    return (this * ratio).sp
}
