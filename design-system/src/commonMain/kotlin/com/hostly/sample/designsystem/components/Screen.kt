package com.hostly.sample.designsystem.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import com.hostly.sample.designsystem.animation.animateColor
import com.hostly.sample.designsystem.theme.AppTheme

/**
 * The background behind a whole screen. The color runs under the system bars and the content
 * stays clear of them.
 */
@Composable
fun Screen(
  modifier: Modifier = Modifier,
  content: @Composable BoxScope.() -> Unit,
) {
  val color = animateColor(AppTheme.stylesheet.colors.surfaceBackground)
  Box(
    modifier = modifier
      .fillMaxSize()
      .drawBehind {
        drawRect(color.value)
      }
      .safeDrawingPadding(),
    content = content,
  )
}
