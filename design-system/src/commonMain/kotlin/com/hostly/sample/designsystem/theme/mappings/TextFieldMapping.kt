package com.hostly.sample.designsystem.theme.mappings

import androidx.compose.foundation.layout.PaddingValues
import com.hostly.sample.designsystem.core.StateColors
import com.hostly.sample.designsystem.core.States
import com.hostly.sample.designsystem.styles.BackgroundStyle
import com.hostly.sample.designsystem.styles.RectangleStyle
import com.hostly.sample.designsystem.styles.TextFieldStyle
import com.hostly.sample.designsystem.theme.Stylesheet

internal fun mapTextFieldStyle(stylesheet: Stylesheet): TextFieldStyle {
  val colors = stylesheet.colors
  val dimensions = stylesheet.dimensions
  val rectangle = RectangleStyle(
    cornerRadius = dimensions.corner100,
    color = StateColors(colors.surfaceBackground),
    borderColor = StateColors(
      normal = colors.borderPrimary,
      hovered = colors.textSecondary,
      focused = colors.borderFocus,
      disabled = colors.borderPrimary,
    ).withRule(
      // An error outranks hover and focus, so pointing at a broken field never hides the error.
      color = colors.borderDanger,
      require = States.Error,
      forbid = States.Disabled,
    ),
    borderWidth = dimensions.borderWidth,
  )
  return TextFieldStyle(
    labelStyle = stylesheet.typography.labelSmall,
    labelColors = StateColors(
      normal = colors.textPrimary,
      focused = colors.textAccent,
      disabled = colors.textDisabled,
    ).withRule(
      color = colors.textDanger,
      require = States.Error,
      forbid = States.Disabled,
    ),
    textStyle = stylesheet.typography.paragraphMedium,
    textColors = StateColors(
      normal = colors.textPrimary,
      disabled = colors.textDisabled,
    ),
    captionStyle = stylesheet.typography.paragraphSmall,
    errorColors = StateColors(colors.textDanger),
    background = BackgroundStyle(
      normal = rectangle,
      focused = rectangle.copy(borderWidth = dimensions.borderWidthFocused),
    ),
    minHeight = dimensions.textFieldMinHeight,
    padding = PaddingValues(
      horizontal = dimensions.spacing150,
      vertical = dimensions.spacing100,
    ),
    spacing = dimensions.spacing50,
  )
}
