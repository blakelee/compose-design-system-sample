package com.hostly.sample.designsystem.core

/**
 * Each state is one bit, so everything a component is doing right now fits in one [Int].
 */
object States {
  const val Enabled = 1 shl 0
  const val Disabled = 1 shl 1
  const val Pressed = 1 shl 2
  const val Focused = 1 shl 3
  const val Hovered = 1 shl 4
  const val Checked = 1 shl 5
  const val Selected = 1 shl 6
  const val Error = 1 shl 7

  fun mask(vararg states: Int): Int = states.fold(0) { mask, state ->
    mask or state
  }
}
