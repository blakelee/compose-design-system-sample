package com.hostly.sample.designsystem.components

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.selection.toggleable
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import com.hostly.sample.designsystem.indication.rememberVisualIndicationState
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
