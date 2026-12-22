package com.hostly.sample.designsystem.tokens

import androidx.compose.ui.graphics.Color

/**
 * The steps of an accent ramp that tokens use. Swap the ramp and every state still works.
 */
data class AccentRamp(
  val c100: Color,
  val c400: Color,
  val c500: Color,
  val c600: Color,
  val c700: Color,
  val c800: Color,
) {
  companion object {
    val Blue = AccentRamp(
      c100 = Primitives.Blue100,
      c400 = Primitives.Blue400,
      c500 = Primitives.Blue500,
      c600 = Primitives.Blue600,
      c700 = Primitives.Blue700,
      c800 = Primitives.Blue800,
    )
  }
}
