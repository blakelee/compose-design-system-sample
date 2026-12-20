package com.hostly.sample.designsystem.styles

import androidx.compose.runtime.Immutable
import androidx.compose.ui.text.TextStyle
import com.hostly.sample.designsystem.core.StateColors

/**
 * Everything a button draws, fully resolved for every state. Colors change with the type, sizes
 * change with the size, so the sizes live in their own [ButtonLayoutStyle].
 */
@Immutable
data class ButtonStyle(
  val textStyle: TextStyle,
  val textColors: StateColors,
  val background: BackgroundStyle,
  val layout: ButtonLayoutStyle,
)
