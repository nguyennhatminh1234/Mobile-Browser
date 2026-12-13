# Mobile Browser

A lightweight, privacy-focused mobile browser for Android, designed around speed, low resource usage, and user control.

> **Project status: Early Android prototype**
>
> The repository contains the initial Android application skeleton and a basic System WebView proof of concept. It is not a production-ready browser. Performance has not yet been benchmarked on physical devices.

## Project goals

- Fast startup and responsive browsing.
- Keep memory, battery, and data usage under control.
- No ads, analytics, mandatory account, or project-operated backend.
- Open-source and free to use.
- Give users control over privacy, permissions, and browser behavior.
- Build Android first, with Windows considered for a later stage.

## Initial technical direction

| Area | Decision |
| --- | --- |
| First platform | Android |
| Minimum Android version | Android 9 (API 28) |
| UI and Android integration | Kotlin |
| Native core | Rust, introduced only where justified |
| Rendering engine | Android System WebView |
| Kotlin/Rust boundary | Minimal JNI, not yet integrated |
| Initial release strategy | Small MVP, then incremental releases |

Kotlin owns Android lifecycle, UI, WebView integration, permissions, downloads, and platform services. Rust is reserved for independent logic where it provides a measurable benefit. Web content rendering is handled by Android System WebView, not by a browser engine written by this project.

## Current prototype

The first prototype currently provides:

- Address bar with URL navigation and Google search.
- Android System WebView rendering.
- Back, forward, reload, and home controls.
- Page-loading progress indicator.
- Basic navigation restrictions to HTTP and HTTPS URLs.
- Conservative WebView settings for file access and mixed content.

This is a technical proof of concept, not the complete MVP. Multi-tab browsing, bookmarks, history, downloads, incognito mode, and polished themes are not implemented yet.

## Build

Requirements:

- JDK 17.
- Android SDK Platform 35 and Build Tools 35.0.0.
- Gradle 8.9.

Build the debug APK from the repository root:

```bash
gradle :app:assembleDebug
```

The APK is generated at:

```
app/build/outputs/apk/debug/app-debug.apk
```

A GitHub Actions workflow also runs the debug build on pushes and pull requests to `main`.

## Documentation

- [Specification](SPECIFICATION.md): product requirements and feature decisions.
- [Architecture](ARCHITECTURE.md): technical structure and implementation boundaries.
- [Roadmap](ROADMAP.md): staged development plan.
- [Contributing](CONTRIBUTING.md): contribution guidelines.

## Performance principles

Performance must be measured on real devices. Initial measurements should include cold and warm startup, idle and browsing memory use, and battery consumption during repeatable browsing tests. Avoid adding dependencies or background work without a clear benefit.

## Privacy principles

- No advertising or analytics SDKs.
- No mandatory account.
- No project-operated backend requirement.
- Request Android permissions only when a feature needs them.
- Keep optional network and data features transparent and user-controlled.

## Known prototype limitations

- One WebView only; no tab manager yet.
- No bookmarks or history persistence.
- No ad/tracker blocking yet. WebView interception capabilities must be evaluated before promising comprehensive blocking.
- No custom DNS, sync, extensions, translation, or AI features.
- The prototype has not yet been built and tested on a physical device as part of this repository change.

## License

No license has been selected yet. Until a license is added, do not assume that this repository's contents may be redistributed or reused under an open-source license.
