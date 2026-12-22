package com.hostly.sample.designsystem.components

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import com.hostly.sample.designsystem.animation.animateColorByState
import com.hostly.sample.designsystem.indication.VisualIndicationState
import com.hostly.sample.designsystem.indication.rememberVisualIndicationState
import com.hostly.sample.designsystem.modifiers.background
import com.hostly.sample.designsystem.styles.TextFieldStyle
import com.hostly.sample.designsystem.theme.AppTheme
import com.hostly.sample.designsystem.theme.withColor

/**
 * A text field built on [BasicTextField], which handles typing, the cursor and the keyboard and
 * draws nothing else. Everything around the text (label, border, error) comes from our own
 * decoration, which reads the same indication state as every other component.
 *
 * It tags itself with [testTag], so robots find it without knowing the screen's layout.
 */
@Composable
fun TextField(
  value: String,
  onValueChange: (String) -> Unit,
  label: String,
  modifier: Modifier = Modifier,
  style: TextFieldStyle = AppTheme.stylesheet.textFieldStyle,
  error: String? = null,
  enabled: Boolean = true,
  testTag: String = TestTags.TextField,
) {
  val interactionSource = remember {
    MutableInteractionSource()
  }
  val indicationState = rememberVisualIndicationState(
    interactionSource = interactionSource,
    isEnabled = enabled,
    isError = error != null,
  )
  // BasicTextField only takes its color through the text style, so this one does recompose while
  // it animates.
  val textColor by animateColorByState(style.textColors, indicationState)

  BasicTextField(
    value = value,
    onValueChange = onValueChange,
    modifier = modifier.testTag(testTag),
    enabled = enabled,
    singleLine = true,
    textStyle = style.textStyle.withColor(textColor),
    interactionSource = interactionSource,
    cursorBrush = SolidColor(AppTheme.stylesheet.colors.borderFocus),
    decorationBox = { innerTextField ->
      TextFieldDecoration(
        label = label,
        error = error,
        style = style,
        indicationState = indicationState,
        innerTextField = innerTextField,
      )
    },
  )
}

@Composable
private fun TextFieldDecoration(
  label: String,
  error: String?,
  style: TextFieldStyle,
  indicationState: VisualIndicationState,
  innerTextField: @Composable () -> Unit,
) {
  val stateMask = indicationState.stateMask
  Column(
    verticalArrangement = Arrangement.spacedBy(style.spacing),
  ) {
    Label(
      text = label,
      style = style.labelStyle.withColor(style.labelColors.colorFor(stateMask)),
    )
    Box(
      modifier = Modifier
        .fillMaxWidth()
        // A minimum, so the box grows with large text instead of clipping what you type.
        .heightIn(min = style.minHeight)
        .background(style.background, indicationState)
        .padding(style.padding),
      contentAlignment = Alignment.CenterStart,
    ) {
      innerTextField()
    }
    if (error != null) {
      // A live region, so a screen reader announces the error as soon as it appears.
      Label(
        text = error,
        modifier = Modifier.semantics {
          liveRegion = LiveRegionMode.Polite
        },
        style = style.captionStyle.withColor(style.errorColors.colorFor(stateMask)),
      )
    }
  }
}
