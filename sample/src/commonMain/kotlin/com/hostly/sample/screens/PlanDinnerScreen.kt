package com.hostly.sample.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.hostly.sample.designsystem.components.Button
import com.hostly.sample.designsystem.components.Dialog
import com.hostly.sample.designsystem.components.Header
import com.hostly.sample.designsystem.components.HeaderContainer
import com.hostly.sample.designsystem.components.HeaderTrailingAccessory
import com.hostly.sample.designsystem.components.Label
import com.hostly.sample.designsystem.components.MenuItem
import com.hostly.sample.designsystem.components.RowItem
import com.hostly.sample.designsystem.components.RowTrailingAccessory
import com.hostly.sample.designsystem.components.TextField
import com.hostly.sample.designsystem.styles.ButtonType
import com.hostly.sample.designsystem.styles.LabelType
import com.hostly.sample.designsystem.theme.AppTheme

const val MaxNameLength = 40

/**
 * A small screen built only from the design system. Notice what it never says: no colors, no
 * corner radii, no pressed or focused states. It names decisions and handles the product logic.
 */
@Composable
fun PlanDinnerScreen(
  isDark: Boolean,
  onDarkChange: (Boolean) -> Unit,
  usePoster: Boolean,
  onPosterChange: (Boolean) -> Unit,
  onSave: (PlanDinnerResult) -> Unit,
  onCancel: () -> Unit,
  modifier: Modifier = Modifier,
) {
  var name by rememberSaveable {
    mutableStateOf("")
  }
  var allowPlusOnes by rememberSaveable {
    mutableStateOf(true)
  }
  var isConfirmingDiscard by rememberSaveable {
    mutableStateOf(false)
  }
  val nameError = if (name.length > MaxNameLength) {
    "Keep it under $MaxNameLength characters"
  } else {
    null
  }
  val canSave = name.isNotBlank() && nameError == null

  AppTheme.withStylesheet(::BadgeStylesheet) {
    val stylesheet = AppTheme.stylesheet
    val spacing = stylesheet.dimensions

    HeaderContainer(
      header = Header.Modal(
        title = "Plan a dinner",
        onCloseClick = {
          if (name.isBlank()) onCancel() else isConfirmingDiscard = true
        },
        trailing = HeaderTrailingAccessory.Menu(
          items = listOf(
            MenuItem(
              text = "Clear name",
              onClick = { name = "" },
              isEnabled = name.isNotEmpty(),
            ),
            MenuItem(
              text = "Discard dinner",
              onClick = { isConfirmingDiscard = true },
              isDestructive = true,
            ),
          ),
        ),
      ),
      modifier = modifier,
      footer = {
        Button(
          text = "Save",
          onClick = {
            onSave(
              PlanDinnerResult(
                name = name.trim(),
                allowPlusOnes = allowPlusOnes,
              ),
            )
          },
          modifier = Modifier.fillMaxWidth(),
          style = stylesheet.buttonStyle(ButtonType.Accent),
          enabled = canSave,
        )
      },
    ) {
      Row(
        horizontalArrangement = Arrangement.spacedBy(spacing.spacing150),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Label(
          text = "Dinner at my place",
          style = stylesheet.labelStyle(LabelType.HeadingSmall),
        )
        CountBadge(text = "3 going")
      }

      TextField(
        value = name,
        onValueChange = { name = it },
        label = "Event name",
        modifier = Modifier.fillMaxWidth(),
        error = nameError,
      )

      // Rows sit with no gap between them.
      Column {
        RowItem(
          title = "Allow plus-ones",
          trailing = RowTrailingAccessory.Checkbox(
            checked = allowPlusOnes,
            onCheckedChange = { allowPlusOnes = it },
          ),
        )
        RowItem(
          title = "Date",
          trailing = RowTrailingAccessory.Value("Sat, Mar 14"),
        )
        RowItem(
          title = "Location",
          trailing = RowTrailingAccessory.Navigation,
          onClick = {},
        )
      }

      Column {
        RowItem(
          title = "Dark theme",
          trailing = RowTrailingAccessory.Switch(
            checked = isDark,
            onCheckedChange = onDarkChange,
          ),
        )
        RowItem(
          title = "New design system",
          trailing = RowTrailingAccessory.Switch(
            checked = usePoster,
            onCheckedChange = onPosterChange,
          ),
        )
      }

      Label(
        text = "Everything on this screen comes from one stylesheet.",
        modifier = Modifier.fillMaxWidth(),
        style = stylesheet.labelStyle(LabelType.ParagraphSmall) {
          secondary()
          center()
        },
      )
    }

    if (isConfirmingDiscard) {
      Dialog(
        title = "Discard this dinner?",
        message = "Nothing you've added will be saved.",
        confirmText = "Discard",
        dismissText = "Keep editing",
        onConfirm = {
          isConfirmingDiscard = false
          onCancel()
        },
        onDismiss = { isConfirmingDiscard = false },
        isDestructive = true,
      )
    }
  }
}
