# Android Controller Pad

Wireframe/demo Android tablet app for PM, RD, and Sales discussions.

## What this scaffold includes

- Kotlin + Jetpack Compose + Material 3
- MVVM with `StateFlow`
- Compose Navigation
- Mock repository and in-memory app state
- Home, settings, password, setup wizard, standby, and button editor flows
- Reusable control-panel UI components

## Main demo flows

- Splash -> Setup Wizard -> Home
- Home -> Password -> Settings
- Settings -> Network / Date & Time / Theme / Language / Admin / Information
- Home -> Standby -> Password -> Home
- Settings -> Button Editor

## Intentionally mocked

- Backend/API
- Database and persistence
- Device control, macros, drivers, OTA, WebGUI sync
- Real localization and authentication services

## Assumptions

- Android tablet first, landscape baseline
- `minSdk 26`, `targetSdk 34`
- Password flow uses local in-memory validation
- Setup completion resets when the app process is restarted

## Next recommended steps

1. Add persistence for settings and setup state.
2. Replace mock command/macro targets with real config models.
3. Add tablet-specific preview/testing and polish the icon system.
4. Introduce repository interfaces for future backend/device integration.
