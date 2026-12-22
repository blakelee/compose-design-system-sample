package com.hostly.sample.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import com.hostly.sample.designsystem.animation.animateColor
import com.hostly.sample.designsystem.components.Button
import com.hostly.sample.designsystem.components.Label
import com.hostly.sample.designsystem.components.RowItem
import com.hostly.sample.designsystem.components.RowTrailingAccessory
import com.hostly.sample.designsystem.components.TextField
import com.hostly.sample.designsystem.modifiers.background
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
  val nameError = if (name.length > MaxNameLength) {
    "Keep it under $MaxNameLength characters"
  } else {
    null
  }
  val canSave = name.isNotBlank() && nameError == null

  AppTheme.withStylesheet(::BadgeStylesheet) {
    val stylesheet = AppTheme.stylesheet
    val spacing = stylesheet.dimensions
    val background = animateColor(stylesheet.colors.surfaceBackground)

    Column(
      modifier = modifier
        .fillMaxSize()
        .drawBehind {
          drawRect(background.value)
        }
        .verticalScroll(rememberScrollState())
        .safeDrawingPadding()
        .padding(spacing.spacing300),
      verticalArrangement = Arrangement.spacedBy(spacing.spacing300),
    ) {
      Row(
        horizontalArrangement = Arrangement.spacedBy(spacing.spacing150),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Label(
          text = "Plan a dinner",
          style = stylesheet.labelStyle(LabelType.HeadingLarge),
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

      Row(
        horizontalArrangement = Arrangement.spacedBy(spacing.spacing200),
      ) {
        Button(
          text = "Cancel",
          onClick = onCancel,
          modifier = Modifier.weight(1f),
          style = stylesheet.buttonStyle(ButtonType.Ghost),
        )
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
          modifier = Modifier.weight(1f),
          style = stylesheet.buttonStyle(ButtonType.Accent),
          enabled = canSave,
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
  }
}
