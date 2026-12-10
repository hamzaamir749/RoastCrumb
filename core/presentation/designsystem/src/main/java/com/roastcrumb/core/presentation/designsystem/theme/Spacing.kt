package com.roastcrumb.core.presentation.designsystem.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * 4dp / 8dp spacing grid.
 * Header/hero zones: lg–xl (24–32dp). Form-field stacks: 12–16dp.
 */
@Immutable
data class Spacing(
    val xs: Dp = 4.dp,          // gutter-xs
    val sm: Dp = 8.dp,          // gutter-sm
    val fieldGap: Dp = 12.dp,   // tight form stacks (spec: 12–16dp)
    val md: Dp = 16.dp,         // gutter-md
    val lg: Dp = 24.dp,         // gutter-lg
    val xl: Dp = 32.dp,         // gutter-xl
    val section: Dp = 40.dp,    // section
    val pageMargin: Dp = 24.dp, // page-margin (horizontal)
)
