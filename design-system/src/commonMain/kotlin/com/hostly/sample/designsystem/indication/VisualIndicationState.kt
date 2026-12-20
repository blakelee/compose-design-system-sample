package com.hostly.sample.designsystem.indication

import androidx.compose.foundation.interaction.DragInteraction
import androidx.compose.foundation.interaction.FocusInteraction
import androidx.compose.foundation.interaction.HoverInteraction
import androidx.compose.foundation.interaction.Interaction
import androidx.compose.foundation.interaction.InteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.hostly.sample.designsystem.core.States

/**
 * What state a component is in right now.
 *
 * Compose's [InteractionSource] only knows what a person is physically doing: pressing, focusing,
 * hovering, dragging. Enabled, selected, checked and error are not interactions, so without this
 * every component would combine them itself. Here they all land in one [stateMask], which is what
 * [com.hostly.sample.designsystem.core.StateColors] reads.
 */
@Stable
class VisualIndicationState internal constructor() {
  var isPressed by mutableStateOf(false)
    internal set
  var isFocused by mutableStateOf(false)
    internal set
  var isHovered by mutableStateOf(false)
    internal set
  var isDragged by mutableStateOf(false)
    internal set

  var isEnabled by mutableStateOf(true)
    internal set
  var isSelected by mutableStateOf(false)
    internal set
  var isChecked by mutableStateOf(false)
    internal set
  var isError by mutableStateOf(false)
    internal set

  val stateMask: Int
    get() {
      var mask = if (isEnabled) States.Enabled else States.Disabled
      if (isPressed || isDragged) {
        mask = mask or States.Pressed
      }
      if (isFocused) {
        mask = mask or States.Focused
      }
      if (isHovered) {
        mask = mask or States.Hovered
      }
      if (isSelected) {
        mask = mask or States.Selected
      }
      if (isChecked) {
        mask = mask or States.Checked
      }
      if (isError) {
        mask = mask or States.Error
      }
      return mask
    }
}

/**
 * Remembers a [VisualIndicationState] for a component.
 *
 * It uses one collector for all four interactions, instead of four `collectIsPressedAsState`
 * style calls. On iOS every extra coroutine costs something as rows scroll on and off screen.
 */
@Composable
fun rememberVisualIndicationState(
  interactionSource: InteractionSource,
  isEnabled: Boolean = true,
  isSelected: Boolean = false,
  isChecked: Boolean = false,
  isError: Boolean = false,
): VisualIndicationState {
  val state = remember(interactionSource) {
    VisualIndicationState()
  }
  state.isEnabled = isEnabled
  state.isSelected = isSelected
  state.isChecked = isChecked
  state.isError = isError

  LaunchedEffect(interactionSource) {
    val active = mutableListOf<Interaction>()
    interactionSource.interactions.collect { interaction ->
      when (interaction) {
        is PressInteraction.Press -> active.add(interaction)
        is PressInteraction.Release -> active.remove(interaction.press)
        is PressInteraction.Cancel -> active.remove(interaction.press)
        is FocusInteraction.Focus -> active.add(interaction)
        is FocusInteraction.Unfocus -> active.remove(interaction.focus)
        is HoverInteraction.Enter -> active.add(interaction)
        is HoverInteraction.Exit -> active.remove(interaction.enter)
        is DragInteraction.Start -> active.add(interaction)
        is DragInteraction.Stop -> active.remove(interaction.start)
        is DragInteraction.Cancel -> active.remove(interaction.start)
      }
      state.isPressed = active.any { it is PressInteraction.Press }
      state.isFocused = active.any { it is FocusInteraction.Focus }
      state.isHovered = active.any { it is HoverInteraction.Enter }
      state.isDragged = active.any { it is DragInteraction.Start }
    }
  }
  return state
}
