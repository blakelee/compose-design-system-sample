package com.hostly.sample.designsystem.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.toggleable
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import com.hostly.sample.designsystem.icons.ChevronRight
import com.hostly.sample.designsystem.icons.Icons
import com.hostly.sample.designsystem.indication.VisualIndicationState
import com.hostly.sample.designsystem.indication.rememberVisualIndicationState
import com.hostly.sample.designsystem.modifiers.background
import com.hostly.sample.designsystem.styles.RowStyle
import com.hostly.sample.designsystem.theme.AppTheme
import com.hostly.sample.designsystem.theme.withColor

/**
 * The small extra at the end of a row. Not any composable you like: a fixed menu, each drawn with
 * its own style, so the checkbox at the end of a row is the real checkbox.
 */
sealed interface RowTrailingAccessory {
  data class Checkbox(
    val checked: Boolean,
    val onCheckedChange: (Boolean) -> Unit,
  ) : RowTrailingAccessory

  data class Value(
    val text: String,
  ) : RowTrailingAccessory

  /** The chevron for a row that opens another screen. */
  data object Navigation : RowTrailingAccessory
}

/**
 * A row with a title and an optional trailing accessory. A checkbox row toggles as a whole, and
 * announces itself as a checkbox.
 */
@Composable
fun RowItem(
  title: String,
  modifier: Modifier = Modifier,
  trailing: RowTrailingAccessory? = null,
  onClick: (() -> Unit)? = null,
  enabled: Boolean = true,
  style: RowStyle = AppTheme.stylesheet.rowStyle,
) {
  val interactionSource = remember {
    MutableInteractionSource()
  }
  val checkbox = trailing as? RowTrailingAccessory.Checkbox
  val indicationState = rememberVisualIndicationState(
    interactionSource = interactionSource,
    isEnabled = enabled,
    isChecked = checkbox?.checked == true,
  )

  val interaction = when {
    checkbox != null -> Modifier.toggleable(
      value = checkbox.checked,
      interactionSource = interactionSource,
      indication = null,
      enabled = enabled,
      role = Role.Checkbox,
      onValueChange = checkbox.onCheckedChange,
    )

    onClick != null -> Modifier.clickable(
      interactionSource = interactionSource,
      indication = null,
      enabled = enabled,
      role = Role.Button,
      onClick = onClick,
    )

    else -> Modifier
  }

  Row(
    modifier = modifier
      .fillMaxWidth()
      // A minimum, so the row grows when large text makes the title taller or wraps it.
      .heightIn(min = style.layout.minHeight)
      .background(style.background, indicationState)
      .then(interaction)
      .padding(style.layout.padding),
    horizontalArrangement = Arrangement.spacedBy(style.layout.accessorySpacing),
    verticalAlignment = Alignment.CenterVertically,
  ) {
    Label(
      text = title,
      modifier = Modifier.weight(1f),
      style = style.titleStyle.withColor(style.titleColors.colorFor(indicationState.stateMask)),
    )
    if (trailing != null) {
      TrailingAccessory(
        accessory = trailing,
        style = style,
        indicationState = indicationState,
      )
    }
  }
}

@Composable
private fun TrailingAccessory(
  accessory: RowTrailingAccessory,
  style: RowStyle,
  indicationState: VisualIndicationState,
) {
  when (accessory) {
    is RowTrailingAccessory.Checkbox -> CheckboxBox(
      style = style.checkboxStyle,
      indicationState = indicationState,
    )

    is RowTrailingAccessory.Value -> Label(
      text = accessory.text,
      style = style.valueStyle.withColor(style.valueColors.colorFor(indicationState.stateMask)),
    )

    RowTrailingAccessory.Navigation -> Icon(
      imageVector = Icons.ChevronRight,
      contentDescription = null,
      tints = style.chevronColors,
      indicationState = indicationState,
    )
  }
}
