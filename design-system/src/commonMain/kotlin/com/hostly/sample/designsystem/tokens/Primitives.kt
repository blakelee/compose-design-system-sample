package com.hostly.sample.designsystem.tokens

import androidx.compose.ui.graphics.Color

/**
 * Primitives are raw values with no meaning attached. Screens never read these.
 *
 * Every ramp has the same 11 steps, 50 (lightest) to 950 (darkest), with 500 as the color itself.
 * Because the steps line up, tokens can use one rule for every color: base 500, hover 600,
 * pressed 700, disabled 100.
 */
object Primitives {
  val Blue50 = Color(0xFFF3F8FF)
  val Blue100 = Color(0xFFC8DBFF)
  val Blue200 = Color(0xFF9EBCFF)
  val Blue300 = Color(0xFF749CFF)
  val Blue400 = Color(0xFF4E7AFF)
  val Blue500 = Color(0xFF3259E8)
  val Blue600 = Color(0xFF213FC0)
  val Blue700 = Color(0xFF152C8C)
  val Blue800 = Color(0xFF0D1D57)
  val Blue900 = Color(0xFF050C2A)
  val Blue950 = Color(0xFF000208)

  val Gray50 = Color(0xFFF7F8FA)
  val Gray100 = Color(0xFFEDEFF3)
  val Gray200 = Color(0xFFD9DDE4)
  val Gray300 = Color(0xFFB8BFCA)
  val Gray400 = Color(0xFF8F98A6)
  val Gray500 = Color(0xFF6B7482)
  val Gray600 = Color(0xFF525A66)
  val Gray700 = Color(0xFF3D434C)
  val Gray800 = Color(0xFF282C33)
  val Gray900 = Color(0xFF181B1F)
  val Gray950 = Color(0xFF0E1217)

  val Red50 = Color(0xFFFFF4F3)
  val Red100 = Color(0xFFFFDCD8)
  val Red200 = Color(0xFFFFB8B0)
  val Red300 = Color(0xFFFF9188)
  val Red400 = Color(0xFFF76455)
  val Red500 = Color(0xFFE5382B)
  val Red600 = Color(0xFFC0261B)
  val Red700 = Color(0xFF951C13)
  val Red800 = Color(0xFF66130D)
  val Red900 = Color(0xFF360906)
  val Red950 = Color(0xFF140202)

  val White = Color(0xFFFFFFFF)
}
