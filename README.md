# Whack-a-Mole

COMPX202 Assignment Two by student 20243007009.

## Run the project

Open this repository as a project in Android Studio with Android SDK 37 and JDK 21. Sync Gradle, then run the `app` configuration on an emulator or Android device running API 24 or later.

On Windows, run `gradlew.bat :app:assembleDebug :app:lintDebug` from the repository root to build and check the app. On macOS or Linux, use `./gradlew`.

## Play

Choose **Play Game** and tap the mole as it moves between the nine holes. Each round lasts 30 seconds and each mole appearance is worth one point. At the end, enter your name, choose an avatar colour, and submit your score.

The leaderboard shows the five highest scores and keeps them after the app closes. Its rows are rendered by a custom array adapter in a `ListView`.
