package com.hostly.sample.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.hostly.sample.designsystem.components.Label
import com.hostly.sample.designsystem.indication.rememberVisualIndicationState
import com.hostly.sample.designsystem.modifiers.background
import com.hostly.sample.designsystem.theme.AppTheme

/**
 * Reads its style from the feature's own stylesheet, provided above by `withStylesheet`.
 */
@Composable
internal fun CountBadge(text: String) {
  val style = AppTheme.stylesheet<BadgeStylesheet>().countBadgeStyle
  val interactionSource = remember {
    MutableInteractionSource()
  }
  val indicationState = rememberVisualIndicationState(interactionSource)
  Box(
    modifier = Modifier
      .background(style.background, indicationState)
      .padding(style.padding),
  ) {
    Label(
      text = text,
      style = style.textStyle,
    )
  }
}
