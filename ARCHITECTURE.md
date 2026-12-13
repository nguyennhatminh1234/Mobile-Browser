# Architecture

**Status:** Proposed architecture with an initial Android WebView prototype  \
**Target:** Android first

## 1. High-level design

The application uses Kotlin for Android-facing responsibilities, Android System WebView for rendering, and a small Rust core for independent logic that benefits from native implementation.

```text
Android Application
|
+-- Kotlin UI and App Layer
|   +-- Activity / lifecycle
|   +-- Browser controls
|   +-- WebView integration
|   +-- Future tab, bookmark, and history managers
|   +-- Android permissions and platform services
|
+-- Android System WebView
|   +-- HTML / CSS / JavaScript rendering
|   +-- Page navigation
|   +-- Web platform behavior
|
+-- Minimal JNI boundary (future)
    |
    +-- Rust Core (when justified)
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
- Future tab lifecycle and state coordination.
- Android permissions and website permission decisions.
- Future downloads and Android system integration.
- Notifications, QR features, and biometric APIs if later implemented.
- Persistent app settings and local browser data.
- Theme and localization handling.

Keep WebView instances tied to a deliberate lifecycle. Avoid retaining destroyed Activities or WebViews through long-lived references.

## 3. Rendering engine: Android System WebView

The project uses the system WebView rather than bundling or writing a separate rendering engine.

Benefits:
- Uses the platform's installed rendering component.
- Avoids maintaining a complete browser engine.
- Reduces the amount of engine code shipped by this app.

Constraints:
- Features and behavior can vary by Android version and WebView provider.
- The app does not fully control the renderer's internal memory management.
- Network interception and ad-blocking capabilities are more limited than those of a browser with deeper engine integration.
- WebView updates are managed separately from this application's releases.

The initial prototype enables JavaScript and DOM storage for compatibility with modern websites. It disables local file/content access, mixed content, and automatic JavaScript window opening. Safe Browsing is enabled on supported Android versions. These settings require further security review before a production release.

## 4. Rust core

Rust is not currently wired into the Android app. It is not intended to render web pages or duplicate Android APIs.

Potential responsibilities:
- URL parsing and normalization utilities, if a suitable Kotlin implementation is insufficient.
- Filter-list parsing and rule compilation.
- Configuration validation.
- Pure logic that can be tested independently of Android.

Do not move simple UI, lifecycle, storage, or platform operations into Rust without a measurable reason. Rust does not automatically make the whole browser faster or smaller.

## 5. JNI boundary

JNI is intentionally not included in the first prototype.

When native logic is justified:
- Expose a small number of stable functions.
- Pass simple data structures and avoid frequent Kotlin/Rust round trips.
- Keep Android objects and WebView references on the Kotlin side.
- Handle native errors safely and convert them into clear Kotlin results.
- Keep native code optional where practical so UI development can proceed independently.

## 6. Current project layout

```text
Mobile-Browser/
|-- app/
|   |-- src/main/
|   |   |-- java/vn/mobilebrowser/app/
|   |   |   |-- MainActivity.kt
|   |   |-- res/values/
|   |   |   |-- strings.xml
|   |   |   |-- styles.xml
|   |   |-- AndroidManifest.xml
|   |-- build.gradle.kts
|   |-- proguard-rules.pro
|-- .github/workflows/
|   |-- android-build.yml
|-- gradle.properties
|-- settings.gradle.kts
|-- build.gradle.kts
|-- README.md
|-- SPECIFICATION.md
|-- ARCHITECTURE.md
|-- ROADMAP.md
|-- CONTRIBUTING.md
```

Introduce modules only when implementation needs them. Avoid empty modules created solely to match a diagram.

## 7. WebView prototype behavior

The current proof of concept includes:
- One WebView instance.
- Address-bar URL navigation and Google search.
- Back, forward, reload, and home actions.
- Loading progress display.
- HTTP/HTTPS-only in-app navigation.
- Basic state save/restore through WebView APIs.

Known limitations:
- No tab manager, bookmark store, or history store.
- No custom download handling.
- No complete external-intent policy yet.
- No ad or tracker blocking.
- No dedicated error/retry screen.
- No production-grade state restoration guarantees.

## 8. Ad and tracker blocking investigation

Ad blocking is a major technical risk for the selected WebView engine.

Before implementing a filter engine:
1. Build a small WebView test app.
2. Identify available request interception APIs and their limitations.
3. Test common filter-list rules against a controlled set of pages.
4. Measure parsing time, lookup cost, memory use, and page compatibility.
5. Document unsupported rule types and false-positive handling.

A Rust parser may help with rule processing, but it cannot create network interception capabilities that WebView does not expose. Do not promise full EasyList/EasyPrivacy compatibility before testing.

## 9. Storage and data

The initial prototype does not yet persist bookmarks or history.

The planned app should keep browser data local:
- Bookmarks.
- History.
- Tab/session metadata.
- Settings.
- Download metadata where needed.

Choose storage technology based on actual MVP needs. Keep sensitive or unnecessary data collection to a minimum. Provide clear deletion behavior for history and other user data.

Sync is not part of the MVP. Any future sync design should avoid a mandatory project-operated backend and clearly explain where user data is stored.

## 10. Memory and lifecycle strategy

- Avoid unnecessary background services.
- Avoid preloading by default.
- Release WebView resources when tabs are intentionally discarded.
- Under memory pressure, prefer a documented suspend/unload strategy for background tabs.
- Preserve enough session metadata to restore a tab where possible.
- Never silently discard user data.
- Test tab switching, Activity recreation, backgrounding, and process recreation.

WebView renderer processes may be managed separately by Android. The app should handle renderer termination and restore behavior defensively.

## 11. Build and test direction

Current toolchain:
- Android Gradle Plugin 8.7.3.
- Gradle 8.9.
- Kotlin 2.0.21.
- JDK 17.
- Android SDK Platform 35.
- Minimum Android API 28.

The GitHub Actions workflow assembles a debug APK. Toolchain versions should be changed deliberately and tested together.

## 12. Security considerations

- Keep WebView debugging disabled in release builds.
- Validate external intents and downloaded content handling.
- Use secure defaults for WebView settings.
- Enable JavaScript because modern sites commonly require it, but add per-site controls only after careful design.
- Do not grant website permissions automatically.
- Avoid exposing native interfaces to web content unless strictly necessary.
- Treat URLs, downloaded files, and page-provided data as untrusted input.
- Never bypass TLS certificate errors.

## 13. Future platform boundary

Windows is a future target. Do not assume Android WebView or JNI can be reused unchanged on Windows. Revisit the rendering engine, UI framework, and native-core boundaries when Windows development is approved.
