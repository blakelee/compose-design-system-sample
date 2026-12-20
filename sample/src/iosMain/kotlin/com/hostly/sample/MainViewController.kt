package com.hostly.sample

import androidx.compose.ui.window.ComposeUIViewController
import com.hostly.sample.designsystem.theme.AppTheme
import com.hostly.sample.screens.PlanDinnerScreen
import platform.UIKit.UIViewController

/**
 * Host this from a SwiftUI or UIKit app to run the same screen on iOS.
 */
@Suppress("FunctionName", "unused")
fun MainViewController(): UIViewController = ComposeUIViewController {
  AppTheme {
    PlanDinnerScreen(
      onSave = {},
      onCancel = {},
    )
  }
}
