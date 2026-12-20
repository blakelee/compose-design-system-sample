package com.hostly.sample.designsystem.components

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.selection.toggleable
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import com.hostly.sample.designsystem.indication.rememberVisualIndicationState
import com.hostly.sample.designsystem.styles.CheckboxStyle
import com.hostly.sample.designsystem.theme.AppTheme

/**
 * A checkbox. It announces itself as a checkbox with its state, because it uses `toggleable` with
 * [Role.Checkbox]. Screens never have to remember that.
 *
 * Pass a null [onCheckedChange] when a parent, like a row, handles the toggle.
 */
@Composable
fun Checkbox(
  checked: Boolean,
  onCheckedChange: ((Boolean) -> Unit)?,
  modifier: Modifier = Modifier,
  style: CheckboxStyle = AppTheme.stylesheet.checkboxStyle,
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
  val toggle = if (onCheckedChange != null) {
    Modifier.toggleable(
      value = checked,
      interactionSource = interactionSource,
      indication = null,
      enabled = enabled,
      role = Role.Checkbox,
      onValueChange = onCheckedChange,
    )
  } else {
    Modifier
  }

  CheckboxBox(
    style = style,
    indicationState = indicationState,
    modifier = modifier.then(toggle),
  )
}
