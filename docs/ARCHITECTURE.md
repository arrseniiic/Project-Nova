# Architecture

## Product topology

```text
Project Nova
├── Nova Manager (Android / Kotlin / Compose)
├── Nova Core (shared models, preferences, diagnostics)
├── Nova Video (YouTube-specific feature and patch definitions)
└── Nova Music (YouTube Music-specific feature and patch definitions)
```

## Boundaries

- Manager owns onboarding, local configuration, compatibility presentation, and update UX.
- Core owns shared data contracts and feature metadata; it must not contain app-specific patch logic.
- Video and Music remain separate feature domains because their upstream applications and release cycles differ.
- Each integration is isolated behind an adapter so upstream changes do not contaminate unrelated modules.

## Patch integration requirements

Before adopting an upstream patching framework or patch:
1. Verify the repository and maintainer activity.
2. Read its licence and preserve required notices.
3. Identify supported upstream app versions.
4. Review whether the patch changes access controls, account entitlements, DRM, or protected APIs. Nova will not implement bypasses of paid entitlements or access controls.
5. Add compatibility tests and a clear failure path.
6. Keep source attribution and provide an upstream link.

## Initial engineering choices

- Kotlin and Android Gradle Plugin for Android development.
- Jetpack Compose and Material 3 for the manager UI.
- JDK 17.
- Modular Gradle project.
- No telemetry by default.
