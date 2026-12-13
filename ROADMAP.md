# Roadmap

**Current stage:** Android prototype  \
**Approach:** Android MVP first, then incremental releases.

This roadmap describes intended stages, not guaranteed dates. A stage should be considered complete only when its acceptance criteria are met.

## Stage 0: Product and technical validation

- [x] Define product vision and constraints.
- [x] Select Kotlin UI + Rust core with minimal JNI.
- [x] Select Android System WebView.
- [x] Choose a small-MVP release strategy.
- [x] Add the initial Android Gradle project skeleton.
- [x] Add a single-WebView navigation proof of concept.
- [x] Add a GitHub Actions debug-build workflow.
- [ ] Confirm the project builds successfully in CI.
- [ ] Install and test on the Galaxy Note9 (Android 10).
- [ ] Verify behavior on Android 9.
- [ ] Record startup, memory, and battery baselines.
- [ ] Investigate WebView request interception limits for ad blocking.

**Exit criteria:** The prototype builds and runs, renders pages, handles navigation/lifecycle safely, and has documented baseline measurements.

## Stage 1: MVP

Planned scope:
- [ ] Homepage and address bar.
- [x] Google search and URL navigation (prototype).
- [x] WebView page rendering (prototype).
- [x] Back, forward, reload, and home controls (prototype).
- [ ] Basic multi-tab browsing.
- [ ] Bookmarks.
- [ ] Browsing history.
- [ ] Dark mode.
- [ ] Essential settings.

**Exit criteria:** Core browsing works reliably, data persists correctly, and basic performance/stability tests pass.

## Stage 2: Core browser improvements

Candidate scope:
- [ ] Download manager.
- [ ] Incognito mode.
- [ ] Improved tab overview.
- [ ] Session restore.
- [ ] Reader mode feasibility review.
- [ ] Search provider and search-history controls.
- [ ] Vietnamese and English localization.

**Exit criteria:** Features are stable and do not cause unacceptable resource or privacy regressions.

## Stage 3: Privacy and resource controls

Candidate scope:
- [ ] Ad/tracker blocking prototype and supported-rule documentation.
- [ ] Per-site permission controls.
- [ ] Per-site JavaScript controls.
- [ ] Custom DNS feasibility review.
- [ ] Configurable data-saving controls.
- [ ] Background-tab suspension/unloading.
- [ ] Automatic data deletion controls.
- [ ] Optional app lock.

**Exit criteria:** Privacy features have documented limits, clear user controls, and regression tests for site compatibility.

## Stage 4: Refinement

Candidate scope:
- [ ] Theme presets and toolbar customization.
- [ ] QR scanning and generation.
- [ ] Notification controls.
- [ ] Desktop-site mode.
- [ ] Reading list evaluation.
- [ ] Accessibility and UI polish.
- [ ] Broader device compatibility testing.

## Stage 5: Optional services and advanced features

Only consider after the Android browser is stable:
- [ ] Export/import and user-controlled sync.
- [ ] Translation feasibility review.
- [ ] Picture-in-picture feasibility review.
- [ ] Extension architecture research.
- [ ] Additional privacy and performance improvements.

## Stage 6: Windows exploration

Windows is not part of the Android MVP. Start a separate technical evaluation before implementation:
- Rendering engine options.
- UI framework.
- Shared Rust-core boundaries.
- Installer and update strategy.
- Platform-specific privacy and permission model.

## Ongoing quality gates

For every meaningful release:
- Run functional regression tests.
- Test on the minimum supported Android version where practical.
- Measure startup, memory, and battery using repeatable scenarios.
- Review permissions and third-party dependencies.
- Check that optional features do not silently introduce analytics, ads, or mandatory services.
- Document known limitations.
