package com.hostly.sample.designsystem.tokens

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp

/**
 * Named text styles. Nobody writes `fontSize = 16.sp` in a screen: they pick the job the text
 * does. Heading for titles, paragraph for reading, label for short UI text.
 *
 * Hostly uses DM Sans; this sample uses the platform default font to stay small.
 */
data class Typography(
  val headingLarge: TextStyle,
  val headingSmall: TextStyle,
  val paragraphMedium: TextStyle,
  val paragraphSmall: TextStyle,
  val labelMedium: TextStyle,
  val labelSmall: TextStyle,
) {
  companion object {
    val Default = Typography(
      headingLarge = textStyle(
        size = 28.sp,
        lineHeight = 36.sp,
        weight = FontWeight.Bold,
      ),
      headingSmall = textStyle(
        size = 20.sp,
        lineHeight = 24.sp,
        weight = FontWeight.Bold,
      ),
      paragraphMedium = textStyle(
        size = 16.sp,
        lineHeight = 24.sp,
        weight = FontWeight.Medium,
      ),
      paragraphSmall = textStyle(
        size = 14.sp,
        lineHeight = 20.sp,
        weight = FontWeight.Medium,
      ),
      labelMedium = textStyle(
        size = 16.sp,
        lineHeight = 24.sp,
        weight = FontWeight.SemiBold,
      ),
      labelSmall = textStyle(
        size = 14.sp,
        lineHeight = 20.sp,
        weight = FontWeight.SemiBold,
      ),
    )
  }
}

/**
 * Every style reads its direction from the content, so a right-to-left name reads correctly
 * even inside a left-to-right layout.
 */
private fun textStyle(
  size: TextUnit,
  lineHeight: TextUnit,
  weight: FontWeight,
) = TextStyle(
  fontSize = size,
  lineHeight = lineHeight,
  fontWeight = weight,
  textDirection = TextDirection.Content,
)
