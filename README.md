# Project Nova

**Nova** is an independent, open-source Android customization ecosystem for compatible YouTube and YouTube Music installations.

> Unofficial community project. Not affiliated with, endorsed by, or sponsored by Google or YouTube.

## Products

- **Nova Video** — YouTube-focused customization module.
- **Nova Music** — YouTube Music-focused customization module.
- **Nova Manager** — Android companion app for setup, compatibility checks, configuration, and updates.
- **Nova Core** — shared models, preferences, diagnostics, and integration contracts.

## Project principles

- Free and open-source; no paid feature tiers or subscriptions in Nova.
- Transparent, auditable changes and clear attribution for third-party components.
- Modular features that can be enabled or disabled independently.
- Compatibility checks before applying changes.
- No collection of personal data by default.
- No redistribution of Google-owned application code or media.
- No bypassing account entitlements, paid subscriptions, DRM, or access controls.

## Status

**Foundation scaffold — not a working YouTube/YouTube Music patcher yet.**

The first milestone establishes the Android project structure, visual tokens, product boundaries, and engineering rules. Real patch integrations must be evaluated against their upstream licences, supported app versions, and applicable platform rules before implementation.

## Build

Requires JDK 17 and Android SDK 35.

```bash
./gradlew :manager:assembleDebug
```

The Gradle wrapper is intentionally not included in this initial source scaffold. Generate it locally with a compatible Gradle installation:

```bash
gradle wrapper --gradle-version 8.9
```

Then build:

```bash
./gradlew :manager:assembleDebug
```

## Documentation

- [Architecture](docs/ARCHITECTURE.md)
- [Roadmap](docs/ROADMAP.md)
- [Upstream research](docs/UPSTREAM_RESEARCH.md)
- [Architecture decisions](docs/DECISIONS.md)
- [Security and compatibility policy](docs/SECURITY.md)
- [Brand guide](docs/BRAND.md)
- [Contributing](CONTRIBUTING.md)
