package com.hostly.sample.designsystem.theme.mappings

import androidx.compose.foundation.layout.PaddingValues
import com.hostly.sample.designsystem.styles.HeaderContainerStyle
import com.hostly.sample.designsystem.theme.Stylesheet

fun mapHeaderContainerStyle(stylesheet: Stylesheet): HeaderContainerStyle {
  val dimensions = stylesheet.dimensions
  return HeaderContainerStyle(
    // Reuse the real header style, so changing the header changes it here too.
    header = stylesheet.headerStyle,
    backgroundColor = stylesheet.colors.surfaceBackground,
    contentPadding = PaddingValues(dimensions.spacing300),
    contentSpacing = dimensions.spacing300,
    footerPadding = PaddingValues(
      horizontal = dimensions.spacing300,
      vertical = dimensions.spacing200,
    ),
  )
}
