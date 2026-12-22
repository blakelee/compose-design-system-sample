package com.hostly.sample

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import com.hostly.sample.designsystem.core.States
import com.hostly.sample.designsystem.styles.ButtonType
import com.hostly.sample.designsystem.theme.Stylesheet
import com.hostly.sample.designsystem.theme.StylesheetMappings
import com.hostly.sample.designsystem.tokens.DefaultDimensions
import com.hostly.sample.designsystem.tokens.LightColors
import com.hostly.sample.designsystem.tokens.Typography
import com.hostly.sample.poster.mappings.mapPosterButtonStyle
import com.hostly.sample.poster.posterStylesheet
import com.hostly.sample.screens.BadgeStylesheet
import kotlin.math.max
import kotlin.math.min
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotEquals
import kotlin.test.assertTrue

class PosterStylesheetTest {
  @Test
  fun `one component can move to the new system on its own`() {
    val original = originalWith(StylesheetMappings())
    val migrating = originalWith(StylesheetMappings(button = ::mapPosterButtonStyle))

    assertNotEquals(
      illegal = original.buttonStyle(ButtonType.Accent),
      actual = migrating.buttonStyle(ButtonType.Accent),
    )
    assertEquals(original.rowStyle, migrating.rowStyle)
    assertEquals(original.textFieldStyle, migrating.textFieldStyle)
  }

  @Test
  fun `a feature's own stylesheet follows the new system`() {
    val poster = posterStylesheet(isDark = false)
    val badge = BadgeStylesheet(poster).countBadgeStyle

    assertEquals(poster.colors.surfaceAccent, badge.background.color.normal)
    assertEquals(poster.checkboxStyle.box.shape, badge.background.shape)
  }

  @Test
  fun `text is readable in both themes`() {
    listOf(true, false).forEach { isDark ->
      val colors = posterStylesheet(isDark).colors
      val pairs = mapOf(
        "textPrimary" to (colors.textPrimary to colors.surfaceBackground),
        "textSecondary" to (colors.textSecondary to colors.surfaceBackground),
        "textAccent" to (colors.textAccent to colors.surfaceBackground),
        "textDanger" to (colors.textDanger to colors.surfaceBackground),
        "textOnAccent" to (colors.textOnAccent to colors.surfaceAccent),
        "textOnAccent, pressed" to (colors.textOnAccent to colors.surfaceAccentPressed),
        "textPrimary on a menu" to (colors.textPrimary to colors.surfaceElevated),
        "textSecondary on a dialog" to (colors.textSecondary to colors.surfaceElevated),
        "textDanger on a menu" to (colors.textDanger to colors.surfaceElevated),
        "textOnDanger" to (colors.textOnDanger to colors.surfaceDanger),
        "textOnDanger, pressed" to (colors.textOnDanger to colors.surfaceDangerPressed),
        "textOnPrimary" to (colors.textOnPrimary to colors.surfacePrimary),
        "textOnPrimary, pressed" to (colors.textOnPrimary to colors.surfacePrimaryPressed),
      )
      pairs.forEach { (name, pair) ->
        val ratio = contrast(pair.first, pair.second)
        assertTrue(
          actual = ratio >= 4.5f,
          message = "$name has a contrast of $ratio, dark = $isDark",
        )
      }
    }
  }

  @Test
  fun `keyboard focus shows on a checked control`() {
    val poster = posterStylesheet(isDark = false)
    val border = poster.switchStyle.track.borderColor

    assertEquals(
      expected = poster.colors.borderFocus,
      actual = border.colorFor(States.Enabled, States.Checked, States.Focused),
    )
  }

  private fun originalWith(mappings: StylesheetMappings) = Stylesheet(
    colors = LightColors(),
    dimensions = DefaultDimensions,
    typography = Typography.Default,
    mappings = mappings,
  )

  private fun contrast(
    first: Color,
    second: Color,
  ): Float {
    val lighter = max(first.luminance(), second.luminance())
    val darker = min(first.luminance(), second.luminance())
    return (lighter + 0.05f) / (darker + 0.05f)
  }
}
