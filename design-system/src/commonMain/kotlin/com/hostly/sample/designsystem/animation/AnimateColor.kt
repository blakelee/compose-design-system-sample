package com.hostly.sample.designsystem.animation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.graphics.Color
import com.hostly.sample.designsystem.core.StateColors
import com.hostly.sample.designsystem.indication.VisualIndicationState

/**
 * The color for the current state, animated whenever it changes. That covers both reasons a color
 * can change: the component's state (pressed, disabled) and the theme (light, dark).
 *
 * Read the returned [State] while drawing, not while composing, so an animation redraws the
 * component without recomposing it.
 */
@Composable
fun animateColorByState(
  colors: StateColors,
  indicationState: VisualIndicationState,
): State<Color> = animateColor(colors.colorFor(indicationState.stateMask))

/**
 * The same animation for a color that doesn't depend on state, like a screen's background.
 *
 * Use this instead of Compose's `animateColorAsState`, which flashes grey when a color fades in
 * from nothing. See [colorTransition].
 */
@Composable
fun animateColor(target: Color): State<Color> {
  val scope = rememberCoroutineScope()
  val color = remember {
    AnimatedColor(initial = target)
  }
  SideEffect {
    color.animateTo(target, scope)
  }
  return remember(color) {
    color.asState()
  }
}
