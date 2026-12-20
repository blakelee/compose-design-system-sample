package com.hostly.sample.screens

import androidx.compose.foundation.layout.PaddingValues
import com.hostly.sample.designsystem.core.StateColors
import com.hostly.sample.designsystem.core.States
import com.hostly.sample.designsystem.styles.LabelType
import com.hostly.sample.designsystem.styles.RectangleStyle
import com.hostly.sample.designsystem.theme.CustomStylesheet
import com.hostly.sample.designsystem.theme.Stylesheet
import com.hostly.sample.designsystem.theme.withColor

/**
 * A feature's own stylesheet. The core system has no "guest count" badge, so this screen builds
 * one, but only from the main stylesheet's decisions: the badge borrows the checked checkbox's
 * fill and corners, so if design changes the checkbox, the badge follows. No new hex codes.
 */
class BadgeStylesheet(
  override val stylesheet: Stylesheet,
) : CustomStylesheet {

  val countBadgeStyle: CountBadgeStyle by lazy {
    val checkbox = stylesheet.checkboxStyle
    val checkedFill = checkbox.box.color.colorFor(States.Enabled, States.Checked)
    CountBadgeStyle(
      background = RectangleStyle(
        shape = checkbox.box.shape,
        color = StateColors(checkedFill),
      ),
      textStyle = stylesheet
        .labelStyle(LabelType.LabelSmall)
        .withColor(stylesheet.colors.textOnAccent),
      padding = PaddingValues(
        horizontal = stylesheet.dimensions.spacing100,
        vertical = stylesheet.dimensions.spacing25,
      ),
    )
  }
}
