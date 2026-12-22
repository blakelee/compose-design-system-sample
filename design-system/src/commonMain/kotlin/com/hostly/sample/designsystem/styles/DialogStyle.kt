package com.hostly.sample.designsystem.styles

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Immutable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp

/**
 * @param windowMargin The least space between the dialog and the edge of the window.
 */
@Immutable
data class DialogStyle(
  val surface: RectangleStyle,
  val elevation: Dp,
  val maxWidth: Dp,
  val windowMargin: Dp,
  val padding: PaddingValues,
  val textSpacing: Dp,
  val actionsSpacing: Dp,
  val buttonSpacing: Dp,
  val titleStyle: TextStyle,
  val messageStyle: TextStyle,
  val confirmButton: ButtonStyle,
  val destructiveButton: ButtonStyle,
  val dismissButton: ButtonStyle,
)
