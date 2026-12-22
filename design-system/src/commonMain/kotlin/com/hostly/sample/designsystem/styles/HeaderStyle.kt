package com.hostly.sample.designsystem.styles

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp

/**
 * @param parentTitleStyle The title of a top-level screen, which has nothing to go back to.
 * @param titleStyle The title of every other screen.
 * @param buttonStyle Colors the icon buttons on both sides. [buttonSize] sets how big they are.
 * @param dividerColor A line under the header, or no color for none.
 * @param scrolledElevation The shadow once content has scrolled under the header.
 */
@Immutable
data class HeaderStyle(
  val backgroundColor: Color,
  val parentTitleStyle: TextStyle,
  val titleStyle: TextStyle,
  val minHeight: Dp,
  val padding: PaddingValues,
  val spacing: Dp,
  val buttonStyle: ButtonStyle,
  val buttonSize: Dp,
  val dividerColor: Color,
  val dividerWidth: Dp,
  val scrolledElevation: Dp,
)
