package com.hostly.sample.designsystem.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.text.TextStyle
import com.hostly.sample.designsystem.styles.ButtonStyle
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
import com.hostly.sample.designsystem.theme.mappings.mapButtonStyle
import com.hostly.sample.designsystem.theme.mappings.mapCheckboxStyle
import com.hostly.sample.designsystem.theme.mappings.mapDialogStyle
import com.hostly.sample.designsystem.theme.mappings.mapHeaderContainerStyle
import com.hostly.sample.designsystem.theme.mappings.mapHeaderStyle
import com.hostly.sample.designsystem.theme.mappings.mapLabelStyle
import com.hostly.sample.designsystem.theme.mappings.mapMenuStyle
import com.hostly.sample.designsystem.theme.mappings.mapRowStyle
import com.hostly.sample.designsystem.theme.mappings.mapSwitchStyle
import com.hostly.sample.designsystem.theme.mappings.mapTextFieldStyle

/**
 * How a [Stylesheet] turns its tokens into each component's style.
 *
 * Replace one to change how that component looks everywhere. The rest keep working, so an app can
 * move to a new design system one component at a time:
 *
 * ```
 * StylesheetMappings(button = ::mapPosterButtonStyle)
 * ```
 */
@Immutable
data class StylesheetMappings(
  val label: (Stylesheet, LabelType) -> TextStyle = ::mapLabelStyle,
  val button: (Stylesheet, ButtonStyleInputs) -> ButtonStyle = ::mapButtonStyle,
  val checkbox: (Stylesheet) -> CheckboxStyle = ::mapCheckboxStyle,
  val row: (Stylesheet) -> RowStyle = ::mapRowStyle,
  val switch: (Stylesheet) -> SwitchStyle = ::mapSwitchStyle,
  val textField: (Stylesheet) -> TextFieldStyle = ::mapTextFieldStyle,
  val header: (Stylesheet) -> HeaderStyle = ::mapHeaderStyle,
  val headerContainer: (Stylesheet) -> HeaderContainerStyle = ::mapHeaderContainerStyle,
  val menu: (Stylesheet) -> MenuStyle = ::mapMenuStyle,
  val dialog: (Stylesheet) -> DialogStyle = ::mapDialogStyle,
)
