package com.hostly.sample.designsystem.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle

/**
 * The one change a component makes itself: its text color depends on the current state.
 */
fun TextStyle.withColor(color: Color): TextStyle = copy(color = color)
