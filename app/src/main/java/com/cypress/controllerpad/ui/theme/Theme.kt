package com.cypress.controllerpad.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.cypress.controllerpad.domain.model.ThemeOption

private fun schemeFor(option: ThemeOption) = when (option) {
    ThemeOption.MIDNIGHT -> darkColorScheme(
        primary = AccentBlue,
        secondary = AccentGreen,
        tertiary = AccentAmber,
        background = MidnightBackground,
        surface = MidnightSurface,
        surfaceVariant = MidnightSurfaceAlt,
        onPrimary = Color.White,
        onBackground = TextPrimary,
        onSurface = TextPrimary,
        onSurfaceVariant = TextSecondary
    )

    ThemeOption.GRAPHITE -> darkColorScheme(
        primary = Color(0xFFB7C4D6),
        secondary = Color(0xFF60C2A5),
        tertiary = Color(0xFFE2B772),
        background = Color(0xFF101214),
        surface = Color(0xFF1A1E22),
        surfaceVariant = Color(0xFF252B31),
        onPrimary = Color(0xFF0F1215),
        onBackground = Color(0xFFE9EDF2),
        onSurface = Color(0xFFE9EDF2),
        onSurfaceVariant = Color(0xFFB4BDC8)
    )

    ThemeOption.OCEANIC -> darkColorScheme(
        primary = Color(0xFF58B7D3),
        secondary = Color(0xFF7DDEB1),
        tertiary = Color(0xFF81A5FF),
        background = Color(0xFF08141A),
        surface = Color(0xFF11232B),
        surfaceVariant = Color(0xFF17303A),
        onPrimary = Color(0xFF072029),
        onBackground = Color(0xFFE6F7FB),
        onSurface = Color(0xFFE6F7FB),
        onSurfaceVariant = Color(0xFF9EC3CE)
    )
}

@Composable
fun ControllerPadTheme(
    themeOption: ThemeOption,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = schemeFor(themeOption),
        typography = ControllerTypography,
        content = content
    )
}
