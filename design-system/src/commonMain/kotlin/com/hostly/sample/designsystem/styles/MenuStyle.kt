package com.hostly.sample.designsystem.styles

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Immutable
import androidx.compose.ui.unit.Dp

/**
 * @param margin The space between the menu and whatever opened it. The shadow draws here.
 */
@Immutable
data class MenuStyle(
  val surface: RectangleStyle,
  val elevation: Dp,
  val margin: Dp,
  val minWidth: Dp,
  val padding: PaddingValues,
  val item: MenuItemStyle,
  val destructiveItem: MenuItemStyle,
)
