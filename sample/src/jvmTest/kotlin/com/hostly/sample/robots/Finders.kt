package com.hostly.sample.robots

import androidx.compose.ui.test.SemanticsNodeInteraction
import androidx.compose.ui.test.SemanticsNodeInteractionsProvider
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.hasContentDescription
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.hasText
import com.hostly.sample.designsystem.components.TestTags

/*
 * Small finders shared by every robot. They lean on the design system: buttons are clickable and
 * have text, text fields tag themselves. None of them know a screen's layout.
 */

fun SemanticsNodeInteractionsProvider.onButton(
  text: String? = null,
  contentDescription: String? = null,
): SemanticsNodeInteraction {
  var matcher = hasClickAction()
  if (text != null) {
    matcher = matcher and hasText(text, ignoreCase = true)
  }
  if (contentDescription != null) {
    matcher = matcher and hasContentDescription(contentDescription)
  }
  return onNode(matcher, useUnmergedTree = false)
}

fun SemanticsNodeInteractionsProvider.onTextField(
  testTag: String = TestTags.TextField,
): SemanticsNodeInteraction = onNode(hasTestTag(testTag))
