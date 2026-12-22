package com.hostly.sample.designsystem.theme.mappings

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.ui.graphics.Color
import com.hostly.sample.designsystem.core.StateColors
import com.hostly.sample.designsystem.styles.MenuItemStyle
import com.hostly.sample.designsystem.styles.MenuStyle
import com.hostly.sample.designsystem.styles.RectangleStyle
import com.hostly.sample.designsystem.theme.Stylesheet

fun mapMenuStyle(stylesheet: Stylesheet): MenuStyle {
  val colors = stylesheet.colors
  val dimensions = stylesheet.dimensions
  val item = MenuItemStyle(
    textStyle = stylesheet.typography.labelMedium,
    textColors = StateColors(
      normal = colors.textPrimary,
      selected = colors.textAccent,
      disabled = colors.textDisabled,
    ),
    background = RectangleStyle(
      cornerRadius = dimensions.corner50,
      color = StateColors(
        normal = Color.Unspecified,
        hovered = colors.surfaceSecondaryHover,
        focused = colors.surfaceSecondaryHover,
        pressed = colors.surfaceSecondaryPressed,
      ),
    ),
    minHeight = dimensions.menuItemMinHeight,
    padding = PaddingValues(
      horizontal = dimensions.spacing150,
      vertical = dimensions.spacing100,
    ),
  )
  return MenuStyle(
    surface = RectangleStyle(
      cornerRadius = dimensions.corner100,
      color = StateColors(colors.surfaceElevated),
      borderColor = StateColors(colors.borderPrimary),
      borderWidth = dimensions.borderWidth,
    ),
    elevation = dimensions.elevationOverlay,
    margin = dimensions.spacing100,
    minWidth = dimensions.menuMinWidth,
    padding = PaddingValues(dimensions.spacing50),
    item = item,
    destructiveItem = item.copy(
      textColors = StateColors(
        normal = colors.textDanger,
        disabled = colors.textDisabled,
      ),
    ),
  )
}
