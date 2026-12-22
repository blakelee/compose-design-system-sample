package com.hostly.sample.designsystem.tokens

import androidx.compose.ui.graphics.Color

/**
 * Tokens give primitives a job. A screen asks for [surfaceAccent], never for `Blue500`.
 *
 * Tokens are an interface, so a new theme or a new accent color is just another implementation.
 */
interface ColorTokens {
  val textPrimary: Color
  val textSecondary: Color
  val textDisabled: Color
  val textOnAccent: Color
  val textOnPrimary: Color
  val textOnDanger: Color
  val textAccent: Color
  val textDanger: Color

  val surfaceBackground: Color

  /** Anything that floats over the screen: menus and dialogs. */
  val surfaceElevated: Color

  val surfaceAccent: Color
  val surfaceAccentHover: Color
  val surfaceAccentPressed: Color
  val surfaceAccentDisabled: Color

  val surfacePrimary: Color
  val surfacePrimaryHover: Color
  val surfacePrimaryPressed: Color
  val surfacePrimaryDisabled: Color

  val surfaceDanger: Color
  val surfaceDangerHover: Color
  val surfaceDangerPressed: Color

  val surfaceSecondaryHover: Color
  val surfaceSecondaryPressed: Color

  val surfaceSwitchOff: Color
  val surfaceSwitchThumb: Color

  val borderPrimary: Color
  val borderFocus: Color
  val borderDanger: Color
}
