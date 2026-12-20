package com.hostly.sample.designsystem.theme.mappings

import androidx.compose.ui.text.TextStyle
import com.hostly.sample.designsystem.styles.LabelType
import com.hostly.sample.designsystem.theme.Stylesheet
import com.hostly.sample.designsystem.theme.withColor

/**
 * The named type styles, in the default text color.
 */
internal fun mapLabelStyle(
  stylesheet: Stylesheet,
  type: LabelType,
): TextStyle {
  val typography = stylesheet.typography
  val style = when (type) {
    LabelType.HeadingLarge -> typography.headingLarge
    LabelType.HeadingSmall -> typography.headingSmall
    LabelType.ParagraphMedium -> typography.paragraphMedium
    LabelType.ParagraphSmall -> typography.paragraphSmall
    LabelType.LabelMedium -> typography.labelMedium
    LabelType.LabelSmall -> typography.labelSmall
  }
  return style.withColor(stylesheet.colors.textPrimary)
}
