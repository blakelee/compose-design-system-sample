package com.hostly.sample.designsystem.styles

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Immutable
import androidx.compose.ui.unit.Dp

@Immutable
data class RowLayoutStyle(
  val minHeight: Dp,
  val padding: PaddingValues,
  val accessorySpacing: Dp,
)
