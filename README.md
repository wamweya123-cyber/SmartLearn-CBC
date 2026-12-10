# SmartLearn CBC – Android foundation

Native Android starter project for Grades 1–6, English-first with a Kiswahili-ready interface.

## Included in this foundation
- Kotlin + Jetpack Compose app shell
- Home screen and learner profile selection
- Add learner profiles for Grades 1–6
- Parent dashboard entry point (explicitly marked as not yet secured)
- English / Kiswahili interface toggle for the initial shell
- GitHub Actions workflow to build a debug APK

## Important current limitations
This is the first UI foundation, not the completed learning app.
- Learner profiles are currently in-memory and reset when the app process is restarted.
- Parent PIN protection is not implemented yet.
- Room persistence, encrypted answer keys, lessons, tests, downloads, and synchronisation are planned next.
- No CBC lesson content is included yet; topics must be checked against the correct KICD curriculum designs before publishing.

## Build
Requires JDK 17 and Gradle 8.9:
```bash
gradle assembleDebug
```
APK output:
`app/build/outputs/apk/debug/app-debug.apk`

The GitHub Actions workflow at `.github/workflows/android-build.yml` builds the APK on pushes to `main` and can also be started manually.
