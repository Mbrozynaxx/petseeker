# Android Developer Setup

## Prerequisites

| Tool | Minimum version | Notes |
|------|----------------|-------|
| Android Studio | Hedgehog (2023.1) or later | Bundles its own JDK |
| JDK | 17 | Use the one bundled with Android Studio or install Adoptium |
| ANDROID_HOME | — | Set after SDK install |

### Install Android Studio

Download from https://developer.android.com/studio and run the installer. Accept the default "Standard" setup — it installs the Android SDK, emulator, and platform tools automatically.

### Set ANDROID_HOME

After installation, set the environment variable so command-line tools work:

**Windows (System Properties → Environment Variables)**
```
ANDROID_HOME = C:\Users\<you>\AppData\Local\Android\Sdk
```
Add to PATH:
```
%ANDROID_HOME%\platform-tools
%ANDROID_HOME%\tools\bin
```

Restart your terminal, then verify:
```bash
adb --version
```

---

## Opening the project

Open the `android/` subdirectory (not the repo root) in Android Studio:

1. **File → Open** → select `<repo>/android/`
2. Wait for the Gradle sync to complete — it downloads dependencies on first run.
3. **Build → Make Project** to confirm everything compiles.

The project uses Gradle version catalogs (`gradle/libs.versions.toml`). Key library versions:

| Library | Version |
|---------|---------|
| Kotlin | 2.1.0 |
| Compose BOM | 2024.12.01 |
| Hilt | 2.53 |
| Room | 2.6.1 |
| Retrofit | 2.11.0 |
| Maps Compose | 4.4.2 |
| AGP | 8.7.3 |

---

## Configuring the API base URL

Edit `android/app/src/main/kotlin/com/petseeker/streetcatlogger/data/remote/NetworkConfig.kt`:

```kotlin
object NetworkConfig {
    const val BASE_URL = "https://your-app.onrender.com/"
    // ...
}
```

For local development replace it with the emulator loopback address (see Troubleshooting). For production builds, override via `BuildConfig.API_BASE_URL` in your `build.gradle.kts` rather than editing this file.

---

## Google Maps API key

The app uses Maps Compose (`maps-compose 4.4.2`) with Play Services Maps.

1. Go to https://console.cloud.google.com/ and create or select a project.
2. Enable **Maps SDK for Android**.
3. Create an API key under **Credentials**.
4. Restrict the key to the `com.petseeker.streetcatlogger` package and your debug/release signing certificate SHA-1.
5. Add the key to `android/app/src/main/AndroidManifest.xml` inside `<application>`:

```xml
<meta-data
    android:name="com.google.android.geo.API_KEY"
    android:value="YOUR_API_KEY_HERE" />
```

Keep the key out of version control — use a `local.properties` entry or a secrets Gradle plugin.

---

## Running on the emulator

1. **Tools → Device Manager → Create Device** — choose Pixel 7 (or similar), API 34, Google APIs image.
2. Start the AVD from Device Manager.
3. Select the AVD in the run target dropdown and click **Run** (Shift+F10).

The app requests these permissions at runtime — accept them when prompted:
- `ACCESS_FINE_LOCATION` / `ACCESS_COARSE_LOCATION`
- `CAMERA`
- `READ_MEDIA_IMAGES`

---

## Building a release APK

```bash
cd android
./gradlew assembleRelease
```

Output: `android/app/build/outputs/apk/release/app-release-unsigned.apk`

To sign it, configure a keystore in `android/app/build.gradle.kts` under `signingConfigs` before running the Gradle task.

---

## Troubleshooting

### Hilt compilation errors

Hilt uses KSP for code generation. Make sure you are not mixing `kapt` and `ksp` dependencies — the project uses KSP (`ksp 2.1.0-1.0.29`). If you see `Dagger/MissingComponent` errors, run **Build → Clean Project** and rebuild.

### Room migration errors

Room throws `IllegalStateException: Room cannot verify the data integrity` when the schema version changes without a migration. Either:
- Provide a `Migration` object in the `RoomDatabase.Builder`, or
- During development, call `.fallbackToDestructiveMigration()` to drop and recreate.

Never use `fallbackToDestructiveMigration()` in a production release build.

### Network errors on emulator

The Android emulator does not reach `localhost` on the host machine. Use the special loopback alias instead:

```
http://10.0.2.2:3000/
```

Update `NetworkConfig.BASE_URL` to this value when testing against a locally running backend.

### Location not working

The emulator defaults to no GPS signal. Set a mock location via **Extended Controls → Location** in the emulator toolbar. On a physical device, confirm that location permission (`ACCESS_FINE_LOCATION`) has been granted and that the device has GPS enabled.

### Maps not showing

A blank or grey map means the API key is missing or invalid. Check:
1. The `<meta-data>` tag is inside `<application>` in `AndroidManifest.xml`.
2. The key has the Maps SDK for Android enabled in Google Cloud Console.
3. The SHA-1 fingerprint restriction matches your signing certificate (`keytool -list -v -keystore ~/.android/debug.keystore`).
