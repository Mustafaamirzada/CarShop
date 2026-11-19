package com.example.carshop.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val CarShopColorScheme = darkColorScheme(
    primary = Gold,
    onPrimary = InkBlack,
    secondary = CoralRed,
    onSecondary = InkBlack,
    tertiary = Gold,
    background = InkBlack,
    onBackground = SoftWhite,
    surface = Graphite,
    onSurface = SoftWhite,
    surfaceVariant = Slate,
    onSurfaceVariant = MistGray,
    outline = OutlineGray,
    error = CoralRed
)

@Composable
fun CarShopTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = CarShopColorScheme,
        typography = Typography,
        content = content
    )
}
