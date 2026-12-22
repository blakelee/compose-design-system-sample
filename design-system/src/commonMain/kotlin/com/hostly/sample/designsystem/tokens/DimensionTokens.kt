package com.hostly.sample.designsystem.tokens

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Sizes with a job. Spacing pivots on [spacing100] = 8 dp, and every other step is the name
 * divided by 100, times 8.
 */
interface DimensionTokens {
  val spacing25: Dp
  val spacing50: Dp
  val spacing100: Dp
  val spacing150: Dp
  val spacing200: Dp
  val spacing300: Dp

  val corner50: Dp
  val corner100: Dp
  val corner200: Dp

  val borderWidth: Dp
  val borderWidthFocused: Dp

  // Anything that holds text gets a minimum height, never a fixed one. Text grows with the
  // device's font size setting, and a fixed height would clip it.
  val buttonLargeMinHeight: Dp
  val buttonLargeHorizontalPadding: Dp
  val buttonSmallMinHeight: Dp
  val buttonSmallHorizontalPadding: Dp

  val rowMinHeight: Dp
  val textFieldMinHeight: Dp
  val checkboxSize: Dp
  val switchWidth: Dp
  val switchHeight: Dp
  val switchThumbSize: Dp
  val headerMinHeight: Dp
  val headerButtonSize: Dp
  val menuMinWidth: Dp
  val menuItemMinHeight: Dp
  val dialogMaxWidth: Dp

  /** The shadow under a header once content scrolls beneath it. */
  val elevationHeader: Dp

  /** The shadow under menus and dialogs. */
  val elevationOverlay: Dp
}
