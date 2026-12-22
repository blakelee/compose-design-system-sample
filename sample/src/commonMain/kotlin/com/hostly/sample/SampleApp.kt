package com.hostly.sample

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.hostly.sample.designsystem.theme.AppTheme
import com.hostly.sample.designsystem.tokens.DarkColors
import com.hostly.sample.designsystem.tokens.LightColors
import com.hostly.sample.screens.PlanDinnerResult
import com.hostly.sample.screens.PlanDinnerScreen

/**
 * The whole demo. It starts in the device's theme, and changing theme is only a matter of handing
 * [AppTheme] different tokens.
 */
@Composable
fun SampleApp(
  onSave: (PlanDinnerResult) -> Unit,
  onCancel: () -> Unit,
  onThemeChange: (isDark: Boolean) -> Unit = {},
) {
  val systemIsDark = isSystemInDarkTheme()
  var isDark by rememberSaveable {
    mutableStateOf(systemIsDark)
  }
  val colors = remember(isDark) {
    if (isDark) DarkColors() else LightColors()
  }
  LaunchedEffect(isDark) {
    onThemeChange(isDark)
  }

  AppTheme(colors = colors) {
    PlanDinnerScreen(
      isDark = isDark,
      onDarkChange = { isDark = it },
      onSave = onSave,
      onCancel = onCancel,
    )
  }
}
