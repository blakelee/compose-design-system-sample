package com.hostly.sample.designsystem.components

import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import com.hostly.sample.designsystem.theme.AppTheme

/**
 * Text, built straight on Compose's [BasicText]. All it adds is the system's default style.
 */
@Composable
fun Label(
  text: String,
  modifier: Modifier = Modifier,
  style: TextStyle = AppTheme.stylesheet.labelStyle(),
  maxLines: Int = Int.MAX_VALUE,
) {
  BasicText(
    text = text,
    modifier = modifier,
    style = style,
    maxLines = maxLines,
    overflow = TextOverflow.Ellipsis,
  )
}
