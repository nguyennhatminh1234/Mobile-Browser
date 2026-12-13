# Architecture

**Status:** Proposed architecture for planning and prototyping  
**Target:** Android first

## 1. High-level design

The application uses Kotlin for Android-facing responsibilities, Android System WebView for rendering, and a small Rust core for independent logic that benefits from native implementation.

```text
Android Application
|
+-- Kotlin UI and App Layer
|   +-- Activities / lifecycle
|   +-- Browser screens and controls
|   +-- Tab coordination
|   +-- Bookmarks and history
|   +-- Permissions and Android services
|   +-- WebView integration
|
+-- Android System WebView
|   +-- HTML / CSS / JavaScript rendering
|   +-- Page navigation
|   +-- Web platform behavior
|
+-- Minimal JNI boundary
    |
    +-- Rust Core (only where justified)
        +-- URL and configuration utilities
        +-- Filter-list parsing / rule data
        +-- Independent browser logic
```

This is a responsibility diagram, not a claim that all WebView network traffic passes through Rust. Kotlin integrates and configures WebView directly.

## 2. Kotlin responsibilities

Kotlin owns Android-specific behavior:

- Application, Activity, and lifecycle management.
- Browser UI and navigation controls.
- WebView creation, configuration, and destruction.
- Tab lifecycle and state coordination.
- Android permissions and website permission decisions.
- Downloads and Android system integration.
- Notifications, QR features, and biometric APIs if later implemented.
- Persistent app settings and local browser data.
- Theme and localization handling.

Keep WebView instances tied to a deliberate lifecycle. Avoid retaining destroyed Activities or WebViews through long-lived references.

## 3. Rendering engine: Android System WebView

The project will use the system WebView rather than bundling or writing a separate rendering engine.

Benefits:
- Uses the platform's installed rendering component.
- Avoids maintaining a complete browser engine.
- Reduces the amount of engine code shipped by this app.

Constraints:
- Features and behavior can vary by Android version and WebView provider.
- The app does not fully control the renderer's internal memory management.
- Network interception and ad-blocking capabilities are more limited than those of a browser with deeper engine integration.
- WebView updates are managed separately from this application's releases.

The prototype must test actual behavior on the minimum supported Android version and representative devices.

## 4. Rust core

Rust is not intended to render web pages or duplicate Android APIs.

Potential responsibilities:
- URL parsing and normalization utilities, if a suitable Kotlin implementation is insufficient.
- Filter-list parsing and rule compilation.
- Configuration validation.
- Pure logic that can be tested independently of Android.

Do not move simple UI, lifecycle, storage, or platform operations into Rust without a measurable reason. Rust does not automatically make the whole browser faster or smaller.

## 5. JNI boundary

Keep JNI small and explicit.

Guidelines:
- Expose a small number of stable functions.
- Pass simple data structures and avoid frequent Kotlin/Rust round trips.
- Keep Android objects and WebView references on the Kotlin side.
- Handle native errors safely and convert them into clear Kotlin results.
- Make native code optional where practical so core UI development can proceed independently.
- Add JNI only after a prototype demonstrates a real need.

## 6. Proposed module layout

The exact Gradle and Cargo layout may change during the prototype.

```text
Mobile-Browser/
|-- app/
|   |-- src/main/
|   |   |-- java/.../
|   |   |   |-- browser/
|   |   |   |-- tabs/
|   |   |   |-- bookmarks/
|   |   |   |-- history/
|   |   |   |-- settings/
|   |   |   |-- downloads/
|   |   |   |-- permissions/
|   |   |   |-- webview/
|   |   |   |-- nativebridge/
|   |   |-- res/
|   |-- build.gradle.kts
|-- rust/
|   |-- Cargo.toml
|   |-- src/
|       |-- lib.rs
|       |-- url/
|       |-- filters/
|       |-- config/
|-- gradle/
|-- settings.gradle.kts
|-- build.gradle.kts
|-- README.md
|-- SPECIFICATION.md
|-- ARCHITECTURE.md
|-- ROADMAP.md
|-- CONTRIBUTING.md
```

This is a proposed organization. Do not create empty modules solely to match the diagram; introduce them when implementation begins.

## 7. Ad and tracker blocking investigation

Ad blocking is a major technical risk for the selected WebView engine.

Before implementing a filter engine:
1. Build a small WebView test app.
2. Identify available request interception APIs and their limitations.
3. Test common filter-list rules against a controlled set of pages.
4. Measure parsing time, lookup cost, memory use, and page compatibility.
5. Document unsupported rule types and false-positive handling.

A Rust parser may help with rule processing, but it cannot create network interception capabilities that WebView does not expose. Do not promise full EasyList/EasyPrivacy compatibility before testing.

## 8. Storage and data

The initial app should keep browser data local.

Potential local data:
- Bookmarks.
- History.
- Tab/session metadata.
- Settings.
- Download metadata where needed.

Choose storage technology based on actual MVP needs. Keep sensitive or unnecessary data collection to a minimum. Provide clear deletion behavior for history and other user data.

Sync is not part of the MVP. Any future sync design should avoid a mandatory project-operated backend and clearly explain where user data is stored.

## 9. Memory and lifecycle strategy

- Avoid unnecessary background services.
- Avoid preloading by default.
- Release WebView resources when tabs are intentionally discarded.
- Under memory pressure, prefer a documented suspend/unload strategy for background tabs.
- Preserve enough session metadata to restore a tab where possible.
- Never silently discard user data.
- Test tab switching, Activity recreation, backgrounding, and process recreation.

WebView renderer processes may be managed separately by Android. The app should handle renderer termination and restore behavior defensively.

## 10. Build and test direction

Planned toolchain:
- Android Gradle project with Kotlin.
- Rust toolchain and Cargo for native modules.
- JNI integration only when needed.
- Automated builds and tests through GitHub Actions after the project structure is established.

Pin and document toolchain versions when the first buildable project is created. Do not choose versions solely because they are newest.

## 11. Security considerations

- Keep WebView debugging disabled in release builds.
- Validate external intents and downloaded content handling.
- Use secure defaults for WebView settings.
- Enable JavaScript because modern sites commonly require it, but consider later per-site controls.
- Do not grant website permissions automatically.
- Avoid exposing native interfaces to web content unless strictly necessary.
- Treat URLs, downloaded files, and page-provided data as untrusted input.

## 12. Future platform boundary

Windows is a future target. Do not assume Android WebView or JNI can be reused unchanged on Windows. Revisit the rendering engine, UI framework, and native-core boundaries when Windows development is approved.
