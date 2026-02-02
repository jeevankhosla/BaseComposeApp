package com.autodemo.basecomposeapp.ui.theme

import androidx.compose.material3.Typography

import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import com.autodemo.basecomposeapp.R

/*val SFPro = FontFamily(
    listOf(
        Font(resId = R.font.sfpro_text_black, weight = FontWeight.Black),
        Font(resId = R.font.sfpro_text_bold, weight = FontWeight.Bold),
        Font(resId = R.font.sfpro_text_light, weight = FontWeight.Light),
        Font(resId = R.font.sfpro_text_medium, weight = FontWeight.Medium),
        Font(resId = R.font.sfpro_text_regular, weight = FontWeight.Normal),
        Font(resId = R.font.sfpro_text_semibold, weight = FontWeight.SemiBold),
        Font(resId = R.font.sfpro_text_thin, weight = FontWeight.Thin),
        Font(resId = R.font.sfpro_text_ultralight, weight = FontWeight.ExtraLight)
    )
)*/
val SFPro = FontFamily(
    Font(R.font.sfpro_text_black, FontWeight.Black),
    Font(R.font.sfpro_text_bold, FontWeight.Bold),
    Font(R.font.sfpro_text_semibold, FontWeight.SemiBold),
    Font(R.font.sfpro_text_medium, FontWeight.Medium),
    Font(R.font.sfpro_text_regular, FontWeight.Normal),
    Font(R.font.sfpro_text_light, FontWeight.Light),
    Font(R.font.sfpro_text_thin, FontWeight.Thin),
    Font(R.font.sfpro_text_ultralight, FontWeight.ExtraLight)
)


// Set of Material typography styles to start with
val Typography = Typography(
    bodyLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    )
    /* Other default text styles to override
    titleLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 22.sp,
        lineHeight = 28.sp,
        letterSpacing = 0.sp
    ),
    labelSmall = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.5.sp
    )
    */
)

fun appTypography(
    headlineLg: TextUnit,
    headlineMd: TextUnit,
    titleLg: TextUnit,
    titleMd: TextUnit,
    bodyLg: TextUnit,
    bodyMd: TextUnit,
    bodySm: TextUnit
) = Typography(
    headlineLarge = TextStyle(
        fontFamily = SFPro,
        fontWeight = FontWeight.Black,
        fontSize = headlineLg
    ),
    headlineMedium = TextStyle(
        fontFamily = SFPro,
        fontWeight = FontWeight.Black,
        fontSize = headlineMd
    ),
    titleLarge = TextStyle(
        fontFamily = SFPro,
        fontWeight = FontWeight.Bold,
        fontSize = titleLg
    ),
    titleMedium = TextStyle(
        fontFamily = SFPro,
        fontWeight = FontWeight.Bold,
        fontSize = titleMd
    ),
    bodyLarge = TextStyle(
        fontFamily = SFPro,
        fontWeight = FontWeight.Normal,
        fontSize = bodyLg
    ),
    bodyMedium = TextStyle(
        fontFamily = SFPro,
        fontWeight = FontWeight.Normal,
        fontSize = bodyMd
    ),
    bodySmall = TextStyle(
        fontFamily = SFPro,
        fontWeight = FontWeight.Normal,
        fontSize = bodySm
    ),
    labelLarge = TextStyle(
        fontFamily = SFPro,
        fontWeight = FontWeight.Medium,
        fontSize = bodyMd
    ),
    labelMedium = TextStyle(
        fontFamily = SFPro,
        fontWeight = FontWeight.Medium,
        fontSize = bodySm
    ),
    labelSmall = TextStyle(
        fontFamily = SFPro,
        fontWeight = FontWeight.Medium,
        fontSize = 10.sp
    )
)

val CompactSmallTypography = appTypography(24.sp, 20.sp, 18.sp, 16.sp, 14.sp, 14.sp, 12.sp)
val CompactMediumTypography = appTypography(28.sp, 22.sp, 20.sp, 18.sp, 16.sp, 14.sp, 12.sp)
val CompactTypography = appTypography(32.sp, 24.sp, 22.sp, 18.sp, 16.sp, 14.sp, 12.sp)
val MediumTypography = appTypography(36.sp, 30.sp, 24.sp, 20.sp, 18.sp, 16.sp, 14.sp)
val ExpandedTypography = appTypography(42.sp, 38.sp, 28.sp, 24.sp, 20.sp, 18.sp, 16.sp)