package com.hostly.sample.designsystem.components

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.toggleable
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.IntOffset
import com.hostly.sample.designsystem.animation.AnimationMillis
import com.hostly.sample.designsystem.indication.VisualIndicationState
import com.hostly.sample.designsystem.indication.rememberVisualIndicationState
import com.hostly.sample.designsystem.modifiers.background
import com.hostly.sample.designsystem.styles.SwitchStyle
import com.hostly.sample.designsystem.theme.AppTheme

/**
 * A switch, for settings that take effect right away.
 */
@Composable
fun Switch(
  checked: Boolean,
  onCheckedChange: (Boolean) -> Unit,
  modifier: Modifier = Modifier,
  style: SwitchStyle = AppTheme.stylesheet.switchStyle,
  enabled: Boolean = true,
) {
  val interactionSource = remember {
    MutableInteractionSource()
  }
  val indicationState = rememberVisualIndicationState(
    interactionSource = interactionSource,
    isEnabled = enabled,
    isChecked = checked,
  )
  SwitchTrack(
    checked = checked,
    style = style,
    indicationState = indicationState,
    modifier = modifier.toggleable(
      value = checked,
      interactionSource = interactionSource,
      indication = null,
      enabled = enabled,
      role = Role.Switch,
      onValueChange = onCheckedChange,
    ),
  )
}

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
