package com.hostly.sample.designsystem

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.isToggleable
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.test.performTouchInput
import androidx.compose.ui.test.runComposeUiTest
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.hostly.sample.designsystem.components.Button
import com.hostly.sample.designsystem.components.CheckboxBox
import com.hostly.sample.designsystem.components.Dialog
import com.hostly.sample.designsystem.components.Header
import com.hostly.sample.designsystem.components.HeaderBar
import com.hostly.sample.designsystem.components.HeaderTrailingAccessory
import com.hostly.sample.designsystem.components.Menu
import com.hostly.sample.designsystem.components.MenuItem
import com.hostly.sample.designsystem.components.RowItem
import com.hostly.sample.designsystem.components.RowTrailingAccessory
import com.hostly.sample.designsystem.components.Switch
import com.hostly.sample.designsystem.components.TestTags
import com.hostly.sample.designsystem.components.TextField
import com.hostly.sample.designsystem.indication.VisualIndicationState
import com.hostly.sample.designsystem.styles.ButtonSize
import com.hostly.sample.designsystem.styles.ButtonType
import com.hostly.sample.designsystem.theme.AppTheme
import com.hostly.sample.designsystem.tokens.ColorTokens
import com.hostly.sample.designsystem.tokens.DarkColors
import com.hostly.sample.designsystem.tokens.LightColors
import kotlin.test.Test

/**
 * Every component in its real variants. When a token changes, these show exactly what moved.
 */
@OptIn(ExperimentalTestApi::class)
class ComponentScreenshotTest {
  @Test
  fun buttons() = runComposeUiTest {
    setContent {
      Gallery {
        ButtonType.entries.forEach { type ->
          Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            ButtonSize.entries.forEach { size ->
              Button(
                text = type.name,
                onClick = {},
                style = AppTheme.stylesheet.buttonStyle(type, size),
              )
            }
            Button(
              text = "Off",
              onClick = {},
              style = AppTheme.stylesheet.buttonStyle(type),
              enabled = false,
            )
          }
        }
      }
    }
    assertScreenshot("buttons")
  }

  @Test
  fun focusedButton() = runComposeUiTest {
    setContent {
      val focusRequester = remember {
        FocusRequester()
      }
      Gallery {
        Button(
          text = "Focused",
          onClick = {},
          modifier = Modifier.focusRequester(focusRequester),
          style = AppTheme.stylesheet.buttonStyle(ButtonType.Accent),
        )
      }
      LaunchedEffect(Unit) {
        focusRequester.requestFocus()
      }
    }
    mainClock.advanceTimeBy(300)
    assertScreenshot("button_focused")
  }

  @Test
  fun rows() = runComposeUiTest {
    setContent {
      Gallery {
        RowsContent()
      }
    }
    assertScreenshot("rows")
  }

  @Test
  fun rowsRightToLeft() = runComposeUiTest {
    setContent {
      CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        Gallery {
          RowsContent()
        }
      }
    }
    assertScreenshot("rows_rtl")
  }

  @Test
  fun textFields() = runComposeUiTest {
    setContent {
      Gallery {
        TextField(
          value = "Taco night",
          onValueChange = {},
          label = "Event name",
        )
        TextField(
          value = "A very long name that goes on",
          onValueChange = {},
          label = "Event name",
          error = "Keep it under 20 characters",
        )
        TextField(
          value = "Locked",
          onValueChange = {},
          label = "Event name",
          enabled = false,
        )
      }
    }
    assertScreenshot("text_fields")
  }

  /**
   * Text at twice its size. Every component should grow around it, with nothing clipped.
   */
  @Test
  fun largeText() = runComposeUiTest {
    setContent {
      val density = Density(
        density = LocalDensity.current.density,
        fontScale = 2f,
      )
      CompositionLocalProvider(LocalDensity provides density) {
        Gallery {
          ButtonSize.entries.forEach { size ->
            Button(
              text = "Save changes",
              onClick = {},
              style = AppTheme.stylesheet.buttonStyle(ButtonType.Accent, size),
            )
          }
          TextField(
            value = "Taco night",
            onValueChange = {},
            label = "Event name",
          )
          RowItem(
            title = "Let guests bring plus-ones",
            trailing = RowTrailingAccessory.Navigation,
            onClick = {},
          )
        }
      }
    }
    assertScreenshot("large_text")
  }

  @Test
  fun darkTheme() = runComposeUiTest {
    setContent {
      Gallery(colors = DarkColors()) {
        ButtonType.entries.forEach { type ->
          Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Button(
              text = type.name,
              onClick = {},
              style = AppTheme.stylesheet.buttonStyle(type),
            )
            Button(
              text = "Off",
              onClick = {},
              style = AppTheme.stylesheet.buttonStyle(type),
              enabled = false,
            )
          }
        }
        RowsContent()
        TextField(
          value = "Taco night",
          onValueChange = {},
          label = "Event name",
        )
        TextField(
          value = "A very long name that goes on",
          onValueChange = {},
          label = "Event name",
          error = "Keep it under 20 characters",
        )
      }
    }
    assertScreenshot("dark_theme")
  }

  @Test
  fun pressedRow() = assertPressedRow(
    colors = LightColors(),
    name = "row_pressed",
  )

  @Test
  fun pressedRowDark() = assertPressedRow(
    colors = DarkColors(),
    name = "row_pressed_dark",
  )

  /**
   * Holds a finger on every row at once, so each accessory is seen on the pressed fill.
   */
  private fun assertPressedRow(
    colors: ColorTokens,
    name: String,
  ) = runComposeUiTest {
    setContent {
      Gallery(colors = colors) {
        Column {
          listOf(false, true).forEach { checked ->
            RowItem(
              title = "Checkbox $checked",
              trailing = RowTrailingAccessory.Checkbox(
                checked = checked,
                onCheckedChange = {},
              ),
            )
            RowItem(
              title = "Switch $checked",
              trailing = RowTrailingAccessory.Switch(
                checked = checked,
                onCheckedChange = {},
              ),
            )
          }
          RowItem(
            title = "Navigation",
            trailing = RowTrailingAccessory.Navigation,
            onClick = {},
          )
        }
      }
    }
    val rows = onAllNodes(hasClickAction() or isToggleable())
    val centers = rows.fetchSemanticsNodes().map { node ->
      node.boundsInRoot.center
    }
    onRoot().performTouchInput {
      centers.forEachIndexed { pointer, center ->
        down(pointer, center)
      }
    }
    mainClock.advanceTimeBy(500)
    assertScreenshot(name)
  }

  /**
   * Off above, on below, in each state: resting, hovered, pressed, focused, disabled.
   */
  @Test
  fun checkboxes() = runComposeUiTest {
    setContent {
      Gallery {
        listOf(false, true).forEach { checked ->
          Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            CheckboxStates.forEach { applyState ->
              CheckboxBox(
                style = AppTheme.stylesheet.checkboxStyle,
                indicationState = remember {
                  VisualIndicationState().apply {
                    isChecked = checked
                    applyState()
                  }
                },
              )
            }
          }
        }
      }
    }
    assertScreenshot("checkboxes")
  }

  @Test
  fun switches() = runComposeUiTest {
    setContent {
      Gallery {
        listOf(true, false).forEach { enabled ->
          Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            listOf(false, true).forEach { checked ->
              Switch(
                checked = checked,
                onCheckedChange = {},
                enabled = enabled,
              )
            }
          }
        }
        RowItem(
          title = "Dark theme",
          trailing = RowTrailingAccessory.Switch(
            checked = true,
            onCheckedChange = {},
          ),
        )
      }
    }
    assertScreenshot("switches")
  }

  @Test
  fun headers() = runComposeUiTest {
    setContent {
      Gallery {
        val menu = HeaderTrailingAccessory.Menu(items = emptyList())
        HeaderBar(
          header = Header.Parent(
            title = "Home",
            trailing = menu,
          ),
        )
        HeaderBar(
          header = Header.Child(
            title = "Guests",
            onBackClick = {},
            trailing = menu,
          ),
        )
        HeaderBar(
          header = Header.Modal(
            title = "A long title that needs a second line",
            onCloseClick = {},
          ),
        )
      }
    }
    assertScreenshot("headers")
  }

  @Test
  fun menu() = runComposeUiTest {
    setContent {
      Gallery {
        Box(modifier = Modifier.align(Alignment.End)) {
          Button(
            text = "Sort",
            onClick = {},
          )
          Menu(
            isOpen = true,
            onDismiss = {},
            items = listOf(
              MenuItem(
                text = "Newest first",
                onClick = {},
                isSelected = true,
              ),
              MenuItem(
                text = "Oldest first",
                onClick = {},
              ),
              MenuItem(
                text = "By distance",
                onClick = {},
                isEnabled = false,
              ),
              MenuItem(
                text = "Delete all",
                onClick = {},
                isDestructive = true,
              ),
            ),
          )
        }
      }
    }
    assertScreenshot("menu", tag = TestTags.Menu)
  }

  @Test
  fun dialog() = runComposeUiTest {
    setContent {
      AppTheme(typography = TestTypography) {
        Dialog(
          title = "Discard this dinner?",
          message = "Nothing you've added will be saved.",
          confirmText = "Discard",
          dismissText = "Keep editing",
          onConfirm = {},
          onDismiss = {},
          isDestructive = true,
        )
      }
    }
    assertScreenshot("dialog", tag = TestTags.Dialog)
  }

  @Composable
  private fun RowsContent() {
    Column {
      RowItem(
        title = "Allow plus-ones",
        trailing = RowTrailingAccessory.Checkbox(
          checked = true,
          onCheckedChange = {},
        ),
      )
      RowItem(
        title = "Send reminders",
        trailing = RowTrailingAccessory.Checkbox(
          checked = false,
          onCheckedChange = {},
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
      RowItem(
        title = "Turned off",
        trailing = RowTrailingAccessory.Navigation,
        onClick = {},
        enabled = false,
      )
    }
  }

  @Composable
  private fun Gallery(
    colors: ColorTokens = LightColors(),
    content: @Composable ColumnScope.() -> Unit,
  ) {
    AppTheme(
      colors = colors,
      typography = TestTypography,
    ) {
      Column(
        modifier = Modifier
          .testTag(ScreenshotTag)
          .width(400.dp)
          .background(AppTheme.stylesheet.colors.surfaceBackground)
          .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
      ) {
        content()
      }
    }
  }

  private companion object {
    val CheckboxStates = listOf<VisualIndicationState.() -> Unit>(
      {},
      { isHovered = true },
      { isPressed = true },
      { isFocused = true },
      { isEnabled = false },
    )
  }
}
