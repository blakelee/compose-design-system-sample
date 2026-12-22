package com.hostly.sample.designsystem.tokens

/**
 * The light theme. Every accent state follows the ramp rule: 500, 600 on hover, 700 when
 * pressed, 100 when disabled.
 */
class LightColors(
  private val accent: AccentRamp = AccentRamp.Blue,
) : ColorTokens {
  override val textPrimary = Primitives.Gray950
  override val textSecondary = Primitives.Gray500
  override val textDisabled = Primitives.Gray300
  override val textOnAccent = Primitives.White
  override val textOnPrimary = Primitives.White
  override val textOnDanger = Primitives.White
  override val textAccent = accent.c500
  override val textDanger = Primitives.Red600

  override val surfaceBackground = Primitives.White
  override val surfaceElevated = Primitives.White

  override val surfaceAccent = accent.c500
  override val surfaceAccentHover = accent.c600
  override val surfaceAccentPressed = accent.c700
  override val surfaceAccentDisabled = accent.c100

  override val surfacePrimary = Primitives.Gray950
  override val surfacePrimaryHover = Primitives.Gray800
  override val surfacePrimaryPressed = Primitives.Gray700
  override val surfacePrimaryDisabled = Primitives.Gray100

  override val surfaceDanger = Primitives.Red600
  override val surfaceDangerHover = Primitives.Red700
  override val surfaceDangerPressed = Primitives.Red800

  override val surfaceSecondaryHover = Primitives.Gray100
  override val surfaceSecondaryPressed = Primitives.Gray200

  override val surfaceSwitchOff = Primitives.Gray300
  override val surfaceSwitchThumb = Primitives.White

  override val borderPrimary = Primitives.Gray200
  override val borderFocus = accent.c500
  override val borderDanger = Primitives.Red500
}
