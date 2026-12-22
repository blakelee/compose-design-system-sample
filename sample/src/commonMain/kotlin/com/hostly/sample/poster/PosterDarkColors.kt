package com.hostly.sample.poster

import com.hostly.sample.designsystem.tokens.ColorTokens

/**
 * Poster in dark: the ink and the paper trade places, and the yellow stays.
 */
internal object PosterDarkColors : ColorTokens {
  override val textPrimary = PosterPrimitives.Paper
  override val textSecondary = PosterPrimitives.Stone300
  override val textDisabled = PosterPrimitives.Stone500
  override val textOnAccent = PosterPrimitives.Ink
  override val textOnPrimary = PosterPrimitives.Ink
  override val textAccent = PosterPrimitives.Violet300
  override val textDanger = PosterPrimitives.Red300

  override val surfaceBackground = PosterPrimitives.Ink

  override val surfaceAccent = PosterPrimitives.Yellow
  override val surfaceAccentHover = PosterPrimitives.YellowDark
  override val surfaceAccentPressed = PosterPrimitives.YellowDarker
  override val surfaceAccentDisabled = PosterPrimitives.InkSofter

  override val surfacePrimary = PosterPrimitives.Paper
  override val surfacePrimaryHover = PosterPrimitives.PaperDark
  override val surfacePrimaryPressed = PosterPrimitives.PaperDarker
  override val surfacePrimaryDisabled = PosterPrimitives.InkSofter

  override val surfaceSecondaryHover = PosterPrimitives.InkSoft
  override val surfaceSecondaryPressed = PosterPrimitives.InkSofter

  override val surfaceSwitchOff = PosterPrimitives.Ink
  override val surfaceSwitchThumb = PosterPrimitives.Paper

  override val borderPrimary = PosterPrimitives.Paper
  override val borderFocus = PosterPrimitives.Violet300
  override val borderDanger = PosterPrimitives.Red300
}
