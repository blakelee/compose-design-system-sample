package com.hostly.sample.poster.mappings

import androidx.compose.ui.graphics.Color
import com.hostly.sample.designsystem.core.StateColors
import com.hostly.sample.designsystem.core.States
import com.hostly.sample.designsystem.styles.CheckboxStyle
import com.hostly.sample.designsystem.styles.RectangleStyle
import com.hostly.sample.designsystem.theme.Stylesheet

/**
 * Outlined whether it's checked or not. The original drops its outline once it's filled.
 */
internal fun mapPosterCheckboxStyle(stylesheet: Stylesheet): CheckboxStyle {
  val colors = stylesheet.colors
  val dimensions = stylesheet.dimensions
  return CheckboxStyle(
    size = dimensions.checkboxSize,
    box = RectangleStyle(
      cornerRadius = dimensions.corner50,
      color = StateColors(
        normal = Color.Unspecified,
        checked = colors.surfaceAccent,
        pressedChecked = colors.surfaceAccentPressed,
        hoveredChecked = colors.surfaceAccentHover,
        disabledChecked = colors.surfaceAccentDisabled,
      ),
      borderColor = posterOutline(colors),
      borderWidth = dimensions.borderWidth,
    ),
    checkColors = StateColors(Color.Unspecified)
      .withRule(
        color = colors.textOnAccent,
        require = States.Checked,
      )
      .withRule(
        color = colors.textDisabled,
        require = States.mask(States.Checked, States.Disabled),
      ),
  )
}
