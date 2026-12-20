package com.hostly.sample.robots

import androidx.compose.ui.test.ComposeUiTest
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.assertIsOff
import androidx.compose.ui.test.assertIsOn
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput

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

  fun tapSave() {
    test.onButton("Save").performClick()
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
