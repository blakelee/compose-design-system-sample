package com.hostly.sample.designsystem.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntRect
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupPositionProvider
import androidx.compose.ui.window.PopupProperties
import com.hostly.sample.designsystem.indication.rememberVisualIndicationState
import com.hostly.sample.designsystem.modifiers.background
import com.hostly.sample.designsystem.styles.MenuItemStyle
import com.hostly.sample.designsystem.styles.MenuStyle
import com.hostly.sample.designsystem.theme.AppTheme
import com.hostly.sample.designsystem.theme.withColor

/**
 * One choice in a [Menu].
 *
 * @param isDestructive For something you can't undo. It says what the item is, and the style
 * decides that means red.
 */
data class MenuItem(
  val text: String,
  val onClick: () -> Unit,
  val isEnabled: Boolean = true,
  val isSelected: Boolean = false,
  val isDestructive: Boolean = false,
)

/**
 * A short list of choices, next to whatever opened it. Put it in the same `Box` as its button.
 */
@Composable
fun Menu(
  isOpen: Boolean,
  onDismiss: () -> Unit,
  items: List<MenuItem>,
  style: MenuStyle = AppTheme.stylesheet.menuStyle,
) {
  if (!isOpen) {
    return
  }
  Popup(
    popupPositionProvider = MenuPosition,
    onDismissRequest = onDismiss,
    // Takes focus, so the keyboard and screen readers move into the menu.
    properties = PopupProperties(focusable = true),
  ) {
    Column(
      modifier = Modifier
        .padding(style.margin)
        .shadow(
          elevation = style.elevation,
          shape = style.surface.shape,
        )
        .background(style.surface)
        .testTag(TestTags.Menu)
        .widthIn(min = style.minWidth)
        .width(IntrinsicSize.Max)
        .verticalScroll(rememberScrollState())
        .padding(style.padding),
    ) {
      items.forEach { item ->
        MenuRow(
          item = item,
          style = if (item.isDestructive) style.destructiveItem else style.item,
          onClick = {
            onDismiss()
            item.onClick()
          },
        )
      }
    }
  }
}

@Composable
private fun MenuRow(
  item: MenuItem,
  style: MenuItemStyle,
  onClick: () -> Unit,
) {
  val interactionSource = remember {
    MutableInteractionSource()
  }
  val indicationState = rememberVisualIndicationState(
    interactionSource = interactionSource,
    isEnabled = item.isEnabled,
    isSelected = item.isSelected,
  )
  Box(
    modifier = Modifier
      .fillMaxWidth()
      .heightIn(min = style.minHeight)
      .background(style.background, indicationState)
      .clickable(
        interactionSource = interactionSource,
        indication = null,
        enabled = item.isEnabled,
        role = Role.Button,
        onClick = onClick,
      )
      .semantics {
        if (item.isSelected) {
          selected = true
        }
      }
      .padding(style.padding),
    contentAlignment = Alignment.CenterStart,
  ) {
    Label(
      text = item.text,
      style = style.textStyle.withColor(style.textColors.colorFor(indicationState.stateMask)),
    )
  }
}

/**
 * Below the anchor with their ends lined up, or above it when there's no room below.
 */
private object MenuPosition : PopupPositionProvider {
  override fun calculatePosition(
    anchorBounds: IntRect,
    windowSize: IntSize,
    layoutDirection: LayoutDirection,
    popupContentSize: IntSize,
  ): IntOffset {
    val x = when (layoutDirection) {
      LayoutDirection.Ltr -> anchorBounds.right - popupContentSize.width
      LayoutDirection.Rtl -> anchorBounds.left
    }
    val fitsBelow = anchorBounds.bottom + popupContentSize.height <= windowSize.height
    val y = if (fitsBelow) {
      anchorBounds.bottom
    } else {
      anchorBounds.top - popupContentSize.height
    }
    return IntOffset(
      x = x.coerceIn(0, (windowSize.width - popupContentSize.width).coerceAtLeast(0)),
      y = y.coerceAtLeast(0),
    )
  }
}
