# Lab 1 - Answers

Device: Pixel 5 emulator, API 36. Screenshots are in `docs/screenshots/`.

## Task 2 - Project tour

| File or folder | What it is for |
|---|---|
| `AndroidManifest.xml` | Declares the app's components, permissions and entry point to the Android system |
| `MainActivity.kt` | The single Activity; its `onCreate` hands the Compose UI to the screen with `setContent` |
| `ui/theme/Color.kt, Theme.kt, Type.kt` | The colours, the theme function and the text styles used by every screen |
| `res/drawable/` | Images and vector graphics, here the launcher icon layers |
| `res/mipmap/` | Holds the launcher icon at several screen densities |
| `res/values/strings.xml` | All text the user sees, kept outside the Kotlin code |
| `build.gradle.kts` (Project) | Declares the plugins shared by all modules |
| `build.gradle.kts` (Module :app) | Configures this app: SDK levels, version, features and dependencies |
| `settings.gradle.kts` | Names the project, lists its modules and the repositories libraries come from |
| `gradle/libs.versions.toml` | The version catalogue: one place for library and plugin versions |

## Task 4 - Gradle settings

| Setting | Value | What it controls |
|---|---|---|
| namespace | `edu.iau.cshj.csc402.lab1` | The package used for generated code such as `R` |
| applicationId | `edu.iau.cshj.csc402.lab1` | The unique identity of the app on a device and on the Play Store |
| compileSdk | 37 | The Android API version the code is compiled against |
| minSdk | 24 | The oldest Android version that can install the app |
| targetSdk | 37 | The version whose behaviour changes the app accepts |
| versionCode | 1 | The internal number that tells Android which build is newer |
| versionName | 1.1 | The version text shown to users |

`androidx.material3` has no version of its own in the catalogue. The Compose BOM `2026.02.01` chooses it, and Gradle resolves it to **1.4.0**.

## Q1
In this project the real path is `app/src/main/java/edu/iau/cshj/csc402/lab1`. Android view groups files by their purpose, so it joins source folders and hides build files. The real folders follow the structure Gradle expects, which is deeper and less convenient to browse.

## Q2
The app was installed and its icon was visible, but tapping the icon did not open it. Logcat showed `java.lang.SecurityException: Permission Denial ... not exported from uid`. The launcher is a different app, so it may only start an Activity that is exported. `exported` controls whether components of other apps are allowed to start this component.

## Q3
Raising `minSdk` from 24 to 34 would block every phone older than Android 14, so many possible users could not install the app. In exchange, the newest APIs could be used without version checks or compatibility code, and there would be fewer versions to test. For a small app that needs no new API, reaching more people is worth more, so 24 is the better choice.

## Q4
With `gradlew assembleDebug`, the first build took 3 min 11 s and a build after changing only the text took 4.8 s. The first build compiled and packaged everything; the second ran only 8 of 36 tasks and reused the rest.
