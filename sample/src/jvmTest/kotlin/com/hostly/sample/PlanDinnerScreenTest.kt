package com.hostly.sample

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.runComposeUiTest
import com.hostly.sample.designsystem.theme.AppTheme
import com.hostly.sample.robots.planDinner
import com.hostly.sample.screens.PlanDinnerResult
import com.hostly.sample.screens.PlanDinnerScreen
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

/**
 * Tests read like the steps a person takes.
 */
@OptIn(ExperimentalTestApi::class)
class PlanDinnerScreenTest {
  @Test
  fun saving_a_named_dinner_without_plus_ones() = runComposeUiTest {
    var saved: PlanDinnerResult? = null
    setContent {
      AppTheme {
        PlanDinnerScreen(
          onSave = { saved = it },
          onCancel = {},
        )
      }
    }

    planDinner {
      seeSaveDisabled()
      enterName("Taco night")
      seeSaveEnabled()
      seePlusOnesAllowed(true)
      togglePlusOnes()
      seePlusOnesAllowed(false)
      tapSave()
    }

    assertEquals(
      expected = PlanDinnerResult(
        name = "Taco night",
        allowPlusOnes = false,
      ),
      actual = saved,
    )
  }

  @Test
  fun a_name_that_is_too_long_cannot_be_saved() = runComposeUiTest {
    var saved: PlanDinnerResult? = null
    setContent {
      AppTheme {
        PlanDinnerScreen(
          onSave = { saved = it },
          onCancel = {},
        )
      }
    }

    planDinner {
      enterName("A".repeat(41))
      seeNameError()
      seeSaveDisabled()
    }

    assertNull(saved)
  }
}
