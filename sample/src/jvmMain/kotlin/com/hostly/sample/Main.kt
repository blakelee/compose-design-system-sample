package com.hostly.sample

import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import com.hostly.sample.designsystem.theme.AppTheme
import com.hostly.sample.screens.PlanDinnerScreen

fun main() = application {
  Window(
    onCloseRequest = ::exitApplication,
    title = "Design system sample",
    state = rememberWindowState(
      width = 440.dp,
      height = 720.dp,
    ),
  ) {
    AppTheme {
      PlanDinnerScreen(
        onSave = { result ->
          println("Saved $result")
        },
        onCancel = ::exitApplication,
      )
    }
  }
}
