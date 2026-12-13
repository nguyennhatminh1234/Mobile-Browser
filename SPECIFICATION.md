# Product Specification

**Version:** 0.6  
**Status:** Planning / Pre-development  
**Platform priority:** Android first

## 1. Product vision

Build a lightweight, fast, privacy-focused browser that gives users control without requiring an account or a project-operated backend.

The browser should prioritize:
1. Startup and page responsiveness.
2. Low memory and battery usage.
3. Privacy and transparent permissions.
4. A simple, consistent user experience.
5. Maintainable implementation and gradual delivery.

The project must not claim performance advantages until they are measured against a documented baseline.

## 2. Non-goals for the initial release

- Writing a new web rendering engine.
- Operating a mandatory account or sync backend.
- Shipping a full desktop browser at the same time as Android.
- Shipping extensions, AI features, translation, or cloud services in the MVP.
- Adding visual effects or background processes that undermine resource goals.

## 3. Platform and compatibility

- First platform: Android.
- Minimum supported Android version: Android 9 (API 28).
- Rendering: Android System WebView provided by the device.
- UI and platform integration: Kotlin.
- Optional native logic: Rust, connected through a minimal JNI boundary.
- Windows is a future platform, not part of the first release.

WebView capabilities and behavior can vary with the installed WebView provider and Android version. Compatibility must be tested on supported devices.

## 4. MVP requirements

The first usable release should focus on a small, dependable set:

- Launch into a simple homepage.
- Address bar with URL navigation and Google search.
- Render websites using Android System WebView.
- Back, forward, reload, and stop loading.
- Basic multi-tab support.
- Add, view, and open bookmarks.
- Record and view browsing history.
- Dark mode.
- Essential settings.

MVP acceptance should prioritize correctness, stability, and resource measurement over feature count.

## 5. Planned features after MVP

These are candidates for later releases and are not commitments to a specific release date.

### Browsing and organization
- Download manager integrated with Android download facilities.
- Incognito browsing.
- Reader mode.
- Tab grid and list layouts.
- User-selectable tab thumbnails or title lists.
- Reading list.
- Session restore or homepage startup choice.

### Privacy and security
- Ad and tracker blocking.
- Per-site JavaScript controls.
- Per-site website permissions for camera, microphone, location, and notifications.
- Optional app lock using PIN or supported biometrics.
- Configurable automatic data deletion.
- System DNS and optional custom DNS.

### User experience
- Vietnamese and English UI.
- Material 3 Expressive, One UI-inspired, lightweight Liquid Glass-inspired, and minimalist visual presets.
- Configurable address-bar position and style.
- Configurable toolbar buttons.
- Optional desktop-site mode.
- Lightweight animations.
- Homepage with a search-focused layout.

### Data and resource controls
- Configurable data-saving behavior implemented on-device.
- Optional search suggestions and search-history controls.
- User-configurable preload behavior, off by default.
- Memory management that can suspend or unload background tabs under resource pressure without unexpectedly discarding user work.

### Possible future capabilities
- User-controlled sync using an approach that does not require a project-operated backend, such as export/import or a user-owned storage service.
- Translation, picture-in-picture, and extensions, subject to feasibility, privacy, and resource evaluation.

## 6. Search and navigation settings

Potential search providers:
- Google
- Bing
- DuckDuckGo
- Custom search URL

Users should be able to control search suggestions and whether search history is stored.

## 7. Privacy requirements

- No advertising SDKs.
- No analytics or telemetry by default.
- No mandatory sign-in.
- No mandatory project-operated backend.
- Request permissions only when required by a user-initiated feature.
- Explain the purpose of sensitive permissions in context.
- Make data deletion and history controls understandable.
- Avoid sending browsing data to third parties unless required for a user-selected service and clearly disclosed.

## 8. Ad and tracker blocking constraints

Ad blocking is a planned feature, but its scope depends on what Android System WebView can reliably support.

Before promising comprehensive blocking, prototype and document:
- Which request interception points are available.
- Which resource types and redirects can be handled.
- Whether filter-list rules can be supported accurately.
- The performance and memory cost of parsing and applying lists.
- Limitations that cannot be addressed without replacing the rendering engine.

Potential filter sources include EasyList, EasyPrivacy, and suitable tracker lists, subject to their licenses and compatibility. Do not claim full browser-engine-level network filtering if the chosen WebView APIs cannot provide it.

## 9. Data Saver

Data Saver should be client-side. Candidate controls include blocking selected resource categories and allowing users to choose image-loading behavior. No remote compression proxy is planned for the MVP.

## 10. Performance and quality measurement

Measure at minimum:
- Cold startup time.
- Warm startup time.
- Idle memory use.
- Memory use during repeatable browsing scenarios.
- Battery consumption over repeatable browsing sessions.
- Stability during tab switching and background/foreground transitions.

Record device model, Android version, WebView provider/version, test pages, network conditions, and test procedure. Establish targets only after a baseline exists.

## 11. Accessibility and localization

- Vietnamese and English are initial UI language targets.
- Controls should have clear labels and usable touch targets.
- Theme presets must preserve readability and contrast.
- Motion should be restrained and respect platform accessibility settings where practical.

## 12. Open decisions

The following are intentionally not finalized:
- Project name and logo.
- Open-source license.
- Exact ad-blocking implementation and supported filter syntax.
- Sync design.
- Reading-list inclusion and timing.
- Extension model.
- Windows architecture and schedule.

These decisions should be documented before implementation depends on them.
