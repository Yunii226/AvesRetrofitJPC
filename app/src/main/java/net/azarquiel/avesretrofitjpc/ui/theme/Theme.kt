package net.azarquiel.avesretrofitjpc.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = Forest,
    onPrimary = Color.White,
    primaryContainer = Sage,
    onPrimaryContainer = ForestDark,
    secondary = Leaf,
    onSecondary = Color.White,
    tertiary = Amber,
    onTertiary = Color.White,
    background = Cream,
    onBackground = ForestDark,
    surface = Color.White,
    onSurface = ForestDark,
    surfaceVariant = SageSoft,
    onSurfaceVariant = Leaf,
)

private val DarkColorScheme = darkColorScheme(
    primary = ForestLight,
    onPrimary = ForestDark,
    primaryContainer = Forest,
    onPrimaryContainer = Sage,
    secondary = ForestLight,
    onSecondary = ForestDark,
    tertiary = Amber,
    onTertiary = NightGreen,
    background = NightGreen,
    onBackground = Sage,
    surface = NightSurface,
    onSurface = Sage,
    surfaceVariant = NightSurface,
    onSurfaceVariant = ForestLight,
)

@Composable
fun AvesRetrofitJPCTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    // Color fijo de la marca para una identidad visual consistente
    // (sin dynamic color, que cambiaría la paleta según el fondo del móvil).
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
