package com.hostly.sample.poster.mappings

import androidx.compose.ui.unit.DpSize
import com.hostly.sample.designsystem.core.StateColors
import com.hostly.sample.designsystem.styles.RectangleStyle
import com.hostly.sample.designsystem.styles.SwitchStyle
import com.hostly.sample.designsystem.theme.Stylesheet

/**
 * A square, outlined switch with a square thumb.
 */
internal fun mapPosterSwitchStyle(stylesheet: Stylesheet): SwitchStyle {
  val colors = stylesheet.colors
  val dimensions = stylesheet.dimensions
  return SwitchStyle(
    size = DpSize(
      width = dimensions.switchWidth,
      height = dimensions.switchHeight,
    ),
    track = RectangleStyle(
      cornerRadius = dimensions.corner50,
      color = StateColors(
        normal = colors.surfaceSwitchOff,
        checked = colors.surfaceAccent,
        pressedChecked = colors.surfaceAccentPressed,
        hoveredChecked = colors.surfaceAccentHover,
        disabledChecked = colors.surfaceAccentDisabled,
      ),
      borderColor = posterOutline(colors),
      borderWidth = dimensions.borderWidth,
    ),
    thumbSize = dimensions.switchThumbSize,
    thumb = RectangleStyle(
      cornerRadius = dimensions.corner50,
      color = StateColors(
        normal = colors.surfaceSwitchThumb,
        disabled = colors.textDisabled,
        checked = colors.textOnAccent,
      ),
    ),
  )
}
