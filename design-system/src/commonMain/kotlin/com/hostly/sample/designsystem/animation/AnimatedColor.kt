package com.hostly.sample.designsystem.animation

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.runtime.State
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.isSpecified
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

/**
 * One color that moves to each new target using [colorTransition]. Fills, borders, text and icons
 * all animate through this, so they change together.
 *
 * It only holds a coroutine while it is moving.
 */
internal class AnimatedColor(
  initial: Color = Color.Unspecified,
) {
  private val animatable = Animatable(
    initialValue = if (initial.isSpecified) initial else Color.Transparent,
    typeConverter = SrgbColorConverter,
  )
  private var target: Color = initial
  private var job: Job? = null

  val value: Color
    get() = animatable.value

  fun asState(): State<Color> = animatable.asState()

  fun snapTo(
    newTarget: Color,
    scope: CoroutineScope,
  ) {
    target = newTarget
    job?.cancel()
    job = scope.launch(start = CoroutineStart.UNDISPATCHED) {
      animatable.snapTo(if (newTarget.isSpecified) newTarget else Color.Transparent)
    }
  }

  fun animateTo(
    newTarget: Color,
    scope: CoroutineScope,
  ) {
    val transition = colorTransition(
      current = target,
      target = newTarget,
      currentAlpha = animatable.value.alpha,
    ) ?: return
    target = newTarget
    job?.cancel()
    job = scope.launch(start = CoroutineStart.UNDISPATCHED) {
      transition.snapTo?.let { start ->
        animatable.snapTo(start)
      }
      animatable.animateTo(
        targetValue = transition.animateTo,
        animationSpec = tween(durationMillis = AnimationMillis),
      )
    }
  }
}

internal const val AnimationMillis = 150
