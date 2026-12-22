package com.hostly.sample.designsystem.components

import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import com.hostly.sample.designsystem.animation.animateColor
import com.hostly.sample.designsystem.styles.HeaderContainerStyle
import com.hostly.sample.designsystem.theme.AppTheme

/**
 * A whole screen: a header that stays put, content that scrolls under it, and an optional footer
 * that stays above the keyboard. Screens never deal with system bars or scrolling themselves.
 */
@Composable
fun HeaderContainer(
  header: Header,
  modifier: Modifier = Modifier,
  style: HeaderContainerStyle = AppTheme.stylesheet.headerContainerStyle,
  scrollState: ScrollState = rememberScrollState(),
  footer: (@Composable ColumnScope.() -> Unit)? = null,
  content: @Composable ColumnScope.() -> Unit,
) {
  val background = animateColor(style.backgroundColor)
  val sideInsets = WindowInsets.safeDrawing.only(WindowInsetsSides.Horizontal)
  val bottomInsets = WindowInsets.safeDrawing.only(
    WindowInsetsSides.Horizontal + WindowInsetsSides.Bottom,
  )

  Column(
    modifier = modifier
      .fillMaxSize()
      .drawBehind {
        drawRect(background.value)
      },
  ) {
    HeaderBar(
      header = header,
      style = style.header,
      modifier = Modifier
        // Above the content, or the content would draw over the shadow.
        .zIndex(1f)
        // The shadow grows over the first bit of scrolling. The position is read in the layer, so
        // scrolling never recomposes the header.
        .graphicsLayer {
          val progress = (scrollState.value / ShadowDistance.toPx()).coerceAtMost(1f)
          shadowElevation = style.header.scrolledElevation.toPx() * progress
        },
    )

    Column(
      modifier = Modifier
        .weight(1f)
        .fillMaxWidth()
        .verticalScroll(scrollState)
        .windowInsetsPadding(if (footer == null) bottomInsets else sideInsets)
        .padding(style.contentPadding),
      verticalArrangement = Arrangement.spacedBy(style.contentSpacing),
      content = content,
    )

    if (footer != null) {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .windowInsetsPadding(bottomInsets)
          .padding(style.footerPadding),
        content = footer,
      )
    }
  }
}

private val ShadowDistance = 16.dp
