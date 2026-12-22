package com.hostly.sample.designsystem.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import com.hostly.sample.designsystem.animation.animateColor
import com.hostly.sample.designsystem.icons.ArrowLeft
import com.hostly.sample.designsystem.icons.Close
import com.hostly.sample.designsystem.icons.Icons
import com.hostly.sample.designsystem.icons.More
import com.hostly.sample.designsystem.indication.rememberVisualIndicationState
import com.hostly.sample.designsystem.modifiers.background
import com.hostly.sample.designsystem.styles.HeaderStyle
import com.hostly.sample.designsystem.theme.AppTheme

/**
 * What kind of screen this is. The screen names it, and the header works out the rest: which
 * button to show, what a screen reader calls it, and where the title goes.
 */
sealed interface Header {
  val title: String
  val trailing: HeaderTrailingAccessory?

  /** A top-level screen. Nothing to go back to, so the title is large and starts at the edge. */
  data class Parent(
    override val title: String,
    override val trailing: HeaderTrailingAccessory? = null,
  ) : Header

  /** A screen you opened from another one. */
  data class Child(
    override val title: String,
    val onBackClick: () -> Unit,
    override val trailing: HeaderTrailingAccessory? = null,
  ) : Header

  /** A task on top of what you were doing. You close it instead of going back. */
  data class Modal(
    override val title: String,
    val onCloseClick: () -> Unit,
    override val trailing: HeaderTrailingAccessory? = null,
  ) : Header
}

/**
 * The button at the end of a header. A fixed menu, like the accessories of a row.
 */
sealed interface HeaderTrailingAccessory {
  data class Icon(
    val imageVector: ImageVector,
    val contentDescription: String,
    val onClick: () -> Unit,
  ) : HeaderTrailingAccessory

  /** Three dots that open a [Menu][com.hostly.sample.designsystem.components.Menu]. */
  data class Menu(
    val items: List<MenuItem>,
  ) : HeaderTrailingAccessory
}

/**
 * Draws a [Header]. Most screens use [HeaderContainer], which adds the content below it.
 */
@Composable
fun HeaderBar(
  header: Header,
  modifier: Modifier = Modifier,
  style: HeaderStyle = AppTheme.stylesheet.headerStyle,
  windowInsets: WindowInsets = WindowInsets.safeDrawing.only(
    WindowInsetsSides.Top + WindowInsetsSides.Horizontal,
  ),
) {
  val background = animateColor(style.backgroundColor)
  val divider = animateColor(style.dividerColor)
  Box(
    modifier = modifier
      .fillMaxWidth()
      // Before the insets, so the color runs under the status bar.
      .drawBehind {
        drawRect(background.value)
        val dividerHeight = style.dividerWidth.toPx()
        drawRect(
          color = divider.value,
          topLeft = Offset(
            x = 0f,
            y = size.height - dividerHeight,
          ),
          size = Size(
            width = size.width,
            height = dividerHeight,
          ),
        )
      }
      .windowInsetsPadding(windowInsets)
      .heightIn(min = style.minHeight)
      .padding(style.padding),
    contentAlignment = Alignment.Center,
  ) {
    when (header) {
      is Header.Parent -> Unit
      is Header.Child -> HeaderIconButton(
        imageVector = Icons.ArrowLeft,
        contentDescription = "Back",
        onClick = header.onBackClick,
        style = style,
        modifier = Modifier.align(Alignment.CenterStart),
      )

      is Header.Modal -> HeaderIconButton(
        imageVector = Icons.Close,
        contentDescription = "Close",
        onClick = header.onCloseClick,
        style = style,
        modifier = Modifier.align(Alignment.CenterStart),
      )
    }

    HeaderTitle(
      header = header,
      style = style,
    )

    header.trailing?.let { trailing ->
      TrailingAccessory(
        accessory = trailing,
        style = style,
        modifier = Modifier.align(Alignment.CenterEnd),
      )
    }
  }
}

@Composable
private fun HeaderTitle(
  header: Header,
  style: HeaderStyle,
) {
  val isParent = header is Header.Parent
  val buttonSpace = style.buttonSize + style.spacing
  Label(
    text = header.title,
    modifier = Modifier
      .fillMaxWidth()
      .padding(
        // The same space on both sides keeps the title centered with a button on only one.
        start = if (isParent) style.spacing else buttonSpace,
        end = buttonSpace,
      )
      .semantics {
        heading()
      },
    style = if (isParent) {
      style.parentTitleStyle
    } else {
      style.titleStyle.copy(textAlign = TextAlign.Center)
    },
  )
}

@Composable
private fun TrailingAccessory(
  accessory: HeaderTrailingAccessory,
  style: HeaderStyle,
  modifier: Modifier = Modifier,
) {
  when (accessory) {
    is HeaderTrailingAccessory.Icon -> HeaderIconButton(
      imageVector = accessory.imageVector,
      contentDescription = accessory.contentDescription,
      onClick = accessory.onClick,
      style = style,
      modifier = modifier,
    )

    is HeaderTrailingAccessory.Menu -> {
      var isOpen by remember {
        mutableStateOf(false)
      }
      // The box is what the menu lines up with.
      Box(modifier = modifier) {
        HeaderIconButton(
          imageVector = Icons.More,
          contentDescription = "More options",
          onClick = { isOpen = true },
          style = style,
        )
        Menu(
          isOpen = isOpen,
          onDismiss = { isOpen = false },
          items = accessory.items,
        )
      }
    }
  }
}

@Composable
private fun HeaderIconButton(
  imageVector: ImageVector,
  contentDescription: String,
  onClick: () -> Unit,
  style: HeaderStyle,
  modifier: Modifier = Modifier,
) {
  val interactionSource = remember {
    MutableInteractionSource()
  }
  val indicationState = rememberVisualIndicationState(interactionSource)
  Box(
    modifier = modifier
      // An icon doesn't grow with the text size, so this one can be a fixed size.
      .size(style.buttonSize)
      .background(style.buttonStyle.background, indicationState)
      .clickable(
        interactionSource = interactionSource,
        indication = null,
        role = Role.Button,
        onClick = onClick,
      )
      .semantics {
        this.contentDescription = contentDescription
      },
    contentAlignment = Alignment.Center,
  ) {
    Icon(
      imageVector = imageVector,
      contentDescription = null,
      tints = style.buttonStyle.textColors,
      indicationState = indicationState,
    )
  }
}
