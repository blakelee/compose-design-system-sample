package com.hostly.sample.designsystem

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.platform.Font
import com.hostly.sample.designsystem.tokens.Typography

private val TestFont = FontFamily(
  Font("fonts/DMSans-Medium.ttf", FontWeight.Medium),
  Font("fonts/DMSans-SemiBold.ttf", FontWeight.SemiBold),
  Font("fonts/DMSans-Bold.ttf", FontWeight.Bold),
)

/**
 * The real type scale in a font that ships with the tests. The system font changes between macOS
 * versions, so screenshots drawn with it only match on the machine that recorded them.
 */
val TestTypography: Typography = with(Typography.Default) {
  Typography(
    headingLarge = headingLarge.inTestFont(),
    headingSmall = headingSmall.inTestFont(),
    paragraphMedium = paragraphMedium.inTestFont(),
    paragraphSmall = paragraphSmall.inTestFont(),
    labelMedium = labelMedium.inTestFont(),
    labelSmall = labelSmall.inTestFont(),
  )
}

private fun TextStyle.inTestFont(): TextStyle = copy(fontFamily = TestFont)
