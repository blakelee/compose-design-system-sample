package com.hostly.sample.designsystem.theme.mappings

import androidx.compose.ui.graphics.Color
import com.hostly.sample.designsystem.core.StateColors
import com.hostly.sample.designsystem.core.States
import com.hostly.sample.designsystem.styles.CheckboxStyle
import com.hostly.sample.designsystem.styles.RectangleStyle
import com.hostly.sample.designsystem.theme.Stylesheet

internal fun mapCheckboxStyle(stylesheet: Stylesheet): CheckboxStyle {
  val colors = stylesheet.colors
  return CheckboxStyle(
    size = stylesheet.dimensions.checkboxSize,
    box = RectangleStyle(
      cornerRadius = stylesheet.dimensions.corner50,
      color = StateColors(
        normal = Color.Unspecified,
        checked = colors.surfaceAccent,
        pressedChecked = colors.surfaceAccentPressed,
        hoveredChecked = colors.surfaceAccentHover,
        disabledChecked = colors.surfaceAccentDisabled,
      ),
      borderColor = StateColors(
        normal = colors.borderPrimary,
        // Darker than at rest. A pressed row turns the same grey as the resting border, which would
        // hide the box.
        pressed = colors.textSecondary,
        hovered = colors.textSecondary,
        focused = colors.borderFocus,
        checked = Color.Unspecified,
        hoveredChecked = Color.Unspecified,
        disabledChecked = Color.Unspecified,
        disabled = colors.borderPrimary,
      ),
      borderWidth = stylesheet.dimensions.borderWidthFocused,
    ),
    // One rule for every checked state, so hovering or disabling the box never hides the check.
    checkColors = StateColors(Color.Unspecified).withRule(
      color = colors.textOnAccent,
      require = States.Checked,
    ),
  )
}
