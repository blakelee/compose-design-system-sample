package com.hostly.sample.designsystem.styles

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Immutable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import com.hostly.sample.designsystem.core.StateColors

@Immutable
data class MenuItemStyle(
  val textStyle: TextStyle,
  val textColors: StateColors,
  val background: RectangleStyle,
  val minHeight: Dp,
  val padding: PaddingValues,
)
