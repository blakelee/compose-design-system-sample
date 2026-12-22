package com.hostly.sample.designsystem

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import com.hostly.sample.designsystem.core.States
import com.hostly.sample.designsystem.theme.Stylesheet
import com.hostly.sample.designsystem.tokens.ColorTokens
import com.hostly.sample.designsystem.tokens.DarkColors
import com.hostly.sample.designsystem.tokens.DefaultDimensions
import com.hostly.sample.designsystem.tokens.LightColors
import com.hostly.sample.designsystem.tokens.Typography
import kotlin.math.max
import kotlin.math.min
import kotlin.test.Test
import kotlin.test.assertTrue

/**
 * Text has to be readable in both themes: at least 4.5 to 1 against what it sits on (WCAG AA).
 */
class ColorContrastTest {
  @Test
  fun `light text is readable`() {
    assertReadable(LightColors())
  }

  @Test
  fun `dark text is readable`() {
    assertReadable(DarkColors())
  }

  /**
   * These controls are drawn on the row, and both react to the same press, so their colors have to
   * be checked together. 3 to 1 is the WCAG minimum for controls.
   */
  @Test
  fun `a control that is off stands out on a pressed or hovered row`() {
    listOf(LightColors(), DarkColors()).forEach { colors ->
      val stylesheet = Stylesheet(
        colors = colors,
        dimensions = DefaultDimensions,
        typography = Typography.Default,
      )
      val row = stylesheet.rowStyle
      listOf(States.Pressed, States.Hovered).forEach { state ->
        val rowColor = row.background.color.colorFor(States.Enabled, state)
        val controls = mapOf(
          "checkbox" to row.checkboxStyle.box.borderColor,
          "switch" to row.switchStyle.track.color,
        )
        controls.forEach { (name, control) ->
          val ratio = contrast(control.colorFor(States.Enabled, state), rowColor)
          assertTrue(
            actual = ratio >= MinimumControlContrast,
            message = "The $name has a contrast of $ratio in state $state",
          )
        }
      }
    }
  }

  private fun assertReadable(colors: ColorTokens) {
    val pairs = mapOf(
      "textPrimary" to (colors.textPrimary to colors.surfaceBackground),
      "textSecondary" to (colors.textSecondary to colors.surfaceBackground),
      "textAccent" to (colors.textAccent to colors.surfaceBackground),
      "textDanger" to (colors.textDanger to colors.surfaceBackground),
      "textOnAccent" to (colors.textOnAccent to colors.surfaceAccent),
      "textOnAccent, hovered" to (colors.textOnAccent to colors.surfaceAccentHover),
      "textOnAccent, pressed" to (colors.textOnAccent to colors.surfaceAccentPressed),
      "textPrimary on a menu" to (colors.textPrimary to colors.surfaceElevated),
      "textSecondary on a dialog" to (colors.textSecondary to colors.surfaceElevated),
      "textDanger on a menu" to (colors.textDanger to colors.surfaceElevated),
      "textOnDanger" to (colors.textOnDanger to colors.surfaceDanger),
      "textOnDanger, pressed" to (colors.textOnDanger to colors.surfaceDangerPressed),
      "textOnPrimary" to (colors.textOnPrimary to colors.surfacePrimary),
      "textOnPrimary, hovered" to (colors.textOnPrimary to colors.surfacePrimaryHover),
      "textOnPrimary, pressed" to (colors.textOnPrimary to colors.surfacePrimaryPressed),
    )
    pairs.forEach { (name, pair) ->
      val (text, surface) = pair
      val ratio = contrast(text, surface)
      assertTrue(
        actual = ratio >= MinimumContrast,
        message = "$name has a contrast of $ratio",
      )
    }
  }

  private fun contrast(
    first: Color,
    second: Color,
  ): Float {
    val lighter = max(first.luminance(), second.luminance())
    val darker = min(first.luminance(), second.luminance())
    return (lighter + 0.05f) / (darker + 0.05f)
  }

  private companion object {
    const val MinimumContrast = 4.5f
    const val MinimumControlContrast = 3f
  }
}
