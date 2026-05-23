# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Purpose

MidasDesign is a **shared KMP design system library** targeting Android and iOS via Compose Multiplatform. It is consumed by other KMP apps via Gradle composite build (git submodule). The `:androidApp` and `iosApp/` act as a living component catalog — not a shipping app.

## Build & Run Commands

```bash
# Build the catalog Android APK
./gradlew :androidApp:assembleDebug

# Run Android tests (JVM host)
./gradlew :shared:testAndroidHostTest

# Run iOS simulator tests
./gradlew :shared:iosSimulatorArm64Test

# Run a single test class
./gradlew :shared:testAndroidHostTest --tests "com.midasapps.midasdesign.SharedLogicAndroidHostTest"

# Publish to local Maven (for testing before GitHub Packages)
./gradlew :shared:publishToMavenLocal

# Clean
./gradlew clean
```

iOS: open `iosApp/iosApp.xcodeproj` in Xcode and run from there.

## Module Structure

| Module | Purpose |
|--------|---------|
| `:shared` | The design system library — all tokens, typography, theme, components |
| `:androidApp` | Component catalog Android app (Storybook equivalent) |
| `iosApp/` | Component catalog iOS app |

## Design System Package Layout (`:shared/src/commonMain`)

```
com.midasapps.midasdesign/
├── tokens/
│   ├── MidasColors.kt      # Raw color palette (MidasPurple40, MidasPurple80, etc.)
│   ├── MidasSpacing.kt     # Spacing scale object (MidasSpacing.md, .lg, etc.)
│   └── MidasShape.kt       # Shape scale object (MidasShape.sm, .full, etc.)
├── typography/
│   └── MidasTypography.kt  # midasFontFamily() + midasTypography() — loads Montserrat via Res.font
├── theme/
│   ├── MidasColorScheme.kt # MidasLightColorScheme / MidasDarkColorScheme (internal)
│   └── MidasTheme.kt       # expect fun MidasTheme(...) — the public entry point for consumers
└── App.kt                  # Component catalog composable (entry point for catalog apps)
```

Platform-specific actuals in:
- `androidMain/.../theme/MidasTheme.android.kt` — actual with dynamic color (Android 12+)
- `iosMain/.../theme/MidasTheme.ios.kt` — actual without dynamic color

Font resource: `commonMain/composeResources/font/montserrat_regular.ttf`
Generated accessor: `Res.font.montserrat_regular`

## Architecture Patterns

**`MidasTheme` expect/actual** is the only platform split. Everything else (tokens, typography, color schemes, components) lives entirely in `commonMain`. When adding a new component that needs platform behaviour, follow the same `expect`/`actual` pattern.

**Public API surface for consumers**: `MidasTheme { }`, `MidasColors.*`, `MidasSpacing.*`, `MidasShape.*`, `MaterialTheme.typography` (set internally by `MidasTheme`). Do not expose internal color schemes directly.

**Font loading**: `midasTypography()` is a `@Composable` function (required because `Font(Res.font.*)` is composable). It is called inside each platform's `MidasTheme` actual — consumers never call it directly.

**`dynamicColor` parameter**: Only has effect on Android 12+ (API 31+). On iOS the actual ignores it silently.

## How Consumer Apps Use This Library

Consumer KMP apps embed MidasDesign via:

**1. Git submodule** (once pushed to GitHub):
```bash
git submodule add https://github.com/GITHUB_USERNAME/MidasDesign.git libs/MidasDesign
```

**2. `settings.gradle.kts` in the consumer:**
```kotlin
includeBuild("libs/MidasDesign") {
    dependencySubstitution {
        substitute(module("com.midasapps:midasdesign-shared")).using(project(":shared"))
    }
}
```

**3. `build.gradle.kts` (commonMain dependencies):**
```kotlin
implementation("com.midasapps:midasdesign-shared")
```

**4. iOS Xcode — Run Script build phase** (before "Compile Sources"):
```bash
if [ "YES" = "$OVERRIDE_KOTLIN_BUILD_IDE_SUPPORTED" ]; then echo "Skipping"; exit 0; fi
cd "$SRCROOT/../../libs/MidasDesign"
./gradlew :shared:embedAndSignAppleFrameworkForXcode
```

**Framework Search Paths** (Xcode build setting):
```
$(SRCROOT)/../../libs/MidasDesign/shared/build/xcode-frameworks/$(CONFIGURATION)/$(SDK_NAME)
```

In Swift: `import Shared`

## Publishing (future)

The `maven-publish` plugin is already configured in `shared/build.gradle.kts`. Replace `GITHUB_USERNAME` in the repository URL, then run:
```bash
./gradlew :shared:publishAllPublicationsToGitHubPackagesRepository
```
Requires env vars `GITHUB_ACTOR` and `GITHUB_TOKEN`.

## Dependency Management

All versions in `gradle/libs.versions.toml`. Key versions: Kotlin 2.3.21, Compose MP 1.11.0, AGP 9.0.1, Gradle 9.1.0, Android min/compile SDK 24/36.

Lifecycle deps (`lifecycle-viewmodel-compose`, `lifecycle-runtime-compose`) are intentionally NOT in the library — consumers provide their own.

## iOS Framework

Static framework named `Shared` (set in `shared/build.gradle.kts`). Xcode's build phase calls `gradlew embedAndSignAppleFrameworkForXcode` automatically during Xcode builds. No manual rebuild needed when working from Xcode.

## Namespaces & IDs

- Maven group/artifact: `com.midasapps` / `midasdesign-shared` (+ platform suffixes)
- Library version: see `group`/`version` at top of `shared/build.gradle.kts`
- Shared module namespace: `com.midasapps.midasdesign.shared`
- Min SDK: 24 | Compile/Target SDK: 36 | JVM target: 11
