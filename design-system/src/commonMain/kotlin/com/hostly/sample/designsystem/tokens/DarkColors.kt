package com.hostly.sample.designsystem.tokens

/**
 * The dark theme. Same tokens, different steps of the same ramps, so no component or screen has
 * to know it exists.
 *
 * It is not the light theme inverted. Accent text moves up to 400 so it stays readable on a dark
 * background, and the primary button turns light, which is why it has its own [textOnPrimary].
 */
class DarkColors(
  private val accent: AccentRamp = AccentRamp.Blue,
) : ColorTokens {
  override val textPrimary = Primitives.Gray50
  override val textSecondary = Primitives.Gray400
  override val textDisabled = Primitives.Gray600
  override val textOnAccent = Primitives.White
  override val textOnPrimary = Primitives.Gray950
  override val textOnDanger = Primitives.White
  override val textAccent = accent.c400
  override val textDanger = Primitives.Red400

  override val surfaceBackground = Primitives.Gray950
  override val surfaceElevated = Primitives.Gray900

  override val surfaceAccent = accent.c500
  override val surfaceAccentHover = accent.c600
  override val surfaceAccentPressed = accent.c700
  override val surfaceAccentDisabled = accent.c800

  override val surfacePrimary = Primitives.Gray50
  override val surfacePrimaryHover = Primitives.Gray200
  override val surfacePrimaryPressed = Primitives.Gray300
  override val surfacePrimaryDisabled = Primitives.Gray800

  override val surfaceDanger = Primitives.Red600
  override val surfaceDangerHover = Primitives.Red700
  override val surfaceDangerPressed = Primitives.Red800

  override val surfaceSecondaryHover = Primitives.Gray800
  override val surfaceSecondaryPressed = Primitives.Gray700

  override val surfaceSwitchOff = Primitives.Gray600
  override val surfaceSwitchThumb = Primitives.White

  override val borderPrimary = Primitives.Gray700
  override val borderFocus = accent.c400
  override val borderDanger = Primitives.Red500
}
