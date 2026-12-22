package com.hostly.sample.poster.mappings

import com.hostly.sample.designsystem.core.StateColors
import com.hostly.sample.designsystem.tokens.ColorTokens

/**
 * The outline Poster draws around its controls.
 */
internal fun posterOutline(colors: ColorTokens): StateColors = StateColors(
  normal = colors.borderPrimary,
  disabled = colors.textDisabled,
  focused = colors.borderFocus,
)
