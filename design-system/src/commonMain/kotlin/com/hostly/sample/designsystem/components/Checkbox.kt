package com.hostly.sample.designsystem.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.toggleable
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.Role
import com.hostly.sample.designsystem.animation.animateColorByState
import com.hostly.sample.designsystem.indication.VisualIndicationState
import com.hostly.sample.designsystem.indication.rememberVisualIndicationState
import com.hostly.sample.designsystem.modifiers.background
import com.hostly.sample.designsystem.styles.CheckboxStyle
import com.hostly.sample.designsystem.theme.AppTheme

/**
 * A checkbox. It announces itself as a checkbox with its state, because it uses `toggleable` with
 * [Role.Checkbox]. Screens never have to remember that.
 *
 * Pass a null [onCheckedChange] when a parent, like a row, handles the toggle.
 */
@Composable
fun Checkbox(
  checked: Boolean,
  onCheckedChange: ((Boolean) -> Unit)?,
  modifier: Modifier = Modifier,
  style: CheckboxStyle = AppTheme.stylesheet.checkboxStyle,
  enabled: Boolean = true,
) {
  val interactionSource = remember {
    MutableInteractionSource()
  }
  val indicationState = rememberVisualIndicationState(
    interactionSource = interactionSource,
    isEnabled = enabled,
    isChecked = checked,
  )
  val toggle = if (onCheckedChange != null) {
    Modifier.toggleable(
      value = checked,
      interactionSource = interactionSource,
      indication = null,
      enabled = enabled,
      role = Role.Checkbox,
      onValueChange = onCheckedChange,
    )
  } else {
    Modifier
  }

  CheckboxBox(
    style = style,
    indicationState = indicationState,
    modifier = modifier.then(toggle),
  )
}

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
