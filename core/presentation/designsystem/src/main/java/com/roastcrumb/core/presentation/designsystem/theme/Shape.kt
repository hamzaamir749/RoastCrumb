package com.roastcrumb.core.presentation.designsystem.theme

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp

/**
 * Material 3 shape scale.
 *  - extraSmall 4dp / small 8dp → badges, compact inline indicators
 *  - medium 16dp               → outlined text fields, social sign-in buttons, grouped form cards
 *  - large 24dp / extraLarge 28dp → hero images, bottom sheets, confirmation cards
 */
val RoastCrumbShapes = Shapes(
    extraSmall = RoundedCornerShape(4.dp),
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(28.dp),
)

/** Shapes outside the M3 scale. */
@Immutable
data class ExtendedShapes(
    /** `rounded.DEFAULT` (12dp) — general-purpose corner. */
    val default: Shape = RoundedCornerShape(12.dp),
    /** `rounded.full` — primary filled buttons, filter chips, status pills. */
    val pill: Shape = CircleShape,
)
