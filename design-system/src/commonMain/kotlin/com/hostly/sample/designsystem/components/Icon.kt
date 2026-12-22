package com.hostly.sample.designsystem.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import com.hostly.sample.designsystem.animation.animateColorByState
import com.hostly.sample.designsystem.core.StateColors
import com.hostly.sample.designsystem.indication.VisualIndicationState

/**
 * An icon at its own size, tinted for the current state.
 *
 * Pass a null [contentDescription] when the icon is decoration, like the chevron on a row that
 * already says where it goes.
 */
@Composable
fun Icon(
  imageVector: ImageVector,
  contentDescription: String?,
  tints: StateColors,
  indicationState: VisualIndicationState,
  modifier: Modifier = Modifier,
) {
  val painter = rememberVectorPainter(imageVector)
  val tint = animateColorByState(tints, indicationState)
  val semantics = if (contentDescription != null) {
    Modifier.semantics {
      this.role = Role.Image
      this.contentDescription = contentDescription
    }
  } else {
    Modifier
  }
  Box(
    modifier = modifier
      .size(imageVector.defaultWidth, imageVector.defaultHeight)
      .drawBehind {
        with(painter) {
          draw(
            size = size,
            colorFilter = ColorFilter.tint(tint.value),
          )
        }
      }
      .then(semantics),
  )
}
