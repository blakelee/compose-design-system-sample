package com.hostly.sample.designsystem.modifiers

import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.drawOutline
import androidx.compose.ui.graphics.drawscope.ContentDrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.inset
import androidx.compose.ui.node.DrawModifierNode
import androidx.compose.ui.node.ObserverModifierNode
import androidx.compose.ui.node.invalidateDraw
import androidx.compose.ui.node.observeReads
import androidx.compose.ui.unit.Dp
import com.hostly.sample.designsystem.animation.AnimatedColor
import com.hostly.sample.designsystem.indication.VisualIndicationState
import com.hostly.sample.designsystem.styles.BackgroundStyle
import com.hostly.sample.designsystem.styles.RectangleStyle
import kotlin.math.ceil
import kotlin.math.min

internal class BackgroundNode(
  var style: BackgroundStyle,
  var indicationState: VisualIndicationState,
) : Modifier.Node(),
  DrawModifierNode,
  ObserverModifierNode {

  private val fill = AnimatedColor()
  private val border = AnimatedColor()
  private var rectangle: RectangleStyle = style.normal

  override fun onAttach() {
    refresh(animate = false)
  }

  override fun onObservedReadsChanged() {
    refresh(animate = true)
  }

  fun refresh(animate: Boolean) {
    if (!isAttached) {
      return
    }
    observeReads {
      val state = indicationState
      val stateMask = state.stateMask
      rectangle = if (state.isFocused) style.focused else style.normal
      val fillColor = rectangle.color.colorFor(stateMask)
      val borderColor = rectangle.borderColor.colorFor(stateMask)
      if (animate) {
        fill.animateTo(fillColor, coroutineScope)
        border.animateTo(borderColor, coroutineScope)
      } else {
        fill.snapTo(fillColor, coroutineScope)
        border.snapTo(borderColor, coroutineScope)
      }
    }
    invalidateDraw()
  }

  override fun ContentDrawScope.draw() {
    val shape = rectangle.shape

    val fillColor = fill.value
    if (fillColor.alpha > 0f) {
      drawOutline(
        outline = shape.createOutline(size, layoutDirection, this),
        color = fillColor,
      )
    }

    val borderColor = border.value
    val borderWidthPx = if (rectangle.borderWidth == Dp.Hairline) {
      1f
    } else {
      ceil(rectangle.borderWidth.toPx())
    }
    if (borderColor.alpha > 0f && borderWidthPx > 0f && size.minDimension > 0f) {
      // Inset by half the stroke so the border sits inside the shape and is never clipped.
      val strokeWidth = min(borderWidthPx, ceil(size.minDimension / 2))
      inset(strokeWidth / 2) {
        val borderSize = Size(
          width = this@draw.size.width - strokeWidth,
          height = this@draw.size.height - strokeWidth,
        )
        drawOutline(
          outline = shape.createOutline(borderSize, layoutDirection, this),
          color = borderColor,
          style = Stroke(width = strokeWidth),
        )
      }
    }

    drawContent()
  }
}
