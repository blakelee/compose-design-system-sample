package com.hostly.sample.designsystem.theme.mappings

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.ui.graphics.Color
import com.hostly.sample.designsystem.core.StateColors
import com.hostly.sample.designsystem.core.States
import com.hostly.sample.designsystem.styles.RectangleStyle
import com.hostly.sample.designsystem.styles.RowLayoutStyle
import com.hostly.sample.designsystem.styles.RowStyle
import com.hostly.sample.designsystem.styles.SwitchStyle
import com.hostly.sample.designsystem.theme.Stylesheet

internal fun mapRowStyle(stylesheet: Stylesheet): RowStyle {
  val colors = stylesheet.colors
  val dimensions = stylesheet.dimensions
  return RowStyle(
    titleStyle = stylesheet.typography.labelMedium,
    titleColors = StateColors(
      normal = colors.textPrimary,
      disabled = colors.textDisabled,
    ),
    valueStyle = stylesheet.typography.paragraphMedium,
    valueColors = StateColors(
      normal = colors.textSecondary,
      disabled = colors.textDisabled,
    ),
    background = RectangleStyle(
      cornerRadius = dimensions.corner100,
      color = StateColors(
        normal = Color.Unspecified,
        hovered = colors.surfaceSecondaryHover,
        pressed = colors.surfaceSecondaryPressed,
        // A checked row still shows a press, so name the checked combinations too.
        pressedChecked = colors.surfaceSecondaryPressed,
        disabled = Color.Unspecified,
      ),
      // The row owns the focus ring, checked or not. It steps aside while a pointer is over it.
      borderColor = StateColors(Color.Unspecified).withRule(
        color = colors.borderFocus,
        require = States.Focused,
        forbid = States.mask(States.Disabled, States.Hovered),
      ),
      borderWidth = dimensions.borderWidthFocused,
    ),
    layout = RowLayoutStyle(
      minHeight = dimensions.rowMinHeight,
      padding = PaddingValues(
        horizontal = dimensions.spacing200,
        vertical = dimensions.spacing100,
      ),
      accessorySpacing = dimensions.spacing150,
    ),
    // Reuse the real styles, so the checkbox in a row is the same checkbox as everywhere else.
    checkboxStyle = stylesheet.checkboxStyle,
    switchStyle = stylesheet.switchStyle.withoutFocusRing(),
    chevronColors = StateColors(
      normal = colors.textSecondary,
      disabled = colors.textDisabled,
    ),
  )
}

private fun SwitchStyle.withoutFocusRing(): SwitchStyle = copy(
  track = track.copy(borderColor = StateColors.None),
)
