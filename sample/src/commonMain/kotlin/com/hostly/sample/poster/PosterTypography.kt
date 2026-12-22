package com.hostly.sample.poster

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.hostly.sample.designsystem.tokens.Typography

/**
 * The same six named styles in a monospaced font, with heavier headings and labels.
 */
internal val PosterTypography = Typography(
  headingLarge = Typography.Default.headingLarge.toPoster(FontWeight.Black),
  headingSmall = Typography.Default.headingSmall.toPoster(FontWeight.Black),
  paragraphMedium = Typography.Default.paragraphMedium.toPoster(FontWeight.Normal),
  paragraphSmall = Typography.Default.paragraphSmall.toPoster(FontWeight.Normal),
  labelMedium = Typography.Default.labelMedium.toPoster(FontWeight.Bold),
  labelSmall = Typography.Default.labelSmall.toPoster(FontWeight.Bold),
)

private fun TextStyle.toPoster(weight: FontWeight): TextStyle = copy(
  fontFamily = FontFamily.Monospace,
  fontWeight = weight,
)
