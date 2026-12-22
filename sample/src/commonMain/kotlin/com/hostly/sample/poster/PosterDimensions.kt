package com.hostly.sample.poster

import androidx.compose.ui.unit.dp
import com.hostly.sample.designsystem.tokens.DefaultDimensions
import com.hostly.sample.designsystem.tokens.DimensionTokens

/**
 * Square corners, thick outlines and bigger controls. Spacing is delegated to the original
 * system, because Poster doesn't change it.
 */
internal object PosterDimensions : DimensionTokens by DefaultDimensions {
  override val corner50 = 0.dp
  override val corner100 = 0.dp
  override val corner200 = 0.dp

  override val borderWidth = 2.dp
  override val borderWidthFocused = 3.dp

  override val buttonLargeMinHeight = 56.dp
  override val textFieldMinHeight = 56.dp
  override val checkboxSize = 24.dp
  override val switchWidth = 48.dp
  override val switchHeight = 28.dp
  override val switchThumbSize = 16.dp

  // Poster uses outlines instead of shadows.
  override val elevationHeader = 0.dp
  override val elevationOverlay = 0.dp
}
