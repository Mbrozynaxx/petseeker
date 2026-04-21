# Android Development Environment Setup Guide

## Prerequisites for Building the PetSeeker Android App

### 1. Install Java Development Kit (JDK)

**Required Version:** JDK 17 or later

**Download & Install:**
1. Download JDK from [Oracle](https://www.oracle.com/java/technologies/downloads/#jdk17-windows) or [Adoptium](https://adoptium.net/)
2. Run the installer (choose the `.msi` file for Windows)
3. Follow the installation wizard with default settings

**Verify Installation:**
```bash
java -version
javac -version
```

Expected output: `java version "17.x.x"` or later

---

### 2. Install Android Studio

**Download:** [Android Studio Official Site](https://developer.android.com/studio)

**Installation Steps:**
1. Download Android Studio installer (`.exe`)
2. Run the installer
3. Follow the setup wizard:
   - Choose "Standard" installation type
   - Accept component downloads (Android SDK, Android SDK Platform, Android Virtual Device)
4. Launch Android Studio after installation

**First Launch Configuration:**
- Android Studio will download additional SDK components
- This may take 15-30 minutes depending on your connection
- Accept all licenses when prompted

---

### 3. Configure Android SDK

Android Studio installs the SDK automatically, but you may need to install specific versions.

**SDK Manager Configuration:**
1. Open Android Studio
2. Go to: **Tools → SDK Manager** (or **File → Settings → Appearance & Behavior → System Settings → Android SDK**)
3. Under **SDK Platforms** tab, install:
   - ✅ Android 14.0 (API 34) - Recommended for new apps
   - ✅ Android 13.0 (API 33)
   - ✅ Android 12.0 (API 31)
4. Under **SDK Tools** tab, ensure these are installed:
   - ✅ Android SDK Build-Tools (latest version)
   - ✅ Android SDK Platform-Tools
   - ✅ Android SDK Command-line Tools
   - ✅ Android Emulator
   - ✅ Google Play services
   - ✅ Intel x86 Emulator Accelerator (HAXM) - for faster emulator

**Default SDK Location on Windows:**
```
C:\Users\mzoy\AppData\Local\Android\Sdk
```

---

### 4. Set Environment Variables

**Add to System Environment Variables:**

1. Open System Properties:
   - Press `Win + R`, type `sysdm.cpl`, press Enter
   - Go to **Advanced** tab → **Environment Variables**

2. Add new **System Variables**:

   **ANDROID_HOME:**
   ```
   Variable: ANDROID_HOME
   Value: C:\Users\mzoy\AppData\Local\Android\Sdk
   ```

   **ANDROID_SDK_ROOT** (alternative name):
   ```
   Variable: ANDROID_SDK_ROOT
   Value: C:\Users\mzoy\AppData\Local\Android\Sdk
   ```

3. Update **PATH** variable:
   - Select `Path` in System variables → Edit
   - Add these entries:
   ```
   %ANDROID_HOME%\platform-tools
   %ANDROID_HOME%\tools
   %ANDROID_HOME%\tools\bin
   ```

4. Click OK to save all changes
5. **Restart your terminal** for changes to take effect

**Verify Environment Variables (in new terminal):**
```bash
echo $ANDROID_HOME
adb --version
```

---

### 5. Install Gradle (Optional - Included with Android Studio)

Gradle is bundled with Android Studio, but you can install it separately if needed.

**Using Chocolatey (Windows Package Manager):**
```bash
choco install gradle
```

**Or download manually:**
- Download from [Gradle Releases](https://gradle.org/releases/)
- Extract to `C:\Gradle`
- Add `C:\Gradle\gradle-8.x\bin` to PATH

**Verify:**
```bash
gradle -version
```

---

### 6. Configure Android Virtual Device (Emulator)

**Create an Emulator:**
1. In Android Studio: **Tools → Device Manager**
2. Click **Create Device**
3. Choose a device definition (e.g., "Pixel 7")
4. Select a system image:
   - Recommended: **Android 14 (API 34)** with Google APIs
   - Choose x86_64 architecture for better performance
5. Click **Finish**

**Alternative - Use Physical Device:**
1. Enable **Developer Options** on your Android phone:
   - Go to Settings → About Phone
   - Tap "Build Number" 7 times
2. Enable **USB Debugging** in Developer Options
3. Connect phone via USB
4. Accept USB debugging prompt on phone

**Verify Device Connection:**
```bash
adb devices
```

---

### 7. Project-Specific Setup

**Clone and Open Project:**
```bash
cd c:\Users\mzoy\source\repos\petseeker
# Android project will be created in android/ subdirectory
```

**Open in Android Studio:**
1. Launch Android Studio
2. Select "Open" and choose the `android/` directory
3. Wait for Gradle sync to complete
4. Build the project: **Build → Make Project**

**Configure Backend API URL:**
- Edit `android/app/src/main/res/values/strings.xml` or configuration file
- Set API base URL to your Render backend (or localhost for development)

---

## Verification Checklist

Run these commands to verify your setup:

```bash
# Java
java -version          # Should show version 17+

# Android SDK
echo $ANDROID_HOME     # Should show SDK path

# ADB (Android Debug Bridge)
adb --version          # Should show version info

# Gradle (optional)
gradle -version        # Should show Gradle version

# Connected devices
adb devices            # Should list emulator or physical device when connected
```

---

## Troubleshooting

### "adb not found"
- Verify ANDROID_HOME is set correctly
- Check that `%ANDROID_HOME%\platform-tools` is in PATH
- Restart terminal after setting environment variables

### "SDK location not found"
- Create `local.properties` in project root:
  ```
  sdk.dir=C:\\Users\\mzoy\\AppData\\Local\\Android\\Sdk
  ```

### "Gradle build failed"
- Clear Gradle cache: `gradle clean` or **Build → Clean Project** in Android Studio
- Invalidate caches: **File → Invalidate Caches / Restart**

### Emulator is slow
- Install HAXM (Intel x86 Emulator Accelerator)
- Enable hardware acceleration in BIOS (VT-x/AMD-V)
- Allocate more RAM to emulator in AVD settings

---

## Next Steps

After setup is complete:

1. **Create Android project structure:**
   ```bash
   # This will be done when implementing the tasks
   # See openspec/changes/street-cat-logger/tasks.md
   ```

2. **Run the app:**
   - Open project in Android Studio
   - Select emulator or device
   - Click Run button (▶️) or press Shift+F10

3. **Build release APK:**
   ```bash
   cd android
   ./gradlew assembleRelease
   # APK output: android/app/build/outputs/apk/release/app-release.apk
   ```

---

## Useful Commands

```bash
# List installed SDK packages
sdkmanager --list

# Update SDK tools
sdkmanager --update

# Install specific SDK version
sdkmanager "platforms;android-34"

# List connected devices
adb devices

# View device logs
adb logcat

# Install APK to device
adb install path/to/app.apk

# Uninstall app
adb uninstall com.petseeker.app
```
