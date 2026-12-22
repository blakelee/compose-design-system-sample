package com.hostly.sample.designsystem

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.toPixelMap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.ComposeUiTest
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.captureToImage
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.runComposeUiTest
import androidx.compose.ui.unit.dp
import com.hostly.sample.designsystem.components.Checkbox
import com.hostly.sample.designsystem.theme.AppTheme
import kotlin.test.Test
import kotlin.test.assertEquals

/**
 * An empty box is a border and a checked one is a fill. They have to cover the same area, or the
 * box jumps when you check it.
 */
@OptIn(ExperimentalTestApi::class)
class CheckboxSizeTest {
  @Test
  fun `checked and unchecked boxes are the same size`() = runComposeUiTest {
    setContent {
      AppTheme {
        Column {
          listOf(false, true).forEach { checked ->
            Box(
              modifier = Modifier
                .testTag("$checked")
                .padding(4.dp),
            ) {
              Checkbox(
                checked = checked,
                onCheckedChange = {},
              )
            }
          }
        }
      }
    }

    val expected = 4..23
    assertEquals(expected, drawnColumns("false"))
    assertEquals(expected, drawnColumns("true"))
  }

  /** The first and last columns with anything drawn in them, along the middle row. */
  private fun ComposeUiTest.drawnColumns(tag: String): IntRange {
    val pixels = onNodeWithTag(tag).captureToImage().toPixelMap()
    val middle = pixels.height / 2
    val edge = pixels[0, middle]
    val drawn = (0 until pixels.width).filter { x ->
      pixels[x, middle] != edge
    }
    return drawn.first()..drawn.last()
  }
}
