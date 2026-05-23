package com.midasapps.midasdesign.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import com.midasapps.midasdesign.tokens.MidasPink40
import com.midasapps.midasdesign.tokens.MidasPink80
import com.midasapps.midasdesign.tokens.MidasPurple40
import com.midasapps.midasdesign.tokens.MidasPurple80
import com.midasapps.midasdesign.tokens.MidasPurpleGrey40
import com.midasapps.midasdesign.tokens.MidasPurpleGrey80

internal val MidasLightColorScheme = lightColorScheme(
    primary = MidasPurple40,
    secondary = MidasPurpleGrey40,
    tertiary = MidasPink40
)

internal val MidasDarkColorScheme = darkColorScheme(
    primary = MidasPurple80,
    secondary = MidasPurpleGrey80,
    tertiary = MidasPink80
)
