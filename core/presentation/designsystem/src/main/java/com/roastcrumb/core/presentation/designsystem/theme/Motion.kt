package com.roastcrumb.core.presentation.designsystem.theme

import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.Easing
import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Immutable

/** Material 3 emphasized easing curves. */
object RoastCrumbEasing {
    /** state-change — buttons, chips, password-visibility toggles. */
    val Standard: Easing = CubicBezierEasing(0.2f, 0f, 0f, 1f)
    /** surface-enter — screens and sheets coming in. */
    val EmphasizedDecelerate: Easing = CubicBezierEasing(0.05f, 0.7f, 0.1f, 1f)
    /** surface-exit — screens and sheets leaving. */
    val EmphasizedAccelerate: Easing = CubicBezierEasing(0.3f, 0f, 0.8f, 0.15f)
}

/**
 * Motion tokens. Animate only transform, alpha and color.
 * When [reduceMotion] is true (system "Remove animations" / animator scale 0),
 * every spec collapses to an instant snap.
 */
@Immutable
data class Motion(
    val stateChangeMillis: Int = 150,
    val surfaceEnterMillis: Int = 280,
    val surfaceExitMillis: Int = 180,
    val reduceMotion: Boolean = false,
) {
    fun <T> stateChange(): FiniteAnimationSpec<T> =
        if (reduceMotion) snap() else tween(stateChangeMillis, easing = RoastCrumbEasing.Standard)

    fun <T> surfaceEnter(): FiniteAnimationSpec<T> =
        if (reduceMotion) snap() else tween(surfaceEnterMillis, easing = RoastCrumbEasing.EmphasizedDecelerate)

    fun <T> surfaceExit(): FiniteAnimationSpec<T> =
        if (reduceMotion) snap() else tween(surfaceExitMillis, easing = RoastCrumbEasing.EmphasizedAccelerate)
}