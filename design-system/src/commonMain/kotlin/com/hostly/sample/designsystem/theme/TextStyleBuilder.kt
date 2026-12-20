package com.hostly.sample.designsystem.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import com.hostly.sample.designsystem.tokens.ColorTokens

/**
 * The approved twists on a text style. Colors come from tokens, so there is still no hex code at
 * the call site. Anything not on this list is not something a screen decides.
 *
 * Each call only records a choice. [build] applies them all in a single copy, however many there
 * are, instead of making a new [TextStyle] per change.
 */
class TextStyleBuilder internal constructor(
  private val baseStyle: TextStyle,
  private val colors: ColorTokens,
) {
  private var color: Color? = null
  private var fontWeight: FontWeight? = null
  private var textAlign: TextAlign? = null
  private var textDecoration: TextDecoration? = null

  fun secondary() {
    color = colors.textSecondary
  }

  fun accent() {
    color = colors.textAccent
  }

  fun danger() {
    color = colors.textDanger
  }

  fun center() {
    textAlign = TextAlign.Center
  }

  fun underlined() {
    textDecoration = TextDecoration.Underline
  }

  fun bold() {
    fontWeight = FontWeight.Bold
  }

  internal fun build(): TextStyle = baseStyle.copy(
    color = color ?: baseStyle.color,
    fontWeight = fontWeight ?: baseStyle.fontWeight,
    textAlign = textAlign ?: baseStyle.textAlign,
    textDecoration = textDecoration ?: baseStyle.textDecoration,
  )
}
