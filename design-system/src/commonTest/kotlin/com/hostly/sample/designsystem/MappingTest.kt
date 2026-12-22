package com.hostly.sample.designsystem

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import com.hostly.sample.designsystem.core.States.Checked
import com.hostly.sample.designsystem.core.States.Disabled
import com.hostly.sample.designsystem.core.States.Enabled
import com.hostly.sample.designsystem.core.States.Error
import com.hostly.sample.designsystem.core.States.Focused
import com.hostly.sample.designsystem.core.States.Hovered
import com.hostly.sample.designsystem.core.States.Pressed
import com.hostly.sample.designsystem.styles.ButtonSize
import com.hostly.sample.designsystem.styles.ButtonType
import com.hostly.sample.designsystem.styles.LabelType
import com.hostly.sample.designsystem.theme.Stylesheet
import com.hostly.sample.designsystem.tokens.DefaultDimensions
import com.hostly.sample.designsystem.tokens.LightColors
import com.hostly.sample.designsystem.tokens.Typography
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertSame

/**
 * A mapping is a plain function from a stylesheet to a data class, so product rules are checked
 * without rendering anything.
 */
class MappingTest {
  private val stylesheet = Stylesheet(
    colors = LightColors(),
    dimensions = DefaultDimensions,
    typography = Typography.Default,
  )

  @Test
  fun `a disabled primary button uses the disabled surface`() {
    val style = stylesheet.buttonStyle(ButtonType.Primary)
    assertEquals(
      expected = stylesheet.colors.surfacePrimaryDisabled,
      actual = style.background.normal.color.colorFor(Disabled),
    )
  }

  @Test
  fun `a ghost button has no fill until it is pressed`() {
    val style = stylesheet.buttonStyle(ButtonType.Ghost)
    assertEquals(
      expected = Color.Unspecified,
      actual = style.background.normal.color.colorFor(Enabled),
    )
    assertEquals(
      expected = stylesheet.colors.surfaceSecondaryPressed,
      actual = style.background.normal.color.colorFor(Enabled, Pressed),
    )
  }

  @Test
  fun `the focus ring is the normal shape with a thicker border`() {
    val background = stylesheet.buttonStyle(ButtonType.Accent).background
    assertEquals(
      expected = background.normal.copy(borderWidth = DefaultDimensions.borderWidthFocused),
      actual = background.focused,
    )
    assertEquals(
      expected = stylesheet.colors.textOnAccent,
      actual = background.focused.borderColor.colorFor(Enabled, Focused),
    )
  }

  @Test
  fun `a field with an error keeps its danger border under a pointer`() {
    val border = stylesheet.textFieldStyle.background.normal.borderColor
    assertEquals(
      expected = stylesheet.colors.borderDanger,
      actual = border.colorFor(Enabled, Error, Hovered),
    )
  }

  @Test
  fun `the same button style is built once and shared`() {
    assertSame(
      stylesheet.buttonStyle(ButtonType.Accent, ButtonSize.Small),
      stylesheet.buttonStyle(ButtonType.Accent, ButtonSize.Small),
    )
  }

  @Test
  fun `the same label type returns the same instance`() {
    assertSame(
      expected = stylesheet.labelStyle(LabelType.LabelSmall),
      actual = stylesheet.labelStyle(LabelType.LabelSmall),
    )
  }

  @Test
  fun `the text builder applies its choices and keeps the rest`() {
    val base = stylesheet.labelStyle(LabelType.ParagraphSmall)
    val style = stylesheet.labelStyle(LabelType.ParagraphSmall) {
      secondary()
      center()
    }
    assertEquals(
      expected = base.copy(
        color = stylesheet.colors.textSecondary,
        textAlign = TextAlign.Center,
      ),
      actual = style,
    )
  }

  @Test
  fun `a checked row still shows keyboard focus`() {
    val border = stylesheet.rowStyle.background.borderColor
    assertEquals(
      expected = stylesheet.colors.borderFocus,
      actual = border.colorFor(Enabled, Checked, Focused),
    )
  }

  @Test
  fun `a checked box shows its check in every state`() {
    val checkColors = stylesheet.checkboxStyle.checkColors
    listOf(Enabled, Pressed, Hovered, Focused, Disabled).forEach { state ->
      assertEquals(
        expected = stylesheet.colors.textOnAccent,
        actual = checkColors.colorFor(state, Checked),
      )
    }
    assertEquals(
      expected = Color.Unspecified,
      actual = checkColors.colorFor(Enabled, Hovered),
    )
  }
}
