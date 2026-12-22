package com.hostly.sample.designsystem.styles

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp

@Immutable
data class HeaderContainerStyle(
  val header: HeaderStyle,
  val backgroundColor: Color,
  val contentPadding: PaddingValues,
  val contentSpacing: Dp,
  val footerPadding: PaddingValues,
)
