package com.hostly.sample.poster

import com.hostly.sample.designsystem.theme.Stylesheet
import com.hostly.sample.designsystem.theme.StylesheetMappings
import com.hostly.sample.poster.mappings.mapPosterButtonStyle
import com.hostly.sample.poster.mappings.mapPosterCheckboxStyle
import com.hostly.sample.poster.mappings.mapPosterHeaderStyle
import com.hostly.sample.poster.mappings.mapPosterRowStyle
import com.hostly.sample.poster.mappings.mapPosterSwitchStyle

/**
 * Poster, a made-up second design system. It lives in the app, not in the design system module,
 * and no component or screen knows about it.
 *
 * Labels, text fields, menus and dialogs aren't in the list: new tokens are all they needed.
 */
internal fun posterStylesheet(isDark: Boolean): Stylesheet = Stylesheet(
  colors = if (isDark) PosterDarkColors else PosterLightColors,
  dimensions = PosterDimensions,
  typography = PosterTypography,
  mappings = StylesheetMappings(
    button = ::mapPosterButtonStyle,
    checkbox = ::mapPosterCheckboxStyle,
    row = ::mapPosterRowStyle,
    switch = ::mapPosterSwitchStyle,
    header = ::mapPosterHeaderStyle,
  ),
)
