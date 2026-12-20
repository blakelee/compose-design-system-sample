package com.hostly.sample.designsystem.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import com.hostly.sample.designsystem.indication.rememberVisualIndicationState
import com.hostly.sample.designsystem.modifiers.background
import com.hostly.sample.designsystem.styles.ButtonStyle
import com.hostly.sample.designsystem.theme.AppTheme
import com.hostly.sample.designsystem.theme.withColor

/**
 * A button. The screen picks a decision, `style = stylesheet.buttonStyle(ButtonType.Accent)`, and
 * the button handles hover, focus, press, disabled and the animation between them.
 */
@Composable
fun Button(
  text: String,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
  style: ButtonStyle = AppTheme.stylesheet.buttonStyle(),
  enabled: Boolean = true,
) {
  val interactionSource = remember {
    MutableInteractionSource()
  }
  val indicationState = rememberVisualIndicationState(
    interactionSource = interactionSource,
    isEnabled = enabled,
  )

  Box(
    modifier = modifier
      // A minimum, not a fixed height. Someone with large text turned on gets a taller button
      // instead of clipped text.
      .heightIn(min = style.layout.minHeight)
      .defaultMinSize(minWidth = style.layout.minHeight)
      .background(style.background, indicationState)
      .clickable(
        interactionSource = interactionSource,
        // Presses come from the style, not from a ripple.
        indication = null,
        enabled = enabled,
        role = Role.Button,
        onClick = onClick,
      )
      .padding(style.layout.padding),
    contentAlignment = Alignment.Center,
  ) {
    Label(
      text = text,
      style = style.textStyle.withColor(style.textColors.colorFor(indicationState.stateMask)),
      maxLines = 1,
    )
  }
}
