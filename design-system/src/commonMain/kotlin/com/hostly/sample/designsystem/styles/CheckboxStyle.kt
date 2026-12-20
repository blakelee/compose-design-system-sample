package com.hostly.sample.designsystem.styles

import androidx.compose.runtime.Immutable
import androidx.compose.ui.unit.Dp
import com.hostly.sample.designsystem.core.StateColors

@Immutable
data class CheckboxStyle(
  val size: Dp,
  val box: RectangleStyle,
  val checkColors: StateColors,
)
