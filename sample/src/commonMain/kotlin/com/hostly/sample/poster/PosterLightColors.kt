package com.hostly.sample.poster

import com.hostly.sample.designsystem.tokens.ColorTokens

/**
 * Poster in light: ink on paper, with yellow for the main action. It fills in the same
 * [ColorTokens] as the original system, so every component already knows how to use it.
 */
internal object PosterLightColors : ColorTokens {
  override val textPrimary = PosterPrimitives.Ink
  override val textSecondary = PosterPrimitives.Stone700
  override val textDisabled = PosterPrimitives.Stone400
  override val textOnAccent = PosterPrimitives.Ink
  override val textOnPrimary = PosterPrimitives.Paper
  override val textOnDanger = PosterPrimitives.Paper
  override val textAccent = PosterPrimitives.Violet600
  override val textDanger = PosterPrimitives.Red600

  override val surfaceBackground = PosterPrimitives.Paper
  override val surfaceElevated = PosterPrimitives.Paper

  override val surfaceAccent = PosterPrimitives.Yellow
  override val surfaceAccentHover = PosterPrimitives.YellowDark
  override val surfaceAccentPressed = PosterPrimitives.YellowDarker
  override val surfaceAccentDisabled = PosterPrimitives.PaperDark

  override val surfacePrimary = PosterPrimitives.Ink
  override val surfacePrimaryHover = PosterPrimitives.InkSoft
  override val surfacePrimaryPressed = PosterPrimitives.InkSofter
  override val surfacePrimaryDisabled = PosterPrimitives.PaperDarker

  override val surfaceDanger = PosterPrimitives.Red600
  override val surfaceDangerHover = PosterPrimitives.Red700
  override val surfaceDangerPressed = PosterPrimitives.Red800

  override val surfaceSecondaryHover = PosterPrimitives.PaperDark
  override val surfaceSecondaryPressed = PosterPrimitives.PaperDarker

  override val surfaceSwitchOff = PosterPrimitives.Paper
  override val surfaceSwitchThumb = PosterPrimitives.Ink

  override val borderPrimary = PosterPrimitives.Ink
  override val borderFocus = PosterPrimitives.Violet600
  override val borderDanger = PosterPrimitives.Red600
}
