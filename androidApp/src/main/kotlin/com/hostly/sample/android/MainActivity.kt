package com.hostly.sample.android

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.hostly.sample.SampleApp

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      SampleApp(
        onSave = {},
        onCancel = ::finish,
        onThemeChange = ::updateSystemBars,
      )
    }
  }

  /**
   * Keeps the status bar icons readable when the theme changes inside the app.
   */
  private fun updateSystemBars(isDark: Boolean) {
    val style = SystemBarStyle.auto(
      lightScrim = Color.TRANSPARENT,
      darkScrim = Color.TRANSPARENT,
      detectDarkMode = {
        isDark
      },
    )
    enableEdgeToEdge(
      statusBarStyle = style,
      navigationBarStyle = style,
    )
  }
}
