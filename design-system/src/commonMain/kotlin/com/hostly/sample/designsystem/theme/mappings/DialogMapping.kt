package com.hostly.sample.designsystem.theme.mappings

import androidx.compose.foundation.layout.PaddingValues
import com.hostly.sample.designsystem.core.StateColors
import com.hostly.sample.designsystem.styles.ButtonType
import com.hostly.sample.designsystem.styles.DialogStyle
import com.hostly.sample.designsystem.styles.LabelType
import com.hostly.sample.designsystem.styles.RectangleStyle
import com.hostly.sample.designsystem.theme.Stylesheet

fun mapDialogStyle(stylesheet: Stylesheet): DialogStyle {
  val colors = stylesheet.colors
  val dimensions = stylesheet.dimensions
  return DialogStyle(
    surface = RectangleStyle(
      cornerRadius = dimensions.corner200,
      color = StateColors(colors.surfaceElevated),
      borderColor = StateColors(colors.borderPrimary),
      borderWidth = dimensions.borderWidth,
    ),
    elevation = dimensions.elevationOverlay,
    maxWidth = dimensions.dialogMaxWidth,
    windowMargin = dimensions.spacing300,
    padding = PaddingValues(dimensions.spacing300),
    textSpacing = dimensions.spacing100,
    actionsSpacing = dimensions.spacing300,
    buttonSpacing = dimensions.spacing200,
    titleStyle = stylesheet.labelStyle(LabelType.HeadingSmall),
    messageStyle = stylesheet.labelStyle(LabelType.ParagraphMedium) {
      secondary()
    },
    confirmButton = stylesheet.buttonStyle(ButtonType.Accent),
    destructiveButton = stylesheet.buttonStyle(ButtonType.Danger),
    dismissButton = stylesheet.buttonStyle(ButtonType.Ghost),
  )
}
