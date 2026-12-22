package com.hostly.sample.designsystem.theme.mappings

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.DpSize
import com.hostly.sample.designsystem.core.StateColors
import com.hostly.sample.designsystem.core.States
import com.hostly.sample.designsystem.styles.RectangleStyle
import com.hostly.sample.designsystem.styles.SwitchStyle
import com.hostly.sample.designsystem.theme.Stylesheet

internal fun mapSwitchStyle(stylesheet: Stylesheet): SwitchStyle {
  val colors = stylesheet.colors
  val dimensions = stylesheet.dimensions
  return SwitchStyle(
    size = DpSize(
      width = dimensions.switchWidth,
      height = dimensions.switchHeight,
    ),
    track = RectangleStyle.pill(
      color = StateColors(
        normal = colors.surfaceSwitchOff,
        // Darker than at rest, so the track stands out on a pressed row.
        pressed = colors.textSecondary,
        hovered = colors.textSecondary,
        disabled = colors.surfacePrimaryDisabled,
        checked = colors.surfaceAccent,
        pressedChecked = colors.surfaceAccentPressed,
        hoveredChecked = colors.surfaceAccentHover,
        disabledChecked = colors.surfaceAccentDisabled,
      ),
      // The ring has to show on a blue track too, so it uses the text color and outranks checked.
      borderColor = StateColors(Color.Unspecified).withRule(
        color = colors.textPrimary,
        require = States.Focused,
        forbid = States.Disabled,
      ),
      borderWidth = dimensions.borderWidth,
    ),
    thumbSize = dimensions.switchThumbSize,
    thumb = RectangleStyle.pill(
      color = StateColors(colors.surfaceSwitchThumb),
    ),
  )
}
