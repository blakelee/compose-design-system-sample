package com.hostly.sample.designsystem.core

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import com.hostly.sample.designsystem.core.States.Checked
import com.hostly.sample.designsystem.core.States.Disabled
import com.hostly.sample.designsystem.core.States.Error
import com.hostly.sample.designsystem.core.States.Focused
import com.hostly.sample.designsystem.core.States.Hovered
import com.hostly.sample.designsystem.core.States.Pressed
import com.hostly.sample.designsystem.core.States.Selected

/**
 * The color a component uses in each state it can be in.
 *
 * Inside, it is an ordered list of rules. Each rule names the states it needs (and, rarely, the
 * states it forbids). [colorFor] walks the list from the top and returns the first rule that
 * matches, so the order is the real design decision. Extra states never stop a match: a rule that
 * needs only [Pressed] still matches when the component is pressed, hovered and focused.
 *
 * A style only lists the states it cares about. A state you leave out adds no rule, so it can
 * never hide one you set: `StateColors(normal, checked = blue)` stays blue while it's hovered.
 * [normal] is what's left when nothing matches.
 */
@Immutable
class StateColors private constructor(
  private val rules: List<Rule>,
  val normal: Color,
) {
  constructor(
    normal: Color,
    disabled: Color? = null,
    pressed: Color? = null,
    focused: Color? = null,
    hovered: Color? = null,
    selected: Color? = null,
    checked: Color? = null,
    error: Color? = null,
    pressedChecked: Color? = null,
    disabledChecked: Color? = null,
    hoveredChecked: Color? = null,
    errorPressed: Color? = null,
    errorFocused: Color? = null,
  ) : this(
    rules = buildList {
      fun rule(
        color: Color?,
        vararg states: Int,
      ) {
        if (color != null) {
          add(Rule(color, require = States.mask(*states)))
        }
      }

      // Most specific first. Selected sits above hovered, so a pointer never hides a selection.
      // Error + pressed sits above pressed, so a field keeps its error color while you tap it.
      rule(hoveredChecked, Hovered, Checked)
      rule(disabledChecked, Disabled, Checked)
      rule(disabled, Disabled)
      rule(pressedChecked, Pressed, Checked)
      rule(checked, Checked)
      rule(errorPressed, Error, Pressed)
      rule(pressed, Pressed)
      rule(errorFocused, Error, Focused)
      rule(selected, Selected)
      rule(hovered, Hovered)
      rule(focused, Focused)
      rule(error, Error)
    },
    normal = normal,
  )

  /**
   * The color for a state mask built from [States], such as `States.mask(Pressed, Hovered)`.
   */
  fun colorFor(stateMask: Int): Color {
    val rule = rules.firstOrNull { rule ->
      rule.matches(stateMask)
    }
    return rule?.color ?: normal
  }

  fun colorFor(vararg states: Int): Color = colorFor(States.mask(*states))

  /**
   * Adds a rule above all others. Use [forbid] for a color that should apply only when a state is
   * not true, such as "hovered, but not while disabled".
   */
  fun withRule(
    color: Color,
    require: Int,
    forbid: Int = 0,
  ): StateColors = StateColors(
    rules = listOf(Rule(color, require, forbid)) + rules,
    normal = normal,
  )

  @Immutable
  private data class Rule(
    val color: Color,
    val require: Int,
    val forbid: Int = 0,
  ) {
    fun matches(stateMask: Int): Boolean {
      val hasRequired = stateMask and require == require
      val hasForbidden = stateMask and forbid != 0
      return hasRequired && !hasForbidden
    }
  }

  override fun equals(other: Any?): Boolean {
    if (other !is StateColors) {
      return false
    }
    return normal == other.normal && rules == other.rules
  }

  override fun hashCode(): Int = 31 * normal.hashCode() + rules.hashCode()

  companion object {
    /** No color in any state. See [com.hostly.sample.designsystem.animation.colorTransition]. */
    val None = StateColors(Color.Unspecified)
  }
}
