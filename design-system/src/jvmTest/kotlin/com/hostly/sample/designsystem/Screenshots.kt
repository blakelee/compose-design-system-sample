package com.hostly.sample.designsystem

import androidx.compose.ui.graphics.toAwtImage
import androidx.compose.ui.test.ComposeUiTest
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.captureToImage
import androidx.compose.ui.test.onNodeWithTag
import java.awt.image.BufferedImage
import java.io.File
import javax.imageio.ImageIO
import kotlin.math.abs
import kotlin.test.fail

const val ScreenshotTag = "screenshot"

private val GoldenDirectory = File("src/jvmTest/screenshots")

/**
 * Captures the node with this [tag] and compares it with `src/jvmTest/screenshots/<name>.png`.
 *
 * Run `./gradlew :design-system:jvmTest -Precord` to write new goldens. Font rendering differs a
 * little between operating systems, so record goldens on the machine that checks them.
 */
@OptIn(ExperimentalTestApi::class)
fun ComposeUiTest.assertScreenshot(
  name: String,
  tag: String = ScreenshotTag,
) {
  waitForIdle()
  val actual = onNodeWithTag(tag).captureToImage().toAwtImage()
  val golden = File(GoldenDirectory, "$name.png")
  val record = System.getProperty("record") == "true"

  if (!golden.exists() && System.getenv("CI") != null) {
    fail("$name has no golden. Record it on your machine and commit it.")
  }
  if (record || !golden.exists()) {
    GoldenDirectory.mkdirs()
    ImageIO.write(actual, "png", golden)
    println("Recorded ${golden.path}")
    return
  }

  val expected = ImageIO.read(golden)
  val difference = differentPixelShare(expected, actual)
  if (difference > MaxDifferentPixelShare) {
    val failure = File("build/screenshot-failures/$name.png")
    failure.parentFile.mkdirs()
    ImageIO.write(actual, "png", failure)
    fail(
      "$name differs from its golden in ${"%.2f".format(difference * 100)}% of pixels. " +
        "The new image is at ${failure.path}.",
    )
  }
}

private fun differentPixelShare(
  expected: BufferedImage,
  actual: BufferedImage,
): Double {
  if (expected.width != actual.width || expected.height != actual.height) {
    return 1.0
  }
  var different = 0
  for (y in 0 until expected.height) {
    for (x in 0 until expected.width) {
      if (!similar(expected.getRGB(x, y), actual.getRGB(x, y))) {
        different++
      }
    }
  }
  return different.toDouble() / (expected.width * expected.height)
}

private fun similar(
  first: Int,
  second: Int,
): Boolean = (0 until 4).all { channel ->
  val shift = channel * 8
  val a = first shr shift and 0xFF
  val b = second shr shift and 0xFF
  abs(a - b) <= ChannelTolerance
}

private const val ChannelTolerance = 8
private const val MaxDifferentPixelShare = 0.001
