# Pixi Widget — Pixel-inspired Clock & Calendar

Native Android home-screen widget app for Android 6.0+.

## Features
- Live digital clock (uses Android TextClock and the system 12/24-hour preference).
- Date and day under the clock.
- Monthly calendar with today's date highlighted.
- Resizable clock and calendar widgets.
- Light and dark palettes using Android day/night resources.
- No launcher activity/icon, internet permission, third-party libraries, or persistent service.

## Build the APK
Open this project in Android Studio with JDK 17 and Android SDK 35. Sync Gradle, then select **Build → Build Bundle(s) / APK(s) → Build APK(s)**. The debug APK is at `app/build/outputs/apk/debug/app-debug.apk`.

GitHub Actions also builds a debug APK on each push. Open the repository's **Actions** tab and download the `pixi-widget-debug-apk` artifact from a completed run.

## Install and add widgets
1. Install the APK on the phone.
2. Long-press an empty home-screen area and open **Widgets**.
3. Find **Pixi Widget** and drag Clock or Calendar onto the home screen.
4. Resize using the launcher handles.

OriginOS 6 controls actual grid-cell sizing and can impose OEM launcher limits. The widgets declare both horizontal and vertical resizing; test on 4×6, 4×7 and 5×6 layouts.

## Notes
The calendar is a month grid, not an events agenda. It refreshes on date/time/time-zone changes and when the launcher requests an update. The app has no app-drawer icon by design; manage it from Android Settings → Apps.


Build workflow: `.github/workflows/build-apk.yml`.
