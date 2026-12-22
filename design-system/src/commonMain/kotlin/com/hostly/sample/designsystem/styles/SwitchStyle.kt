package com.hostly.sample.designsystem.styles

import androidx.compose.runtime.Immutable
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpSize

@Immutable
data class SwitchStyle(
  val size: DpSize,
  val track: RectangleStyle,
  val thumbSize: Dp,
  val thumb: RectangleStyle,
)
