# Compose design system sample

[![CI](https://github.com/blakelee/compose-design-system-sample/actions/workflows/ci.yml/badge.svg)](https://github.com/blakelee/compose-design-system-sample/actions/workflows/ci.yml)

A small Compose Multiplatform project that shows how [Hostly](https://hostly.so) builds its design system: screens describe a decision, and the system supplies the values.

```kotlin
Button(
  text = "Save",
  onClick = onSave,
  style = stylesheet.buttonStyle(ButtonType.Accent),
)
```

No colors, no padding, no pressed state at the call site. The button gets hover, focus, press, disabled and the animation between them from its style.

This is a reference project, not a library. It is a cut-down version of the ideas behind Hostly's real system, small enough to read in one sitting. Copy what's useful.

## What's in it

| Idea | Where to look |
| --- | --- |
| Primitives, tokens and a 50 to 950 color ramp | [`tokens/`](design-system/src/commonMain/kotlin/com/hostly/sample/designsystem/tokens) |
| One `Stylesheet`, built lazily with `LazyMap` | [`theme/Stylesheet.kt`](design-system/src/commonMain/kotlin/com/hostly/sample/designsystem/theme/Stylesheet.kt) |
| Mappings: where product decisions live | [`theme/mappings/`](design-system/src/commonMain/kotlin/com/hostly/sample/designsystem/theme/mappings) |
| `StateColors`: ordered rules over bit-flag states | [`core/StateColors.kt`](design-system/src/commonMain/kotlin/com/hostly/sample/designsystem/core/StateColors.kt) |
| `VisualIndicationState`: interactions plus enabled, checked, error | [`indication/`](design-system/src/commonMain/kotlin/com/hostly/sample/designsystem/indication/VisualIndicationState.kt) |
| `RectangleStyle` and `BackgroundStyle`: fill, border and focus ring | [`styles/`](design-system/src/commonMain/kotlin/com/hostly/sample/designsystem/styles) |
| One draw node for fill and border | [`modifiers/`](design-system/src/commonMain/kotlin/com/hostly/sample/designsystem/modifiers) |
| `animateColorByState`: colors fade on a state or theme change, without a grey flash | [`animation/`](design-system/src/commonMain/kotlin/com/hostly/sample/designsystem/animation) |
| A dark theme that is only new token values | [`tokens/DarkColors.kt`](design-system/src/commonMain/kotlin/com/hostly/sample/designsystem/tokens/DarkColors.kt) |
| Components on `BasicText` and `BasicTextField`, no Material | [`components/`](design-system/src/commonMain/kotlin/com/hostly/sample/designsystem/components) |
| A header that knows what kind of screen it's on, and a container that handles scrolling and system bars | [`Header.kt`](design-system/src/commonMain/kotlin/com/hostly/sample/designsystem/components/Header.kt), [`HeaderContainer.kt`](design-system/src/commonMain/kotlin/com/hostly/sample/designsystem/components/HeaderContainer.kt) |
| A menu and a dialog that say what an action is, and let the style decide how it looks | [`Menu.kt`](design-system/src/commonMain/kotlin/com/hostly/sample/designsystem/components/Menu.kt), [`Dialog.kt`](design-system/src/commonMain/kotlin/com/hostly/sample/designsystem/components/Dialog.kt) |
| Row accessories as a sealed menu | [`components/RowItem.kt`](design-system/src/commonMain/kotlin/com/hostly/sample/designsystem/components/RowItem.kt) |
| A feature's own stylesheet, built from the main one | [`BadgeStylesheet.kt`](sample/src/commonMain/kotlin/com/hostly/sample/screens/BadgeStylesheet.kt) |
| A screen that only names decisions | [`PlanDinnerScreen.kt`](sample/src/commonMain/kotlin/com/hostly/sample/screens/PlanDinnerScreen.kt) |
| Swappable mappings, for moving to a new design system | [`theme/StylesheetMappings.kt`](design-system/src/commonMain/kotlin/com/hostly/sample/designsystem/theme/StylesheetMappings.kt) |
| A second design system, built outside the module | [`poster/`](sample/src/commonMain/kotlin/com/hostly/sample/poster) |

Nothing in `design-system` imports Material.

## Moving to a new design system

![The same screen in the original system, then in Poster, light and dark](images/design-systems.png)

This is one screen, drawn by the same components, in two design systems. Turn on **New design system** in the demo to switch while it's running.

The second system is called Poster. It lives in the app and only uses what `design-system` makes public. To move an app to it:

1. **Fill in the tokens.** New colors, sizes and fonts go into the same `ColorTokens`, `DimensionTokens` and `Typography`. In Poster, that alone restyles the labels, text fields, menus and dialogs.
2. **Replace the mappings that tokens can't express.** Poster's buttons are outlined boxes instead of pills, so it needs its own button mapping. Do these one component at a time, because anything you leave out keeps its current mapping:

   ```kotlin
   Stylesheet(
     colors = PosterLightColors,
     dimensions = PosterDimensions,
     typography = PosterTypography,
     mappings = StylesheetMappings(
       button = ::mapPosterButtonStyle,
     ),
   )
   ```

3. **Roll it out where you like.** `AppTheme(stylesheet = posterStylesheet(isDark))` can wrap the whole app, sit behind a feature flag, or wrap one screen inside the old theme.
4. **Delete the old tokens and mappings** once nothing uses them.

![The menu and dialog in both systems](images/overlays.png)

Screens don't change, because they only ever named decisions like `ButtonType.Accent`. A feature's own stylesheet follows too: the "3 going" badge changes with the checkbox it borrows from.

It has a limit. A stylesheet changes how a component looks, not how it's laid out or what it does. If the new system moves a label or adds an icon, that component needs a code change.

## Three rules the code follows

1. **Screens only touch tokens and styles.** If a screen reaches for `Primitives.Blue500`, something is missing from the system.
2. **Never pass the stylesheet in.** Read it where you need it with `AppTheme.stylesheet`, or `AppTheme.stylesheet<BadgeStylesheet>()` for a feature sheet. Pass styles, never the sheet.
3. **"No color" is `Color.Unspecified`, never `Color.Transparent`.** Transparent is black at zero alpha, and fading from it flashes grey.

## Tests

```bash
./gradlew :design-system:jvmTest :sample:jvmTest
```

- **Unit tests** in `commonTest` pin the rules: the `StateColors` order, that a state you leave out never hides one you set, that each style is built once, mapping decisions like "a disabled primary button uses the disabled surface", the color transition that prevents the grey flash, and readable text contrast in both themes.
- **Screenshot tests** in `design-system/src/jvmTest` render every component variant, including dark theme, right to left and large text, and compare with the images in [`src/jvmTest/screenshots`](design-system/src/jvmTest/screenshots). Record new ones with `-Precord`. They use a font that ships with the tests, so any Mac gives the same image. Linux and Windows draw text differently, so record on a Mac.
- **Robot tests** in `sample/src/jvmTest` drive the screen the way a person would. The finders lean on the design system: buttons are clickable nodes with text, and text fields tag themselves.

```kotlin
planDinner {
  enterName("Taco night")
  togglePlusOnes()
  tapSave()
}
```

All of them run on the JVM, with no emulator.

## Run it

- **Desktop:** `./gradlew :sample:run`
- **Android:** `./gradlew :androidApp:installDebug`
- **iOS:** the `sample` module builds a `Sample` framework with `MainViewController()`. Host it from a SwiftUI or UIKit app. There's no Xcode project here.

Built with Kotlin 2.4, Compose Multiplatform 1.13 and AGP 9.5.

## License

MIT. See [LICENSE](LICENSE).
