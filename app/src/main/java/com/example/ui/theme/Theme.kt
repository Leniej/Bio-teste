package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF0284c7), // Sky Blue
    onPrimary = Color.White,
    primaryContainer = Color(0xFFe0f2fe),
    onPrimaryContainer = Color(0xFF0369a1),
    secondary = Color(0xFF0d9488),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFccfbf1),
    onSecondaryContainer = Color(0xFF0f766e),
    background = Color(0xFFf8fafc),
    onBackground = Color(0xFF0f172a),
    surface = Color(0xFFffffff),
    onSurface = Color(0xFF0f172a),
    surfaceVariant = Color(0xFFf1f5f9),
    onSurfaceVariant = Color(0xFF475569)
)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF38bdf8),
    onPrimary = Color(0xFF0f172a),
    primaryContainer = Color(0xFF0369a1),
    onPrimaryContainer = Color(0xFFe0f2fe),
    secondary = Color(0xFF2dd4bf),
    onSecondary = Color(0xFF0f172a),
    secondaryContainer = Color(0xFF0f766e),
    onSecondaryContainer = Color(0xFFccfbf1),
    background = Color(0xFF0f172a),
    onBackground = Color(0xFFf8fafc),
    surface = Color(0xFF1e293b),
    onSurface = Color(0xFFf8fafc),
    surfaceVariant = Color(0xFF334155),
    onSurfaceVariant = Color(0xFF94a3b8)
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
