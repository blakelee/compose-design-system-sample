# Compose design system sample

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
| Row accessories as a sealed menu | [`components/RowItem.kt`](design-system/src/commonMain/kotlin/com/hostly/sample/designsystem/components/RowItem.kt) |
| A feature's own stylesheet, built from the main one | [`BadgeStylesheet.kt`](sample/src/commonMain/kotlin/com/hostly/sample/screens/BadgeStylesheet.kt) |
| A screen that only names decisions | [`PlanDinnerScreen.kt`](sample/src/commonMain/kotlin/com/hostly/sample/screens/PlanDinnerScreen.kt) |

Nothing in `design-system` imports Material.

## Three rules the code follows

1. **Screens only touch tokens and styles.** If a screen reaches for `Primitives.Blue500`, something is missing from the system.
2. **Never pass the stylesheet in.** Read it where you need it with `AppTheme.stylesheet`, or `AppTheme.stylesheet<BadgeStylesheet>()` for a feature sheet. Pass styles, never the sheet.
3. **"No color" is `Color.Unspecified`, never `Color.Transparent`.** Transparent is black at zero alpha, and fading from it flashes grey.

## Tests

```bash
./gradlew :design-system:jvmTest :sample:jvmTest
```

- **Unit tests** in `commonTest` pin the rules: the `StateColors` order, that each style is built once, mapping decisions like "a disabled primary button uses the disabled surface", the color transition that prevents the grey flash, and readable text contrast in both themes.
- **Screenshot tests** in `design-system/src/jvmTest` render every component variant, including dark theme, right to left and large text, and compare with the images in [`src/jvmTest/screenshots`](design-system/src/jvmTest/screenshots). Record new ones with `-Precord`. Fonts render a little differently on each OS, so record on the machine that checks them.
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
