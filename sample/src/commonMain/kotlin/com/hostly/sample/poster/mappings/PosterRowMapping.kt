package com.hostly.sample.poster.mappings

import com.hostly.sample.designsystem.core.StateColors
import com.hostly.sample.designsystem.styles.RectangleStyle
import com.hostly.sample.designsystem.styles.RowStyle
import com.hostly.sample.designsystem.theme.Stylesheet
import com.hostly.sample.designsystem.theme.mappings.mapRowStyle
import com.hostly.sample.designsystem.tokens.ColorTokens

/**
 * The original row removes the switch's outline, because there it is only a focus ring. In Poster
 * the outline is part of the switch, so this puts it back. The row still shows the focus.
 */
internal fun mapPosterRowStyle(stylesheet: Stylesheet): RowStyle {
  val colors = stylesheet.colors
  val checkboxStyle = stylesheet.checkboxStyle
  val switchStyle = stylesheet.switchStyle
  return mapRowStyle(stylesheet).copy(
    checkboxStyle = checkboxStyle.copy(box = checkboxStyle.box.withoutFocus(colors)),
    switchStyle = switchStyle.copy(track = switchStyle.track.withoutFocus(colors)),
  )
}

private fun RectangleStyle.withoutFocus(colors: ColorTokens): RectangleStyle = copy(
  borderColor = StateColors(
    normal = colors.borderPrimary,
    disabled = colors.textDisabled,
  ),
)
