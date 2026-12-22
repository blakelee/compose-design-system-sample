package com.hostly.sample.designsystem.animation

import androidx.compose.ui.graphics.Color
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

/**
 * Guards against the grey flash: a color that appears or disappears only changes its alpha.
 */
class ColorTransitionTest {
  @Test
  fun `a color appearing fades in from itself, not from black`() {
    assertEquals(
      expected = ColorTransition(
        snapTo = Blue.copy(alpha = 0f),
        animateTo = Blue,
      ),
      actual = colorTransition(
        current = Color.Unspecified,
        target = Blue,
        currentAlpha = 0f,
      ),
    )
  }

  @Test
  fun `a color disappearing keeps its hue and fades its alpha`() {
    assertEquals(
      expected = ColorTransition(
        snapTo = null,
        animateTo = Blue.copy(alpha = 0f),
      ),
      actual = colorTransition(
        current = Blue,
        target = Color.Unspecified,
        currentAlpha = 1f,
      ),
    )
  }

  @Test
  fun `an interrupted fade picks up at the alpha on screen`() {
    val transition = colorTransition(
      current = Color.Unspecified,
      target = Blue,
      currentAlpha = 0.4f,
    )
    assertEquals(
      expected = 0.4f,
      actual = transition?.snapTo?.alpha ?: -1f,
      absoluteTolerance = 0.01f,
    )
  }

  @Test
  fun `nothing to animate when nothing changes`() {
    assertNull(
      colorTransition(
        current = Color.Unspecified,
        target = Color.Unspecified,
        currentAlpha = 0f,
      ),
    )
    assertNull(
      colorTransition(
        current = Blue,
        target = Blue,
        currentAlpha = 1f,
      ),
    )
  }

  @Test
  fun `animations run in sRGB`() {
    val vector = SrgbColorConverter.convertToVector(Blue)
    assertEquals(
      expected = Blue,
      actual = SrgbColorConverter.convertFromVector(vector),
    )
  }

  private companion object {
    val Blue = Color(0xFF3259E8)
  }
}
