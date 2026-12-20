package com.hostly.sample.designsystem.theme.mappings

import androidx.compose.ui.graphics.Color
import com.hostly.sample.designsystem.core.StateColors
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
        hovered = colors.textSecondary,
        focused = colors.borderFocus,
        checked = Color.Unspecified,
        hoveredChecked = Color.Unspecified,
        disabledChecked = Color.Unspecified,
        disabled = colors.borderPrimary,
      ),
      borderWidth = stylesheet.dimensions.borderWidthFocused,
    ),
    checkColors = StateColors(
      normal = Color.Unspecified,
      checked = colors.textOnAccent,
    ),
  )
}
