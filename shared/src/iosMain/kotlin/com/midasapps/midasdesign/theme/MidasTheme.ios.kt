package com.midasapps.midasdesign.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import com.midasapps.midasdesign.typography.midasTypography

@Composable
actual fun MidasTheme(
    darkTheme: Boolean,
    dynamicColor: Boolean,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) MidasDarkColorScheme else MidasLightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = midasTypography(),
        content = content
    )
}
