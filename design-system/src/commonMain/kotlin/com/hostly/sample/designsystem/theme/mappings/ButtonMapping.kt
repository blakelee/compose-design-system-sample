package com.hostly.sample.designsystem.theme.mappings

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.ui.graphics.Color
import com.hostly.sample.designsystem.core.StateColors
import com.hostly.sample.designsystem.styles.BackgroundStyle
import com.hostly.sample.designsystem.styles.ButtonLayoutStyle
import com.hostly.sample.designsystem.styles.ButtonSize
import com.hostly.sample.designsystem.styles.ButtonStyle
import com.hostly.sample.designsystem.styles.ButtonType
import com.hostly.sample.designsystem.styles.RectangleStyle
import com.hostly.sample.designsystem.styles.inputs.ButtonStyleInputs
import com.hostly.sample.designsystem.theme.Stylesheet

/**
 * Mappings turn tokens into finished styles. This is where product decisions live, written once.
 */
fun mapButtonStyle(
  stylesheet: Stylesheet,
  inputs: ButtonStyleInputs,
): ButtonStyle {
  val colors = stylesheet.colors
  val dimensions = stylesheet.dimensions

  val backgroundColors = when (inputs.type) {
    ButtonType.Accent -> StateColors(
      normal = colors.surfaceAccent,
      hovered = colors.surfaceAccentHover,
      focused = colors.surfaceAccentHover,
      pressed = colors.surfaceAccentPressed,
      disabled = colors.surfaceAccentDisabled,
    )

    ButtonType.Primary -> StateColors(
      normal = colors.surfacePrimary,
      hovered = colors.surfacePrimaryHover,
      focused = colors.surfacePrimaryHover,
      pressed = colors.surfacePrimaryPressed,
      disabled = colors.surfacePrimaryDisabled,
    )

    ButtonType.Danger -> StateColors(
      normal = colors.surfaceDanger,
      hovered = colors.surfaceDangerHover,
      focused = colors.surfaceDangerHover,
      pressed = colors.surfaceDangerPressed,
      disabled = colors.surfacePrimaryDisabled,
    )

    // No fill at rest. The pressed fill fades in from nothing, never from black.
    ButtonType.Ghost -> StateColors(
      normal = Color.Unspecified,
      hovered = colors.surfaceSecondaryHover,
      focused = colors.surfaceSecondaryHover,
      pressed = colors.surfaceSecondaryPressed,
      disabled = Color.Unspecified,
    )
  }

  val textColors = when (inputs.type) {
    ButtonType.Accent -> StateColors(
      normal = colors.textOnAccent,
      disabled = colors.textDisabled,
    )

    ButtonType.Primary -> StateColors(
      normal = colors.textOnPrimary,
      disabled = colors.textDisabled,
    )

    ButtonType.Danger -> StateColors(
      normal = colors.textOnDanger,
      disabled = colors.textDisabled,
    )

    ButtonType.Ghost -> StateColors(
      normal = colors.textPrimary,
      disabled = colors.textDisabled,
    )
  }

  // The ring sits inside the button, so on a filled button it has to contrast with the fill.
  val focusRingColor = when (inputs.type) {
    ButtonType.Accent -> colors.textOnAccent
    ButtonType.Primary -> colors.textOnPrimary
    ButtonType.Danger -> colors.textOnDanger
    ButtonType.Ghost -> colors.borderFocus
  }

  val rectangle = RectangleStyle.pill(
    color = backgroundColors,
    borderColor = StateColors(
      normal = Color.Unspecified,
      focused = focusRingColor,
    ),
    borderWidth = dimensions.borderWidth,
  )

  val layout = when (inputs.size) {
    ButtonSize.Large -> ButtonLayoutStyle(
      minHeight = dimensions.buttonLargeMinHeight,
      padding = PaddingValues(
        horizontal = dimensions.buttonLargeHorizontalPadding,
        vertical = dimensions.spacing100,
      ),
    )

    ButtonSize.Small -> ButtonLayoutStyle(
      minHeight = dimensions.buttonSmallMinHeight,
      padding = PaddingValues(
        horizontal = dimensions.buttonSmallHorizontalPadding,
        vertical = dimensions.spacing50,
      ),
    )
  }

  val textStyle = when (inputs.size) {
    ButtonSize.Large -> stylesheet.typography.labelMedium
    ButtonSize.Small -> stylesheet.typography.labelSmall
  }

  return ButtonStyle(
    textStyle = textStyle,
    textColors = textColors,
    background = BackgroundStyle(
      normal = rectangle,
      focused = rectangle.copy(borderWidth = dimensions.borderWidthFocused),
    ),
    layout = layout,
  )
}
