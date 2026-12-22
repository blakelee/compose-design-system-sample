package com.hostly.sample.designsystem.animation

import androidx.compose.animation.VectorConverter
import androidx.compose.animation.core.AnimationVector4D
import androidx.compose.animation.core.TwoWayConverter
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.colorspace.ColorSpaces

/**
 * Every color animation runs in sRGB. [Color.Unspecified] lives in its own color space, and an
 * animation created from it can hand the renderer a color it cannot draw.
 */
internal val SrgbColorConverter: TwoWayConverter<Color, AnimationVector4D> =
  Color.VectorConverter(ColorSpaces.Srgb)
