package com.hostly.sample.poster.mappings

import com.hostly.sample.designsystem.core.StateColors
import com.hostly.sample.designsystem.core.States
import com.hostly.sample.designsystem.tokens.ColorTokens

/**
 * The outline Poster draws around its controls. Focus outranks checked, so it always shows.
 */
internal fun posterOutline(colors: ColorTokens): StateColors = StateColors(
  normal = colors.borderPrimary,
  disabled = colors.textDisabled,
).withRule(
  color = colors.borderFocus,
  require = States.Focused,
  forbid = States.Disabled,
)
