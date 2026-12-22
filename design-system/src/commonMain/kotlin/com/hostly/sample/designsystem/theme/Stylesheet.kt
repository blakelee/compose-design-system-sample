package com.hostly.sample.designsystem.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.text.TextStyle
import com.hostly.sample.designsystem.core.LazyMap
import com.hostly.sample.designsystem.styles.ButtonSize
import com.hostly.sample.designsystem.styles.ButtonStyle
import com.hostly.sample.designsystem.styles.ButtonType
import com.hostly.sample.designsystem.styles.CheckboxStyle
import com.hostly.sample.designsystem.styles.LabelType
import com.hostly.sample.designsystem.styles.RowStyle
import com.hostly.sample.designsystem.styles.SwitchStyle
import com.hostly.sample.designsystem.styles.TextFieldStyle
import com.hostly.sample.designsystem.styles.inputs.ButtonStyleInputs
import com.hostly.sample.designsystem.theme.mappings.mapButtonStyle
import com.hostly.sample.designsystem.theme.mappings.mapCheckboxStyle
import com.hostly.sample.designsystem.theme.mappings.mapLabelStyle
import com.hostly.sample.designsystem.theme.mappings.mapRowStyle
import com.hostly.sample.designsystem.theme.mappings.mapSwitchStyle
import com.hostly.sample.designsystem.theme.mappings.mapTextFieldStyle
import com.hostly.sample.designsystem.tokens.ColorTokens
import com.hostly.sample.designsystem.tokens.DimensionTokens
import com.hostly.sample.designsystem.tokens.Typography

/**
 * The one object a screen reads its look from. It holds the tokens, and every component style is
 * built from them the first time something asks for it.
 *
 * Read it with `AppTheme.stylesheet`. Never take it as a parameter.
 */
@Immutable
class Stylesheet(
  val colors: ColorTokens,
  val dimensions: DimensionTokens,
  val typography: Typography,
) {
  private val textStyles: LazyMap<LabelType, TextStyle> = lazyMap(::mapLabelStyle)
  private val buttonStyles: LazyMap<ButtonStyleInputs, ButtonStyle> = lazyMap(::mapButtonStyle)
  val checkboxStyle: CheckboxStyle by lazyStyle(::mapCheckboxStyle)
  val rowStyle: RowStyle by lazyStyle(::mapRowStyle)
  val switchStyle: SwitchStyle by lazyStyle(::mapSwitchStyle)
  val textFieldStyle: TextFieldStyle by lazyStyle(::mapTextFieldStyle)

  /**
   * Describe the decision, not the values: `buttonStyle(ButtonType.Primary)`.
   */
  fun buttonStyle(
    type: ButtonType = ButtonType.Primary,
    size: ButtonSize = ButtonSize.Large,
  ): ButtonStyle = buttonStyles[ButtonStyleInputs(type, size)]

  /**
   * A named text style. Built once, so every caller gets the same instance.
   */
  fun labelStyle(
    type: LabelType = LabelType.ParagraphMedium,
  ): TextStyle = textStyles[type]

  /**
   * A named text style with small changes. They go through [TextStyleBuilder], which only offers
   * what design has approved:
   *
   * ```
   * stylesheet.labelStyle(LabelType.ParagraphSmall) {
   *   secondary()
   *   center()
   * }
   * ```
   */
  fun labelStyle(
    type: LabelType = LabelType.ParagraphMedium,
    builder: TextStyleBuilder.() -> Unit,
  ): TextStyle = TextStyleBuilder(textStyles[type], colors)
    .apply(builder)
    .build()

  /** One style, built from its mapping the first time it's read. */
  private fun <T : Any> lazyStyle(
    mapping: (Stylesheet) -> T,
  ): Lazy<T> = lazy {
    mapping(this)
  }

  /** One style per key, each built from the mapping the first time it's asked for. */
  private fun <K : Any, T : Any> lazyMap(
    mapping: (Stylesheet, K) -> T,
  ): LazyMap<K, T> = LazyMap { key ->
    mapping(this, key)
  }
}
