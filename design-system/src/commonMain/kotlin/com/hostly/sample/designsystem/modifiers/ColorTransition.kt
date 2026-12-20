package com.hostly.sample.designsystem.modifiers

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.isUnspecified

/**
 * How to move from the color on screen to a new one.
 *
 * Styles say "no color" with [Color.Unspecified], never [Color.Transparent]. Transparent is black
 * at zero alpha: animating it toward light blue moves red, green and blue up from black while the
 * alpha climbs, and the halfway frame is a see-through dark grey. So when a color appears or
 * disappears, only its alpha moves.
 *
 * @param current the target the animation was last heading to
 * @param target the new target
 * @param currentAlpha the alpha on screen right now, so an interrupted fade picks up where it was
 * @return null when there is nothing to animate
 */
internal fun colorTransition(
  current: Color,
  target: Color,
  currentAlpha: Float,
): ColorTransition? = when {
  current == target -> null
  current.isUnspecified && target.isUnspecified -> null
  // Appearing: start from the new color, as see-through as what is on screen now.
  current.isUnspecified -> ColorTransition(
    snapTo = target.copy(alpha = currentAlpha),
    animateTo = target,
  )
  // Disappearing: keep the old color and fade its alpha out.
  target.isUnspecified -> ColorTransition(
    snapTo = null,
    animateTo = current.copy(alpha = 0f),
  )
  else -> ColorTransition(
    snapTo = null,
    animateTo = target,
  )
}

internal data class ColorTransition(
  val snapTo: Color?,
  val animateTo: Color,
)
