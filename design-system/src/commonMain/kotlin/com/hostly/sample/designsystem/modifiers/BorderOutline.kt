package com.hostly.sample.designsystem.modifiers

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.drawscope.DrawScope

/**
 * Where to stroke a border so its outer edge lands exactly on the edge of the fill.
 *
 * A stroke is centered on its line, so the line moves in by half the stroke. The corners tighten
 * by the same amount, or an outlined box would look rounder than a filled one.
 */
internal fun DrawScope.borderOutline(
  shape: Shape,
  strokeWidth: Float,
): Outline {
  val inset = strokeWidth / 2
  return when (val outline = shape.createOutline(size, layoutDirection, this)) {
    is Outline.Rectangle -> Outline.Rectangle(outline.rect.deflate(inset))
    is Outline.Rounded -> Outline.Rounded(outline.roundRect.tightenedBy(inset))
    is Outline.Generic -> {
      val smaller = shape.createOutline(
        size = Size(
          width = size.width - strokeWidth,
          height = size.height - strokeWidth,
        ),
        layoutDirection = layoutDirection,
        density = this,
      )
      Outline.Generic(smaller.toPath(offset = Offset(inset, inset)))
    }
  }
}

private fun RoundRect.tightenedBy(inset: Float) = RoundRect(
  left = left + inset,
  top = top + inset,
  right = right - inset,
  bottom = bottom - inset,
  topLeftCornerRadius = topLeftCornerRadius.tightenedBy(inset),
  topRightCornerRadius = topRightCornerRadius.tightenedBy(inset),
  bottomRightCornerRadius = bottomRightCornerRadius.tightenedBy(inset),
  bottomLeftCornerRadius = bottomLeftCornerRadius.tightenedBy(inset),
)

private fun CornerRadius.tightenedBy(inset: Float) = CornerRadius(
  x = (x - inset).coerceAtLeast(0f),
  y = (y - inset).coerceAtLeast(0f),
)

private fun Outline.toPath(offset: Offset): Path {
  val path = Path()
  when (this) {
    is Outline.Rectangle -> path.addRect(rect.translate(offset))
    is Outline.Rounded -> path.addRoundRect(roundRect.translatedBy(offset))
    is Outline.Generic -> path.addPath(this.path, offset)
  }
  return path
}

private fun RoundRect.translatedBy(offset: Offset) = copy(
  left = left + offset.x,
  top = top + offset.y,
  right = right + offset.x,
  bottom = bottom + offset.y,
)
