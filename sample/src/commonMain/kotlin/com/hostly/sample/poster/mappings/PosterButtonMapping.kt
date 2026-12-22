package com.hostly.sample.poster.mappings

import com.hostly.sample.designsystem.core.StateColors
import com.hostly.sample.designsystem.styles.BackgroundStyle
import com.hostly.sample.designsystem.styles.ButtonStyle
import com.hostly.sample.designsystem.styles.ButtonType
import com.hostly.sample.designsystem.styles.RectangleStyle
import com.hostly.sample.designsystem.styles.inputs.ButtonStyleInputs
import com.hostly.sample.designsystem.theme.Stylesheet
import com.hostly.sample.designsystem.theme.mappings.mapButtonStyle

/**
 * Every Poster button is a square, outlined box. New tokens can't express that, since the
 * original button is always a pill and only outlined while focused, so Poster maps it again.
 *
 * It starts from the original style and keeps the fills, sizes and text.
 */
internal fun mapPosterButtonStyle(
  stylesheet: Stylesheet,
  inputs: ButtonStyleInputs,
): ButtonStyle {
  val colors = stylesheet.colors
  val dimensions = stylesheet.dimensions
  val original = mapButtonStyle(stylesheet, inputs)

  val rectangle = RectangleStyle(
    cornerRadius = dimensions.corner100,
    color = original.background.normal.color,
    borderColor = StateColors(
      normal = colors.borderPrimary,
      focused = when (inputs.type) {
        ButtonType.Primary -> colors.textOnPrimary
        ButtonType.Danger -> colors.textOnDanger
        ButtonType.Accent, ButtonType.Ghost -> colors.borderFocus
      },
      disabled = colors.textDisabled,
    ),
    borderWidth = dimensions.borderWidth,
  )
  return original.copy(
    background = BackgroundStyle(
      normal = rectangle,
      focused = rectangle.copy(borderWidth = dimensions.borderWidthFocused),
    ),
  )
}
