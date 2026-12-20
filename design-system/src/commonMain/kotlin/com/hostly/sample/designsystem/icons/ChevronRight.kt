package com.hostly.sample.designsystem.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

/**
 * Points forward. `autoMirror` flips it in a right-to-left layout. The black is a placeholder:
 * the `Icon` component tints it.
 */
val Icons.ChevronRight: ImageVector by lazy(LazyThreadSafetyMode.NONE) {
  ImageVector.Builder(
    name = "ChevronRight",
    defaultWidth = 16.dp,
    defaultHeight = 16.dp,
    viewportWidth = 16f,
    viewportHeight = 16f,
    autoMirror = true,
  ).apply {
    path(
      stroke = SolidColor(Color.Black),
      strokeLineWidth = 1.92f,
      strokeLineCap = StrokeCap.Round,
      strokeLineJoin = StrokeJoin.Round,
    ) {
      moveTo(5.6f, 3.2f)
      lineTo(10.4f, 8f)
      lineTo(5.6f, 12.8f)
    }
  }.build()
}
