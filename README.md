# Mobile Browser

A lightweight, privacy-focused mobile browser for Android, designed around speed, low resource usage, and user control.

> **Project status: Planning / Pre-development**
>
> This repository currently contains project specifications and architecture notes. The application is not yet implemented, and performance claims have not been benchmarked.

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
| Native core | Rust |
| Rendering engine | Android System WebView |
| Kotlin/Rust boundary | Minimal JNI |
| Initial release strategy | Small MVP, then incremental releases |

Kotlin will own Android lifecycle, UI, WebView integration, permissions, downloads, and platform services. Rust is reserved for independent logic where it provides a measurable benefit. Web content rendering is handled by Android System WebView, not by a browser engine written by this project.

## MVP scope

The first usable version is intended to include:

- Address bar and Google search.
- Web page rendering through Android System WebView.
- Back, forward, and reload controls.
- Basic multi-tab browsing.
- Bookmarks and browsing history.
- Dark mode and essential settings.

Features such as sync, extensions, translation, AI, and picture-in-picture are outside the initial MVP.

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

## Current status

The project is in the planning and pre-development stage. The next engineering milestone is a small Android WebView prototype to validate navigation, lifecycle handling, and resource use before expanding the feature set.

## License

No license has been selected yet. Until a license is added, do not assume that this repository's contents may be redistributed or reused under an open-source license.
