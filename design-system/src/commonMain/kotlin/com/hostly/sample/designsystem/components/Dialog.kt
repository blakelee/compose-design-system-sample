package com.hostly.sample.designsystem.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.window.DialogProperties
import com.hostly.sample.designsystem.modifiers.background
import com.hostly.sample.designsystem.styles.DialogStyle
import com.hostly.sample.designsystem.theme.AppTheme
import androidx.compose.ui.window.Dialog as ComposeDialog

/**
 * Asks someone to confirm before something happens. Show it while you need the answer, and stop
 * showing it from [onConfirm] and [onDismiss].
 *
 * @param isDestructive For something you can't undo. The confirm button turns into a warning.
 */
@Composable
fun Dialog(
  title: String,
  message: String,
  confirmText: String,
  dismissText: String,
  onConfirm: () -> Unit,
  onDismiss: () -> Unit,
  isDestructive: Boolean = false,
  style: DialogStyle = AppTheme.stylesheet.dialogStyle,
) {
  ComposeDialog(
    onDismissRequest = onDismiss,
    // The style sets the width, not the platform.
    properties = DialogProperties(usePlatformDefaultWidth = false),
  ) {
    Column(
      modifier = Modifier
        .padding(style.windowMargin)
        .widthIn(max = style.maxWidth)
        .fillMaxWidth()
        .shadow(
          elevation = style.elevation,
          shape = style.surface.shape,
        )
        .background(style.surface)
        .testTag(TestTags.Dialog)
        // Large text can make this taller than the window.
        .verticalScroll(rememberScrollState())
        .padding(style.padding),
      verticalArrangement = Arrangement.spacedBy(style.actionsSpacing),
    ) {
      Column(verticalArrangement = Arrangement.spacedBy(style.textSpacing)) {
        Label(
          text = title,
          modifier = Modifier.semantics {
            heading()
          },
          style = style.titleStyle,
        )
        Label(
          text = message,
          style = style.messageStyle,
        )
      }
      Column(verticalArrangement = Arrangement.spacedBy(style.buttonSpacing)) {
        Button(
          text = confirmText,
          onClick = onConfirm,
          modifier = Modifier.fillMaxWidth(),
          style = if (isDestructive) style.destructiveButton else style.confirmButton,
        )
        Button(
          text = dismissText,
          onClick = onDismiss,
          modifier = Modifier.fillMaxWidth(),
          style = style.dismissButton,
        )
      }
    }
  }
}
