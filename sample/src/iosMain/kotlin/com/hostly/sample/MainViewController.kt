package com.hostly.sample

import androidx.compose.ui.window.ComposeUIViewController
import platform.UIKit.UIViewController

/**
 * Host this from a SwiftUI or UIKit app to run the same screen on iOS.
 */
@Suppress("FunctionName", "unused")
fun MainViewController(): UIViewController = ComposeUIViewController {
  SampleApp(
    onSave = {},
    onCancel = {},
  )
}
