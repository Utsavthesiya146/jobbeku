# Jobbeku - Android & iOS Mobile Applications (100% Real-time Synced)

This repository contains the complete, production-ready, fully synchronized native **Android** and **iOS** applications for **[Jobbeku (https://jobbeku.com)](https://jobbeku.com)** — Karnataka's #1 Blue-Collar & Frontline Job Portal.

---

## 🌟 Key Highlights

- **100% Live Synchronization**: Pointed directly to `https://jobbeku.com`. Any update, new job posting, UI tweak, or content change made on the website reflects instantly inside the mobile apps without requiring an app store update!
- **Play Store Ready**:
  - Target SDK: **35** (Android 15 — Compliant with all current Google Play requirements)
  - Release APK (`app-release.apk`) generated for direct distribution & testing.
  - Release AAB (`app-release.aab`) generated for publishing on the **Google Play Console**.
  - Production Keystore (`jobbeku-release-key.jks`) included and configured.
- **App Store Ready**:
  - Complete Xcode project (`ios/App/App.xcworkspace`) with iOS permissions configured (`NSCameraUsageDescription`, `NSPhotoLibraryUsageDescription`, `NSLocationWhenInUseUsageDescription`).
  - GitHub Actions Workflow (`.github/workflows/build-ios.yml`) included to build the iOS `.ipa` automatically in the cloud on Apple Silicon macOS runners for free!
- **Native Polish**:
  - Hardware back-button navigation support on Android.
  - Deep linking configured (`https://jobbeku.com/*`).
  - Branded splash screen and status bar with Jobbeku colors (`#0a1f45` navy and `#ffc108` gold).
  - Offline fallback screen with retry button.
  - High-resolution icons generated for all screen densities.

---

## 📁 Project Structure

```
d:\HB\jobbeku\
├── android\                             # Native Android Gradle Project
│   ├── app\
│   │   ├── build.gradle                 # Release signing and SDK configs
│   │   ├── jobbeku-release-key.jks      # Keystore used for release signing
│   │   ├── src\main\
│   │   │   ├── AndroidManifest.xml      # Deep linking, camera, GPS permissions
│   │   │   ├── java\com\jobbeku\app\
│   │   │   │   └── MainActivity.java    # AndroidX back-button navigation
│   │   │   └── res\                     # App icons (mdpi to xxxhdpi)
│   │   └── build\outputs\
│   │       ├── apk\release\app-release.apk     # Play Store / Device Ready APK
│   │       └── bundle\release\app-release.aab  # Play Store Bundle (AAB)
├── ios\                                 # Native iOS Xcode Project
│   └── App\
│       ├── App.xcodeproj
│       ├── App.xcworkspace
│       ├── App\Info.plist               # App Store required usage descriptions
│       └── App\Assets.xcassets\         # 1024x1024 App Store icon
├── www\                                 # Fallback offline web shell
│   ├── index.html                       # Branded offline retry screen
│   └── logo.png
├── .github\workflows\
│   ├── build-android.yml                # CI/CD: Automated Android build
│   └── build-ios.yml                    # CI/CD: Automated iOS build on macOS
├── capacitor.config.json                # Live sync URL & Capacitor settings
├── jobbeku-release-key.jks              # Backup of Android Keystore
├── jobbeku-playstore-icon-512.png       # 512x512 Google Play Store Icon
├── jobbeku-appstore-icon-1024.png       # 1024x1024 Apple App Store Icon
├── build-android.bat                    # 1-Click local build script
└── package.json
```

---

## 🔑 Android Keystore Details

Android release signing credentials are stored locally in `android/keystore.properties` (excluded from Git via `.gitignore` for security). Keep a secure backup of `jobbeku-release-key.jks` and `android/keystore.properties` for all future Play Store updates.

---

## 🚀 How to Publish to Google Play Store

1. Go to the [Google Play Console](https://play.google.com/console).
2. Create a new App -> Name: **Jobbeku**, Default language: **English**, Type: **App**, Free.
3. Complete the Store Listing:
   - **App Name**: Jobbeku - Blue Collar Jobs Karnataka
   - **Short Description**: Karnataka's #1 Blue-Collar & Frontline Job Portal. Find verified jobs in Bengaluru & districts.
   - **App Icon**: Upload `jobbeku-playstore-icon-512.png` (512x512).
   - **Feature Graphic**: 1024x500 banner with Jobbeku branding.
   - **Screenshots**: Take screenshots of `https://jobbeku.com` on phone.
4. Under **Production** -> **Create new release**:
   - Upload `android\app\build\outputs\bundle\release\app-release.aab`.
   - Release name: `1.0 (1)`.
   - Release notes: `Initial release of Jobbeku mobile application`.
5. Review and roll out to Production!

---

## 🍎 How to Build & Upload Directly to TestFlight via GitHub Actions

Add these 6 Repository Secrets under **GitHub Repo -> Settings -> Secrets and variables -> Actions**:

| Secret Name | Value |
|---|---|
| `APP_STORE_CONNECT_KEY_ID` | Key ID from App Store Connect API |
| `APP_STORE_CONNECT_ISSUER_ID` | Issuer ID from App Store Connect API |
| `APP_STORE_CONNECT_PRIVATE_KEY` | Contents of `AuthKey_XXXXX.p8` (or Base64) |
| `IOS_DIST_CERT_P12_BASE64` | Base64 of Apple Distribution `.p12` |
| `IOS_DIST_CERT_PASSWORD` | Password of your `.p12` file |
| `IOS_PROVISION_PROFILE_BASE64` | Base64 of App Store `.mobileprovision` for `com.jobbeku.app` |

Once added, go to **Actions -> Build iOS & Upload to TestFlight -> Run workflow**. The signed `.ipa` will automatically build and upload straight to TestFlight!

### Method 2: Using a Mac with Xcode
1. Open the project folder on a Mac.
2. Run `cd ios/App && pod install`.
3. Open `App.xcworkspace` in **Xcode**.
4. Select your **Apple Developer Team** under `Signing & Capabilities`.
5. Choose **Any iOS Device (arm64)** as build target.
6. Go to **Product** -> **Archive**.
7. Click **Distribute App** -> **App Store Connect** -> **Upload**.

---

## 🛠 Rebuilding Locally

To rebuild the Android APK and AAB locally anytime:
Double-click `build-android.bat` or run in terminal:
```powershell
$env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-17.0.16.8-hotspot"
$env:ANDROID_HOME = "D:\android\sdk"
npx cap sync android
cd android
.\gradlew.bat assembleRelease bundleRelease
```

