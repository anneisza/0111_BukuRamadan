package com.example.bukuramadan.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = HijauUtama,
    secondary = HijauTua,
    error = Merah,
)

private val LightColorScheme = lightColorScheme(
    primary = HijauUtama,
    onPrimary = Color.White,
    secondary = HijauTua,
    secondaryContainer = AbuMuda,
    onSecondaryContainer = TeksGelap,
    background = Color.White,
    surface = Color.White,
    onBackground = TeksGelap,
    onSurface = TeksGelap,
    outline = TeksGelap,
    error = Merah

)

@Composable
fun BukuRamadanTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}