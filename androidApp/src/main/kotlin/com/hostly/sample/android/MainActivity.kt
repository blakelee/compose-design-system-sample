package com.hostly.sample.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.ui.Modifier
import com.hostly.sample.designsystem.theme.AppTheme
import com.hostly.sample.screens.PlanDinnerScreen

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      AppTheme {
        PlanDinnerScreen(
          onSave = {},
          onCancel = ::finish,
          modifier = Modifier.safeDrawingPadding(),
        )
      }
    }
  }
}
