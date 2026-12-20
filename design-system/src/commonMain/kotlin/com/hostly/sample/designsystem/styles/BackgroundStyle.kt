package com.hostly.sample.designsystem.styles

import androidx.compose.runtime.Immutable

/**
 * A rectangle for normal use and one for keyboard focus. The focus ring is just the normal
 * rectangle with a thicker border, written once in the mapping.
 */
@Immutable
data class BackgroundStyle(
  val normal: RectangleStyle,
  val focused: RectangleStyle = normal,
)
