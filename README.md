# Open Clone Engine

An open-source Android virtual-app engine for running **multiple instances of the same app on one device, without root and without re-signing the original APK**.

محرك مفتوح المصدر لتشغيل **نسخ متعددة من التطبيق نفسه على جهاز واحد، بدون root وبدون إعادة توقيع الـ APK الأصلي**.

> Status: early development. Built on top of [NewBlackbox](https://github.com/ALEX5402/NewBlackbox) (Apache-2.0). See `NOTICE`.

## Goals / الأهداف

- **Open isolation** instead of total isolation: each instance has a per-app policy deciding what it shares with the real system (storage, contacts/calendar/media providers, Google accounts and sync, camera/gallery intents) and what stays private.
- Instances shown on the **home screen** as pinned shortcuts with a custom name and icon, launching directly without opening the manager app.
- Works on **any** Android device (no Samsung/Knox dependency), minSdk 21.
- No ads, no telemetry, no accounts. The upstream log uploader (which sent logcat and device info to a third-party server) has been **removed**; nothing leaves the device.

## Non-goals / ما لا نبنيه

This project is for personal use, such as running several accounts you own of the same app. It will **not** include features designed to hide the virtual environment from apps' integrity, security or anti-cheat checks, and such contributions will not be accepted. Many online games and banking apps detect virtual environments and may restrict accounts; use at your own risk and respect each app's terms of service.

## Changes from upstream / ما تغيّر عن الأصل

- Removed the remote log uploader and its hard-coded chat id; crash reports stay local.
- Removed ~170 unneeded or vendor-specific permissions (SMS, call log, install/delete packages, read logs, background location, body sensors, vendor launcher/badge permissions, etc.).
- Removed the "Hide Root" option; the engine always reports the truth about root.
- Pinned shortcuts keep the original app name and icon, plus a **green numbered badge** (instance 1, 2, 3…) shown on the shortcut and in the app list. Renaming and icon changing are intentionally not offered.
- Arabic translation (RTL) added.

## Build

GitHub Actions builds a debug APK on every push (Actions tab → latest run → Artifacts).

Local build requirements: JDK 21, Android SDK 35, NDK `29.0.13846066`, then `./gradlew assembleDebug`.

## Structure

- `Bcore/` core engine (hooks, virtual package manager, process/stub components, native layer)
- `app/` demo/manager UI (Kotlin)
- `black-reflection/`, `compiler/` reflection helper modules
- `docs/UPSTREAM_README.md` original upstream README (API notes in `Docs.md`)

## Roadmap

1. Verify the upstream build and run on Android 12–15.
2. Per-instance sharing policy file (`policy.json`) and enforcement in the storage / content-provider / intent layers.
3. Pinned-shortcut launcher with custom icons and a transparent trampoline activity.
4. Google account/sync passthrough option.
5. Rename package ids and polish the manager UI.

## License

Apache License 2.0. See `LICENSE` and `NOTICE`.
