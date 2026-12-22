package com.hostly.sample.designsystem.styles

import androidx.compose.runtime.Immutable
import androidx.compose.ui.text.TextStyle
import com.hostly.sample.designsystem.core.StateColors

/**
 * A row's look, plus the styles of the accessories it can hold. The checkbox at the end of a row
 * is the real checkbox, drawn with [checkboxStyle], and the same goes for the switch.
 */
@Immutable
data class RowStyle(
  val titleStyle: TextStyle,
  val titleColors: StateColors,
  val valueStyle: TextStyle,
  val valueColors: StateColors,
  val background: RectangleStyle,
  val layout: RowLayoutStyle,
  val checkboxStyle: CheckboxStyle,
  val switchStyle: SwitchStyle,
  val chevronColors: StateColors,
)
