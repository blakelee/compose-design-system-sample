package com.hostly.sample.designsystem.styles

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.hostly.sample.designsystem.core.StateColors

/**
 * Almost every component starts as a shape with a fill and maybe an outline: a button, a tag, a
 * card, a text field, a checkbox. This is that shape, with a [StateColors] for the fill and
 * another for the border, so each can react to state on its own.
 */
@Immutable
data class RectangleStyle(
  val shape: Shape,
  val color: StateColors = StateColors.None,
  val borderColor: StateColors = StateColors.None,
  val borderWidth: Dp = 0.dp,
) {
  constructor(
    cornerRadius: Dp,
    color: StateColors = StateColors.None,
    borderColor: StateColors = StateColors.None,
    borderWidth: Dp = 0.dp,
  ) : this(
    shape = RoundedCornerShape(cornerRadius),
    color = color,
    borderColor = borderColor,
    borderWidth = borderWidth,
  )

  companion object {
    fun pill(
      color: StateColors = StateColors.None,
      borderColor: StateColors = StateColors.None,
      borderWidth: Dp = 0.dp,
    ) = RectangleStyle(
      shape = CircleShape,
      color = color,
      borderColor = borderColor,
      borderWidth = borderWidth,
    )
  }
}
