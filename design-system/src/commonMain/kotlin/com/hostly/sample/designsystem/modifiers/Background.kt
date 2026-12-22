package com.hostly.sample.designsystem.modifiers

import androidx.compose.ui.Modifier
import com.hostly.sample.designsystem.indication.VisualIndicationState
import com.hostly.sample.designsystem.styles.BackgroundStyle
import com.hostly.sample.designsystem.styles.RectangleStyle

/**
 * Draws a component's rectangle: the fill, then the border, both from the style and both animated
 * when the state changes.
 *
 * One draw node replaces a chain of `clip`, `background` and `border` modifiers with colors picked
 * on the spot. It watches [indicationState] and only starts an animation when a color actually
 * changes, so an idle component holds no coroutines.
 */
fun Modifier.background(
  style: BackgroundStyle,
  indicationState: VisualIndicationState,
): Modifier = this then BackgroundElement(style, indicationState)

fun Modifier.background(
  style: RectangleStyle,
  indicationState: VisualIndicationState,
): Modifier = background(BackgroundStyle(style), indicationState)

/** For a rectangle nobody interacts with, like a badge, a menu or a dialog. */
fun Modifier.background(style: RectangleStyle): Modifier = background(style, Resting)

private val Resting = VisualIndicationState()
