package com.hostly.sample.poster.mappings

import com.hostly.sample.designsystem.styles.HeaderStyle
import com.hostly.sample.designsystem.theme.Stylesheet
import com.hostly.sample.designsystem.theme.mappings.mapHeaderStyle

/**
 * Poster draws a line under the header, where the original uses a shadow.
 */
internal fun mapPosterHeaderStyle(stylesheet: Stylesheet): HeaderStyle =
  mapHeaderStyle(stylesheet).copy(
    dividerColor = stylesheet.colors.borderPrimary,
  )
