package com.hostly.sample.designsystem.styles

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Immutable
import androidx.compose.ui.unit.Dp

/**
 * @param minHeight The height at the default text size. It is only a minimum: text scales with the
 * device's font size setting, so the button has to be able to grow with it.
 * @param padding The vertical part only shows once the text outgrows [minHeight]. It keeps large
 * text off the edges.
 */
@Immutable
data class ButtonLayoutStyle(
  val minHeight: Dp,
  val padding: PaddingValues,
)
