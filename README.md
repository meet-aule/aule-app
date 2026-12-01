# Aule App

(English | [Español](README.es.md))

**Aule is the open-source AI tutor.** This repository holds the apps for the adults around the child: a native iOS app in Swift and a native Android app in Kotlin. The device is for the child. The app is for the family, and it never becomes a second screen for the child.

## Status

Starting over, natively. Today each app shows a welcome screen and opens the tutor in the browser (`playground.meetaule.com`), which is where families use Aule now. The earlier Flutter v0 was never compiled. It is kept at the tag [`flutter-v0`](https://github.com/meet-aule/aule-app/tree/flutter-v0), and its screens and API calls are the specification to port:

1. Sign-in with an emailed code.
2. The parent's consent before anything about the child.
3. Children: add and edit.
4. Progress from reviews and skills, and notices.
5. Privacy: consents, what Aule remembers, deleting a child's data or the account.
6. Device setup: Wi-Fi over Bluetooth, and linking the device to the family.
7. Joining a session through LiveKit: listen in, or step in.

## Layout

| Path | What |
|---|---|
| `ios/` | SwiftUI, iOS 17 and later. `project.yml` is the project; XcodeGen writes `Aule.xcodeproj`, which is not kept. |
| `android/` | Kotlin and Jetpack Compose, Android 8 (API 26) and later. |
| `shared/strings/strings.json` | Every text the apps show, in Spanish (Peru, the default) and English. `tool/strings.py` writes the iOS String Catalog and the Android `strings.xml` from it. |

Both apps live in one repository because they are one product: the same screens, the same platform API (`meet-aule/aule-sw`, `contracts/`) and the same words, changed together in one pull request. Each has its own workflow, which runs only when its folder, the shared strings or the tool change.

## Build

CI builds both apps on every pull request: iOS for the simulator on macOS, Android with Gradle on Linux. To build on your own machine:

```sh
python3 tool/strings.py          # after changing shared/strings/strings.json

cd ios && xcodegen generate && open Aule.xcodeproj   # brew install xcodegen

cd android && gradle :app:assembleDebug              # JDK 17, Gradle 8.14
```

Never edit `Localizable.xcstrings` or `strings.xml` by hand: CI fails when they differ from `strings.json`.

## Identity

The app id is `com.meetaule.aule` on both platforms. Neither app backs up or shows a snapshot of a child's data: iOS covers the window in the app switcher, and Android turns off its recents screenshot and excludes everything from backup and device transfer.

## License

[Apache 2.0](LICENSE).
