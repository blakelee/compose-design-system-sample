package com.hostly.sample.designsystem.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

/** Three dots. Each is a tiny line, and the round cap makes it a circle. */
val Icons.More: ImageVector by lazy(LazyThreadSafetyMode.NONE) {
  ImageVector.Builder(
    name = "More",
    defaultWidth = 20.dp,
    defaultHeight = 20.dp,
    viewportWidth = 20f,
    viewportHeight = 20f,
  ).apply {
    path(
      stroke = SolidColor(Color.Black),
      strokeLineWidth = 3f,
      strokeLineCap = StrokeCap.Round,
      strokeLineJoin = StrokeJoin.Round,
    ) {
      moveTo(10f, 4f)
      lineTo(10f, 4.01f)
      moveTo(10f, 10f)
      lineTo(10f, 10.01f)
      moveTo(10f, 16f)
      lineTo(10f, 16.01f)
    }
  }.build()
}
