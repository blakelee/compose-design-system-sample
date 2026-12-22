package com.hostly.sample.designsystem.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import com.hostly.sample.designsystem.tokens.ColorTokens
import com.hostly.sample.designsystem.tokens.DefaultDimensions
import com.hostly.sample.designsystem.tokens.DimensionTokens
import com.hostly.sample.designsystem.tokens.LightColors
import com.hostly.sample.designsystem.tokens.Typography
import kotlin.reflect.KClass

private val LocalStylesheet = staticCompositionLocalOf<Stylesheet> {
  error("No stylesheet here. Wrap your UI in AppTheme { }.")
}

@PublishedApi
internal val LocalCustomStylesheets = staticCompositionLocalOf<Map<KClass<*>, CustomStylesheet>> {
  emptyMap()
}

/**
 * Provides one [Stylesheet] instead of a handful of CompositionLocals. It is a static local that
 * only changes with the theme, so reading it costs nothing on recomposition.
 */
object AppTheme {
  @Composable
  operator fun invoke(
    colors: ColorTokens = remember { LightColors() },
    dimensions: DimensionTokens = DefaultDimensions,
    typography: Typography = Typography.Default,
    content: @Composable () -> Unit,
  ) {
    val stylesheet = remember(colors, dimensions, typography) {
      Stylesheet(
        colors = colors,
        dimensions = dimensions,
        typography = typography,
      )
    }
    AppTheme(
      stylesheet = stylesheet,
      content = content,
    )
  }

  /**
   * Themes [content] with a [stylesheet] you built, such as one for a whole new design system. It
   * can wrap the app, or a single screen inside another theme.
   */
  @Composable
  operator fun invoke(
    stylesheet: Stylesheet,
    content: @Composable () -> Unit,
  ) {
    CompositionLocalProvider(
      LocalStylesheet provides stylesheet,
      LocalCustomStylesheets provides emptyMap(),
      content = content,
    )
  }

  val stylesheet: Stylesheet
    @Composable
    @ReadOnlyComposable
    get() = LocalStylesheet.current

  /**
   * Provides a feature's own stylesheet to everything inside [content]. It is built once per
   * theme from the main stylesheet.
   */
  @Composable
  inline fun <reified T : CustomStylesheet> withStylesheet(
    noinline factory: (Stylesheet) -> T,
    noinline content: @Composable () -> Unit,
  ) {
    ProvideCustomStylesheet(
      type = T::class,
      factory = factory,
      content = content,
    )
  }

  /**
   * Reads a feature stylesheet provided by [withStylesheet] above this composable.
   */
  @Composable
  @ReadOnlyComposable
  inline fun <reified T : CustomStylesheet> stylesheet(): T {
    val provided = LocalCustomStylesheets.current[T::class]
      ?: error(
        "No ${T::class.simpleName} here. Wrap the call site in " +
          "AppTheme.withStylesheet(::${T::class.simpleName}).",
      )
    return provided as T
  }

  @PublishedApi
  @Composable
  internal fun <T : CustomStylesheet> ProvideCustomStylesheet(
    type: KClass<T>,
    factory: (Stylesheet) -> T,
    content: @Composable () -> Unit,
  ) {
    val stylesheet = stylesheet
    val parent = LocalCustomStylesheets.current
    val custom = remember(stylesheet, factory) {
      factory(stylesheet)
    }
    CompositionLocalProvider(
      LocalCustomStylesheets provides parent + (type to custom),
      content = content,
    )
  }
}
