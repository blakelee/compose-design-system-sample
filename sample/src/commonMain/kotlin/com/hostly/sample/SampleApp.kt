package com.hostly.sample

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.hostly.sample.designsystem.theme.AppTheme
import com.hostly.sample.designsystem.theme.Stylesheet
import com.hostly.sample.designsystem.tokens.DarkColors
import com.hostly.sample.designsystem.tokens.DefaultDimensions
import com.hostly.sample.designsystem.tokens.LightColors
import com.hostly.sample.designsystem.tokens.Typography
import com.hostly.sample.poster.posterStylesheet
import com.hostly.sample.screens.PlanDinnerResult
import com.hostly.sample.screens.PlanDinnerScreen

/**
 * The whole demo. It starts in the device's theme. Changing theme, or the entire design system, is
 * only a matter of handing [AppTheme] a different stylesheet.
 */
@Composable
fun SampleApp(
  onSave: (PlanDinnerResult) -> Unit,
  onThemeChange: (isDark: Boolean) -> Unit = {},
) {
  val systemIsDark = isSystemInDarkTheme()
  var isDark by rememberSaveable {
    mutableStateOf(systemIsDark)
  }
  var usePoster by rememberSaveable {
    mutableStateOf(false)
  }
  var draft by rememberSaveable {
    mutableIntStateOf(0)
  }
  val stylesheet = remember(isDark, usePoster) {
    if (usePoster) posterStylesheet(isDark) else originalStylesheet(isDark)
  }
  LaunchedEffect(isDark) {
    onThemeChange(isDark)
  }

  AppTheme(stylesheet = stylesheet) {
    // There's no screen to go back to, so cancelling starts a new, empty dinner.
    key(draft) {
      PlanDinnerScreen(
        isDark = isDark,
        onDarkChange = { isDark = it },
        usePoster = usePoster,
        onPosterChange = { usePoster = it },
        onSave = onSave,
        onCancel = { draft++ },
      )
    }
  }
}

private fun originalStylesheet(isDark: Boolean): Stylesheet = Stylesheet(
  colors = if (isDark) DarkColors() else LightColors(),
  dimensions = DefaultDimensions,
  typography = Typography.Default,
)
