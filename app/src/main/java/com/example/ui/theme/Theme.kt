package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val EarningCodeColorScheme = darkColorScheme(
    primary = EmeraldMain,
    onPrimary = Color(0xFF03140E),
    primaryContainer = EmeraldContainer,
    onPrimaryContainer = EmeraldBright,
    secondary = GoldAccent,
    onSecondary = Color(0xFF1F1200),
    secondaryContainer = GoldContainer,
    onSecondaryContainer = GoldBright,
    tertiary = TealHighlight,
    onTertiary = Color(0xFF042622),
    background = ObsidianBg,
    onBackground = TextPrimary,
    surface = ObsidianSurface,
    onSurface = TextPrimary,
    surfaceVariant = ObsidianSurfaceHigh,
    onSurfaceVariant = TextSecondary,
    outline = GlassBorderStrong,
    outlineVariant = GlassBorder,
    error = ErrorRose,
    onError = Color(0xFF28050E),
    errorContainer = ErrorContainer,
    onErrorContainer = Color(0xFFFFD9E0)
)

val EarningCodeShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(26.dp)
)

@Composable
fun EarningCodeTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = EarningCodeColorScheme,
        typography = EarningCodeTypography,
        shapes = EarningCodeShapes,
        content = content
    )
}
