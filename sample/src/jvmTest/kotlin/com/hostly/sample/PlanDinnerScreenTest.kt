package com.hostly.sample

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.runComposeUiTest
import com.hostly.sample.robots.planDinner
import com.hostly.sample.screens.PlanDinnerResult
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

/**
 * Tests read like the steps a person takes.
 */
@OptIn(ExperimentalTestApi::class)
class PlanDinnerScreenTest {
  @Test
  fun saving_a_named_dinner_without_plus_ones() = runComposeUiTest {
    var saved: PlanDinnerResult? = null
    setContent {
      SampleApp(
        onSave = { saved = it },
        onCancel = {},
      )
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
      SampleApp(
        onSave = { saved = it },
        onCancel = {},
      )
    }

    planDinner {
      enterName("A".repeat(41))
      seeNameError()
      seeSaveDisabled()
    }

    assertNull(saved)
  }

  @Test
  fun changing_theme_keeps_what_you_typed() = runComposeUiTest {
    setContent {
      SampleApp(
        onSave = {},
        onCancel = {},
      )
    }

    planDinner {
      enterName("Taco night")
      val wasDark = isDark()
      toggleDarkTheme()
      seeDarkTheme(!wasDark)
      seeName("Taco night")
    }
  }

  @Test
  fun the_new_design_system_keeps_the_screen_working() = runComposeUiTest {
    var saved: PlanDinnerResult? = null
    setContent {
      SampleApp(
        onSave = { saved = it },
        onCancel = {},
      )
    }

    planDinner {
      enterName("Taco night")
      toggleDesignSystem()
      seeName("Taco night")
      togglePlusOnes()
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
  fun closing_asks_before_it_throws_away_what_you_typed() = runComposeUiTest {
    var cancelled = false
    setContent {
      SampleApp(
        onSave = {},
        onCancel = { cancelled = true },
      )
    }

    planDinner {
      enterName("Taco night")
      tapClose()
      keepEditing()
      seeName("Taco night")
    }
    assertFalse(cancelled)

    planDinner {
      chooseFromMenu("Discard dinner")
      confirmDiscard()
    }
    assertTrue(cancelled)
  }

  @Test
  fun closing_an_empty_dinner_does_not_ask() = runComposeUiTest {
    var cancelled = false
    setContent {
      SampleApp(
        onSave = {},
        onCancel = { cancelled = true },
      )
    }

    planDinner {
      tapClose()
    }
    assertTrue(cancelled)
  }

  @Test
  fun the_menu_clears_the_name() = runComposeUiTest {
    setContent {
      SampleApp(
        onSave = {},
        onCancel = {},
      )
    }

    planDinner {
      enterName("Taco night")
      seeSaveEnabled()
      chooseFromMenu("Clear name")
      seeSaveDisabled()
    }
  }
}
