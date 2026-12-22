package com.hostly.sample.designsystem

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.toPixelMap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.ComposeUiTest
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.captureToImage
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.runComposeUiTest
import androidx.compose.ui.unit.dp
import com.hostly.sample.designsystem.animation.animateColor
import com.hostly.sample.designsystem.components.Label
import com.hostly.sample.designsystem.theme.AppTheme
import com.hostly.sample.designsystem.tokens.ColorTokens
import com.hostly.sample.designsystem.tokens.DarkColors
import com.hostly.sample.designsystem.tokens.LightColors
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/**
 * Changing theme fades every color instead of snapping.
 */
@OptIn(ExperimentalTestApi::class)
class ThemeChangeTest {
  @Test
  fun `the background and text fade from light to dark`() = runComposeUiTest {
    val light = LightColors()
    val dark = DarkColors()
    var colors by mutableStateOf<ColorTokens>(light)
    setContent {
      AppTheme(colors = colors) {
        val background = animateColor(AppTheme.stylesheet.colors.surfaceBackground)
        Box(
          modifier = Modifier
            .size(100.dp)
            .testTag(ScreenTag)
            .drawBehind {
              drawRect(background.value)
            },
        ) {
          Label(text = "███")
        }
      }
    }
    assertEquals(light.surfaceBackground, background())
    assertEquals(light.textPrimary, text())

    mainClock.autoAdvance = false
    colors = dark
    mainClock.advanceTimeByFrame()
    mainClock.advanceTimeBy(64)

    val halfway = dark.surfaceBackground.luminance()..light.surfaceBackground.luminance()
    assertTrue(background().luminance() in halfway)
    assertTrue(background() != light.surfaceBackground && background() != dark.surfaceBackground)
    assertTrue(text() != light.textPrimary && text() != dark.textPrimary)

    mainClock.advanceTimeBy(300)
    assertEquals(dark.surfaceBackground, background())
    assertEquals(dark.textPrimary, text())
  }

  private fun ComposeUiTest.background(): Color = pixel(x = 90, y = 90)

  private fun ComposeUiTest.text(): Color = pixel(x = 12, y = 12)

  private fun ComposeUiTest.pixel(
    x: Int,
    y: Int,
  ): Color = onNodeWithTag(ScreenTag).captureToImage().toPixelMap()[x, y]

  private companion object {
    const val ScreenTag = "screen"
  }
}
