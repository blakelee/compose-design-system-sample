package com.hostly.sample.designsystem.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.text.TextStyle
import com.hostly.sample.designsystem.core.LazyMap
import com.hostly.sample.designsystem.styles.ButtonSize
import com.hostly.sample.designsystem.styles.ButtonStyle
import com.hostly.sample.designsystem.styles.ButtonType
import com.hostly.sample.designsystem.styles.CheckboxStyle
import com.hostly.sample.designsystem.styles.DialogStyle
import com.hostly.sample.designsystem.styles.HeaderContainerStyle
import com.hostly.sample.designsystem.styles.HeaderStyle
import com.hostly.sample.designsystem.styles.LabelType
import com.hostly.sample.designsystem.styles.MenuStyle
import com.hostly.sample.designsystem.styles.RowStyle
import com.hostly.sample.designsystem.styles.SwitchStyle
import com.hostly.sample.designsystem.styles.TextFieldStyle
import com.hostly.sample.designsystem.styles.inputs.ButtonStyleInputs
import com.hostly.sample.designsystem.tokens.ColorTokens
import com.hostly.sample.designsystem.tokens.DimensionTokens
import com.hostly.sample.designsystem.tokens.Typography

/**
 * The one object a screen reads its look from. It holds the tokens, and every component style is
 * built from them the first time something asks for it. The [StylesheetMappings] decide how.
 *
 * Read it with `AppTheme.stylesheet`. Never take it as a parameter.
 */
@Immutable
class Stylesheet(
  val colors: ColorTokens,
  val dimensions: DimensionTokens,
  val typography: Typography,
  mappings: StylesheetMappings = StylesheetMappings(),
) {
  private val textStyles: LazyMap<LabelType, TextStyle> = lazyMap(mappings.label)
  private val buttonStyles: LazyMap<ButtonStyleInputs, ButtonStyle> = lazyMap(mappings.button)
  val checkboxStyle: CheckboxStyle by lazyStyle(mappings.checkbox)
  val rowStyle: RowStyle by lazyStyle(mappings.row)
  val switchStyle: SwitchStyle by lazyStyle(mappings.switch)
  val textFieldStyle: TextFieldStyle by lazyStyle(mappings.textField)
  val headerStyle: HeaderStyle by lazyStyle(mappings.header)
  val headerContainerStyle: HeaderContainerStyle by lazyStyle(mappings.headerContainer)
  val menuStyle: MenuStyle by lazyStyle(mappings.menu)
  val dialogStyle: DialogStyle by lazyStyle(mappings.dialog)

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
