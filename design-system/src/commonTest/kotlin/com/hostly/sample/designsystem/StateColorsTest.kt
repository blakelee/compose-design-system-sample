package com.hostly.sample.designsystem

import androidx.compose.ui.graphics.Color
import com.hostly.sample.designsystem.core.StateColors
import com.hostly.sample.designsystem.core.States.Checked
import com.hostly.sample.designsystem.core.States.Disabled
import com.hostly.sample.designsystem.core.States.Enabled
import com.hostly.sample.designsystem.core.States.Error
import com.hostly.sample.designsystem.core.States.Focused
import com.hostly.sample.designsystem.core.States.Hovered
import com.hostly.sample.designsystem.core.States.Pressed
import com.hostly.sample.designsystem.core.States.Selected
import kotlin.test.Test
import kotlin.test.assertEquals

/**
 * The order of the rules is the design decision, so the tests name the behavior it guarantees.
 */
class StateColorsTest {
  private val colors = StateColors(
    normal = NormalColor,
    disabled = DisabledColor,
    pressed = PressedColor,
    focused = FocusedColor,
    hovered = HoveredColor,
    selected = SelectedColor,
    checked = CheckedColor,
    error = ErrorColor,
  )

  @Test
  fun `a press wins over hover and focus`() {
    assertEquals(
      expected = PressedColor,
      actual = colors.colorFor(Enabled, Pressed, Hovered, Focused),
    )
  }

  @Test
  fun `a selected element keeps its selected color under a pointer`() {
    assertEquals(
      expected = SelectedColor,
      actual = colors.colorFor(Enabled, Hovered, Selected),
    )
  }

  @Test
  fun `a checked box that is turned off looks off`() {
    assertEquals(
      expected = DisabledColor,
      actual = colors.colorFor(Disabled, Checked),
    )
  }

  @Test
  fun `a field with an error keeps the error color while pressed`() {
    assertEquals(
      expected = PressedColor,
      actual = colors.colorFor(Enabled, Error, Pressed),
    )
    assertEquals(
      expected = ErrorColor,
      actual = colors.colorFor(Enabled, Error),
    )
  }

  @Test
  fun `a state the style never set falls back to normal`() {
    val simple = StateColors(
      normal = NormalColor,
      pressed = PressedColor,
    )
    assertEquals(
      expected = NormalColor,
      actual = simple.colorFor(Enabled, Hovered, Selected, Checked),
    )
    assertEquals(
      expected = PressedColor,
      actual = simple.colorFor(Enabled, Pressed, Focused),
    )
  }

  @Test
  fun `a state the style never set never hides one it did`() {
    val checkedOnly = StateColors(
      normal = NormalColor,
      checked = CheckedColor,
    )
    listOf(Hovered, Pressed, Focused, Disabled, Selected, Error).forEach { state ->
      assertEquals(
        expected = CheckedColor,
        actual = checkedOnly.colorFor(state, Checked),
      )
    }

    val errorOnly = StateColors(
      normal = NormalColor,
      error = ErrorColor,
    )
    listOf(Hovered, Pressed, Focused).forEach { state ->
      assertEquals(
        expected = ErrorColor,
        actual = errorOnly.colorFor(state, Error),
      )
    }
  }

  @Test
  fun `a rule can forbid a state`() {
    val withError = colors.withRule(
      color = ErrorColor,
      require = Error,
      forbid = Disabled,
    )
    assertEquals(
      expected = ErrorColor,
      actual = withError.colorFor(Enabled, Error, Hovered),
    )
    assertEquals(
      expected = DisabledColor,
      actual = withError.colorFor(Disabled, Error),
    )
  }

  private companion object {
    val NormalColor = Color(0xFF000001)
    val DisabledColor = Color(0xFF000002)
    val PressedColor = Color(0xFF000003)
    val FocusedColor = Color(0xFF000004)
    val HoveredColor = Color(0xFF000005)
    val SelectedColor = Color(0xFF000006)
    val CheckedColor = Color(0xFF000007)
    val ErrorColor = Color(0xFF000008)
  }
}
