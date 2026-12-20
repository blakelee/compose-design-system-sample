package com.hostly.sample.screens

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Immutable
import androidx.compose.ui.text.TextStyle
import com.hostly.sample.designsystem.styles.RectangleStyle

@Immutable
data class CountBadgeStyle(
  val background: RectangleStyle,
  val textStyle: TextStyle,
  val padding: PaddingValues,
)
