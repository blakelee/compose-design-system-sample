package com.hostly.sample.designsystem.theme.mappings

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.ui.graphics.Color
import com.hostly.sample.designsystem.styles.ButtonType
import com.hostly.sample.designsystem.styles.HeaderStyle
import com.hostly.sample.designsystem.styles.LabelType
import com.hostly.sample.designsystem.theme.Stylesheet

fun mapHeaderStyle(stylesheet: Stylesheet): HeaderStyle {
  val colors = stylesheet.colors
  val dimensions = stylesheet.dimensions
  return HeaderStyle(
    backgroundColor = colors.surfaceBackground,
    parentTitleStyle = stylesheet.labelStyle(LabelType.HeadingLarge),
    titleStyle = stylesheet.labelStyle(LabelType.HeadingSmall),
    minHeight = dimensions.headerMinHeight,
    padding = PaddingValues(
      horizontal = dimensions.spacing200,
      vertical = dimensions.spacing100,
    ),
    spacing = dimensions.spacing100,
    buttonStyle = stylesheet.buttonStyle(ButtonType.Ghost),
    buttonSize = dimensions.headerButtonSize,
    dividerColor = Color.Unspecified,
    dividerWidth = dimensions.borderWidth,
    scrolledElevation = dimensions.elevationHeader,
  )
}
