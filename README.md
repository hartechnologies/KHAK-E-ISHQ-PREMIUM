# KHAK-E-ISHQ PREMIUM BY H.A.R. Technologies

An offline-first Urdu novel reader Android Studio project, sourced from the uploaded `KHAK-E-ISHQ.docx`.

## Included
- Original Urdu content extracted from the DOCX into `app/src/main/assets/novel.json` (60 chapters, in source order).
- Light and dark themes.
- Chapter index, full-text search, bookmarks, reading progress, continue reading, adjustable font size.
- Offline WebView reader; no network permission or remote dependencies.
- Custom gold book launcher icon.

## Build APK
1. Open this folder in Android Studio (Giraffe or newer).
2. Allow Gradle sync; install Android SDK Platform 35 if prompted.
3. Select **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
4. APK output: `app/build/outputs/apk/debug/app-debug.apk`.

Application ID: `com.hartech.khaqeishq`
Version: `1.0 (1)`

Note: The current execution environment does not include the Android SDK or Gradle, so a compiled APK could not be produced here. This is the complete Android Studio source project, not a compiled APK.


## Novel content upload (required)
The app reads the 60 original chapters from `app/src/main/assets/novel.json`.
If that file is not present in the repository, upload the supplied `novel.json` to that exact path before running the build workflow.

## GitHub Actions
Open the **Actions** tab and run **Build Android APK** (or push a source change). On success, download the `KHAK-E-ISHQ-PREMIUM-debug-apk` artifact from the workflow run.
