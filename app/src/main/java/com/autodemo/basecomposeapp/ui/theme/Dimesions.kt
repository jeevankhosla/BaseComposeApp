package com.autodemo.basecomposeapp.ui.theme

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

data class Dimensions(
    val extraSmall: Dp = 0.dp,
    val small1: Dp = 0.dp,
    val small2: Dp = 0.dp,
    val small3: Dp = 0.dp,
    val medium1: Dp = 0.dp,
    val medium2: Dp = 0.dp,
    val medium3: Dp = 0.dp,
    val large: Dp = 0.dp,
    val buttonHeight: Dp = 40.dp,
    val logoSize: Dp = 50.dp,
    val device_horizontal_spacing: Dp = 20.dp,
    val device_horizontal_spacedBy: Dp = 20.dp,
    val device_vertical_spacing : Dp = 20.dp,
    val device_horizontal_spacing_1:Dp = 20.dp,
    val device_vertical_spacing_1 :Dp = 20.dp
)

val CompactSmallDimension = Dimensions(
    small1 = 6.dp,
    small2 = 5.dp,
    small3 = 8.dp,
    medium1 = 15.dp,
    medium2 = 26.dp,
    medium3 = 30.dp,
    large = 45.dp,
    buttonHeight = 30.dp,
    logoSize = 36.dp,
    device_horizontal_spacing = 20.dp,
    device_horizontal_spacedBy = 20.dp,
    device_vertical_spacing = 20.dp,
    device_horizontal_spacing_1 = 20.dp,
    device_vertical_spacing_1 = 20.dp
)

val CompactMediumDimension = Dimensions(
    small1 = 8.dp,
    small2 = 13.dp,
    small3 = 17.dp,
    medium1 = 25.dp,
    medium2 = 30.dp,
    medium3 = 35.dp,
    large = 65.dp,
    device_horizontal_spacing = 20.dp,
    device_horizontal_spacedBy = 20.dp,
    device_vertical_spacing = 20.dp,
    device_horizontal_spacing_1 = 20.dp,
    device_vertical_spacing_1 = 20.dp
)

val CompactDimension = Dimensions(
    small1 = 10.dp,
    small2 = 15.dp,
    small3 = 20.dp,
    medium1 = 30.dp,
    medium2 = 36.dp,
    medium3 = 40.dp,
    large = 80.dp,
    device_horizontal_spacing = 20.dp,
    device_horizontal_spacedBy = 20.dp,
    device_vertical_spacing = 20.dp,
    device_horizontal_spacing_1 = 20.dp,
    device_vertical_spacing_1 = 20.dp
)

val MediumDimension = Dimensions(
    small1 = 10.dp,
    small2 = 15.dp,
    small3 = 20.dp,
    medium1 = 30.dp,
    medium2 = 36.dp,
    medium3 = 40.dp,
    large = 110.dp,
    logoSize = 55.dp,
    device_horizontal_spacing = 35.dp,
    device_horizontal_spacedBy = 17.5.dp,
    device_vertical_spacing = 35.dp,
    device_horizontal_spacing_1 = 100.dp,
    device_vertical_spacing_1 = 35.dp
)

val ExpandedDimension = Dimensions(
    small1 = 15.dp,
    small2 = 20.dp,
    small3 = 25.dp,
    medium1 = 35.dp,
    medium2 = 30.dp,
    medium3 = 45.dp,
    large = 130.dp,
    logoSize = 72.dp,
    device_horizontal_spacing = 35.dp,
    device_horizontal_spacedBy = 17.5.dp,
    device_vertical_spacing = 35.dp,
    device_horizontal_spacing_1 = 100.dp,
    device_vertical_spacing_1 = 35.dp
)