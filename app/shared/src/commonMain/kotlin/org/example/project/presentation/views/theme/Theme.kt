
package org.example.project.presentation.views.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val lightScheme = lightColorScheme(
    primary = Rosa,
    onPrimary = Negro,
    primaryContainer = Rosa,
    onPrimaryContainer = Negro,
    secondary = RosaFrambuesa,
    onSecondary = Blanco,
    secondaryContainer = Crema,
    onSecondaryContainer = Negro,
    tertiary = Fucsia,
    onTertiary = Blanco,
    tertiaryContainer = RosaClaro,
    onTertiaryContainer = Negro,
    error = ColorError,
    onError = Blanco,
    background = BlancoRosa,
    onBackground = Negro,
    surface = Blanco,
    onSurface = Negro,
    surfaceVariant = RosaClaro,
    onSurfaceVariant = Gris,
    outline = BordeRosa,
    outlineVariant = BordeRosa
)

private val darkScheme = darkColorScheme(
    primary = RosaOscuro,
    onPrimary = Negro,
    primaryContainer = SuperficieOscura,
    onPrimaryContainer = TextoClaro,
    secondary = RosaFrambuesa,
    onSecondary = Blanco,
    secondaryContainer = SuperficieOscura,
    onSecondaryContainer = TextoClaro,
    tertiary = Fucsia,
    onTertiary = Blanco,
    tertiaryContainer = RosaOscuro,
    onTertiaryContainer = Negro,
    error = ColorError,
    onError = Blanco,
    background = FondoOscuro,
    onBackground = TextoClaro,
    surface = SuperficieOscura,
    onSurface = TextoClaro,
    surfaceVariant = SuperficieOscura,
    onSurfaceVariant = RosaClaro,
    outline = RosaOscuro,
    outlineVariant = Gris
)

@Composable
fun AppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) {
        darkScheme
    } else {
        lightScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography(),
        content = content
    )
}