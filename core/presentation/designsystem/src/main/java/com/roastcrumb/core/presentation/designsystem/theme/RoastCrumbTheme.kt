package com.roastcrumb.core.presentation.designsystem.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import android.provider.Settings
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.runtime.ReadOnlyComposable

val LocalSpacing = staticCompositionLocalOf { Spacing() }
val LocalMotion = staticCompositionLocalOf { Motion() }
val LocalExtendedShapes = staticCompositionLocalOf { ExtendedShapes() }

private const val EXPANDED_WIDTH_DP = 600

/**
 * Roast & Crumb theme.
 *
 * @param dynamicColor Material You wallpaper colors on Android 12+. Off by default
 * so the espresso/crema brand palette is preserved.
 */
@Composable
fun RoastCrumbTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val context = LocalContext.current

    val colorScheme = if(darkTheme) DarkColors else LightColors

    val reduceMotion = remember(context) {
        Settings.Global.getFloat(
            context.contentResolver,
            Settings.Global.ANIMATOR_DURATION_SCALE,
            1f,
        ) == 0f
    }

    CompositionLocalProvider(
        LocalSpacing provides Spacing(),
        LocalMotion provides Motion(reduceMotion = reduceMotion),
        LocalExtendedShapes provides ExtendedShapes(),
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            shapes = RoastCrumbShapes,
            content = content,
        )
    }
}

/**
 * Single access point for all tokens:
 * `RoastCrumbTheme.colors.primary`, `RoastCrumbTheme.spacing.pageMargin`,
 * `RoastCrumbTheme.extendedTypography.monoMedium`, `RoastCrumbTheme.motion.stateChange()`.
 */
object RoastCrumbTheme {
    val colors: ColorScheme
        @Composable @ReadOnlyComposable get() = MaterialTheme.colorScheme

    val typography: Typography
        @Composable @ReadOnlyComposable get() = MaterialTheme.typography

    val shapes: Shapes
        @Composable @ReadOnlyComposable get() = MaterialTheme.shapes


    val extendedShapes: ExtendedShapes
        @Composable @ReadOnlyComposable get() = LocalExtendedShapes.current

    val spacing: Spacing
        @Composable @ReadOnlyComposable get() = LocalSpacing.current

    val motion: Motion
        @Composable @ReadOnlyComposable get() = LocalMotion.current
}
