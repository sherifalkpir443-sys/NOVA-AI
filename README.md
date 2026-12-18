# Emergency Connect

Android application for nearby direct voice communication over Wi-Fi Direct.

## Build
- Android Gradle Plugin 8.7.3
- Gradle 8.9
- JDK 17
- Android SDK 35
- Open this repository root in Android Studio and run :app:assembleDebug.

APK output: app/build/outputs/apk/debug/app-debug.apk

## Scope and limitations
This is a nearby-device prototype. Both phones must support Wi-Fi Direct and be within direct wireless range. It does not connect to public emergency dispatch centers, remote phones, or a national emergency-services network. Those require an authorized provider network and its technical interface. Audio calling must be field-tested on the actual target devices before operational use.
