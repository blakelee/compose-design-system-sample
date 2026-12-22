package com.hostly.sample.designsystem.components

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.IntOffset
import com.hostly.sample.designsystem.animation.AnimationMillis
import com.hostly.sample.designsystem.indication.VisualIndicationState
import com.hostly.sample.designsystem.modifiers.background
import com.hostly.sample.designsystem.styles.SwitchStyle

/**
 * The drawing alone, for parents that own the interaction (a row passes its own state).
 */
@Composable
internal fun SwitchTrack(
  checked: Boolean,
  style: SwitchStyle,
  indicationState: VisualIndicationState,
  modifier: Modifier = Modifier,
) {
  val inset = (style.size.height - style.thumbSize) / 2
  val thumbOffset by animateDpAsState(
    targetValue = if (checked) style.size.width - style.thumbSize - inset else inset,
    animationSpec = tween(durationMillis = AnimationMillis),
  )
  Box(
    modifier = modifier
      .size(style.size)
      .background(style.track, indicationState),
    contentAlignment = Alignment.CenterStart,
  ) {
    Box(
      modifier = Modifier
        .offset {
          IntOffset(x = thumbOffset.roundToPx(), y = 0)
        }
        .size(style.thumbSize)
        .background(style.thumb, indicationState),
    )
  }
}
