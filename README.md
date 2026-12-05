# MIRAZ GLORY PRO — Android starter

This is a Kotlin + Jetpack Compose Android Studio project with a terminal-style interface inspired by the screenshot.

## Included
- Dark neon terminal UI
- BD / IND selector
- Quantity, thread-count and name-prefix settings
- Start / Stop / Reset controls
- Local command console (`help`, `status`, `clear`)
- Simulated logs and elapsed timer

## Important limitation
This build is a **local demo UI**. It does not create real game accounts, log in to Garena, call game endpoints, automate matches, or bypass anti-bot protections. The supplied `gen.py` was not embedded because it contains account-registration and anti-bot-related network flows and hard-coded credentials. Do not publish those credentials; rotate/revoke them if they are active.

## Build APK
1. Open this folder in Android Studio (Giraffe or newer).
2. Let Gradle sync.
3. Select **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
4. APK output: `app/build/outputs/apk/debug/app-debug.apk`.

JDK 17 is recommended. Android SDK Platform 35 is used.
