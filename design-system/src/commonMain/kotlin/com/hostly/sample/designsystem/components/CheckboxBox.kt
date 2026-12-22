package com.hostly.sample.designsystem.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import com.hostly.sample.designsystem.animation.animateColorByState
import com.hostly.sample.designsystem.indication.VisualIndicationState
import com.hostly.sample.designsystem.modifiers.background
import com.hostly.sample.designsystem.styles.CheckboxStyle

/**
 * The drawing alone, for parents that own the interaction (a row passes its own state).
 */
@Composable
internal fun CheckboxBox(
  style: CheckboxStyle,
  indicationState: VisualIndicationState,
  modifier: Modifier = Modifier,
) {
  val checkColor = animateColorByState(style.checkColors, indicationState)
  Box(
    modifier = modifier
      .size(style.size)
      .background(style.box, indicationState),
  ) {
    Canvas(modifier = Modifier.fillMaxSize()) {
      val color = checkColor.value
      if (color.alpha > 0f) {
        val check = Path().apply {
          moveTo(size.width * 0.25f, size.height * 0.52f)
          lineTo(size.width * 0.43f, size.height * 0.70f)
          lineTo(size.width * 0.76f, size.height * 0.32f)
        }
        drawPath(
          path = check,
          color = color,
          style = Stroke(
            width = size.width * 0.12f,
            cap = StrokeCap.Round,
            join = StrokeJoin.Round,
          ),
        )
      }
    }
  }
}
