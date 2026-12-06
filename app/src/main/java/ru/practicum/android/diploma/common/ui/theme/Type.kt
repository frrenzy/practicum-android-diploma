package ru.practicum.android.diploma.common.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import ru.practicum.android.diploma.R

val YsDisplay = FontFamily(
    Font(R.font.ys_display_regular, FontWeight.Normal),
    Font(R.font.ys_display_medium, FontWeight.Medium),
    Font(R.font.ys_display_bold, FontWeight.Bold),
)

val HeadlineLarge = TextStyle(
    fontFamily = YsDisplay,
    fontWeight = FontWeight.Bold,
    fontSize = 32.sp,
)

val TitleLarge = TextStyle(
    fontFamily = YsDisplay,
    fontWeight = FontWeight.Medium,
    fontSize = 22.sp,
    lineHeight = 26.sp,
    letterSpacing = 0.sp,
)

val TitleMedium = TextStyle(
    fontFamily = YsDisplay,
    fontWeight = FontWeight.Medium,
    fontSize = 16.sp,
)

val BodyLarge = TextStyle(
    fontFamily = YsDisplay,
    fontWeight = FontWeight.Normal,
    fontSize = 16.sp,
    lineHeight = 19.sp,
)

val BodySmall = TextStyle(
    fontFamily = YsDisplay,
    fontWeight = FontWeight.Normal,
    fontSize = 12.sp,
    lineHeight = 16.sp,
    letterSpacing = 0.sp,
)

val AppTypography = Typography(
    headlineLarge = HeadlineLarge,
    titleLarge = TitleLarge,
    titleMedium = TitleMedium,
    bodyLarge = BodyLarge,
    bodySmall = BodySmall,
)
