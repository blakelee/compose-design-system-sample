package com.hostly.sample.designsystem.components

import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import com.hostly.sample.designsystem.animation.animateColor
import com.hostly.sample.designsystem.theme.AppTheme

/**
 * Text, built straight on Compose's [BasicText]. It adds the system's default style, and animates
 * the style's color, so all text in the app fades when its state or the theme changes.
 */
@Composable
fun Label(
  text: String,
  modifier: Modifier = Modifier,
  style: TextStyle = AppTheme.stylesheet.labelStyle(),
  maxLines: Int = Int.MAX_VALUE,
) {
  val color = animateColor(style.color)
  BasicText(
    text = text,
    modifier = modifier,
    style = style,
    maxLines = maxLines,
    overflow = TextOverflow.Ellipsis,
    // Read while drawing, so a color change never lays the text out again.
    color = {
      color.value
    },
  )
}
