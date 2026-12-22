package com.hostly.sample.robots

import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.state.ToggleableState
import androidx.compose.ui.test.ComposeUiTest
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.assertIsOff
import androidx.compose.ui.test.assertIsOn
import androidx.compose.ui.test.assertTextContains
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import kotlin.test.assertEquals

/**
 * Drives the plan-a-dinner screen. It exposes what a person does, not how nodes are found, so a
 * redesign of the screen changes this file and none of the tests.
 */
@OptIn(ExperimentalTestApi::class)
class PlanDinnerRobot(
  private val test: ComposeUiTest,
) {
  fun enterName(name: String) {
    test.onTextField()
      .performClick()
      .performTextInput(name)
  }

  fun togglePlusOnes() {
    test.onNodeWithText("Allow plus-ones").performClick()
  }

  fun toggleDarkTheme() {
    test.onNodeWithText("Dark theme").performClick()
  }

  fun toggleDesignSystem() {
    test.onNodeWithText("New design system").performClick()
  }

  fun isDark(): Boolean {
    val state = test.onNodeWithText("Dark theme")
      .fetchSemanticsNode()
      .config[SemanticsProperties.ToggleableState]
    return state == ToggleableState.On
  }

  fun seeDarkTheme(dark: Boolean) {
    val row = test.onNodeWithText("Dark theme")
    if (dark) {
      row.assertIsOn()
    } else {
      row.assertIsOff()
    }
  }

  fun seeName(name: String) {
    test.onTextField().assertTextContains(name)
  }

  fun seeEmptyName() {
    val name = test.onTextField()
      .fetchSemanticsNode()
      .config[SemanticsProperties.EditableText]
    assertEquals(
      expected = "",
      actual = name.text,
    )
  }

  fun tapSave() {
    test.onButton("Save").performClick()
  }

  fun tapClose() {
    test.onButton(contentDescription = "Close").performClick()
  }

  fun chooseFromMenu(item: String) {
    test.onButton(contentDescription = "More options").performClick()
    test.onButton(item).performClick()
  }

  fun confirmDiscard() {
    test.onButton("Discard").performClick()
  }

  fun keepEditing() {
    test.onButton("Keep editing").performClick()
  }

  fun seeSaveDisabled() {
    test.onButton("Save").assertIsNotEnabled()
  }

  fun seeSaveEnabled() {
    test.onButton("Save").assertIsEnabled()
  }

  fun seePlusOnesAllowed(allowed: Boolean) {
    val row = test.onNodeWithText("Allow plus-ones")
    if (allowed) {
      row.assertIsOn()
    } else {
      row.assertIsOff()
    }
  }

  fun seeNameError() {
    test.onNodeWithText("Keep it under", substring = true).assertExists()
  }
}

@OptIn(ExperimentalTestApi::class)
fun ComposeUiTest.planDinner(block: PlanDinnerRobot.() -> Unit) {
  PlanDinnerRobot(this).apply(block)
}
