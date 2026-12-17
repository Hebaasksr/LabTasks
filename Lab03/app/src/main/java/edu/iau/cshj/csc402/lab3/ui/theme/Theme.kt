package edu.iau.cshj.csc402.lab3.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = NexaPurple,
    onPrimary = PanelLight,
    primaryContainer = LavenderContainer,
    onPrimaryContainer = DeepPurple,
    secondary = NexaTeal,
    onSecondary = NexaNavy,
    tertiary = NexaTeal,
    onTertiary = NexaNavy,
    background = SheetLight,
    onBackground = NexaNavy,
    surface = PanelLight,
    onSurface = NexaNavy,
    surfaceVariant = CardLight,
    onSurfaceVariant = MutedLight,
    surfaceContainerHighest = CardLight,   // the default Card background
    outline = OutlineLight,
    outlineVariant = OutlineLight
)

private val DarkColorScheme = darkColorScheme(
    primary = PurpleDark,
    onPrimary = DeepPurple,
    primaryContainer = DeepPurple,
    onPrimaryContainer = LavenderContainer,
    secondary = TealDark,
    onSecondary = NexaNavy,
    tertiary = TealDark,
    onTertiary = NexaNavy,
    background = NexaNavy,
    onBackground = TextDark,
    surface = PanelDark,
    onSurface = TextDark,
    surfaceVariant = CardDark,
    onSurfaceVariant = MutedDark,
    surfaceContainerHighest = CardDark,
    outline = OutlineDark,
    outlineVariant = OutlineDark
)

/** Task 9: dynamic colour is off on purpose, so every phone shows the team's own colours. */
@Composable
fun CSC402Lab3Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        typography = Typography,
        content = content
    )
}
