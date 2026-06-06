# Spec: Fitness Tracker App Homework

## Objective
Build an Android Studio project in Java for the Lab 5 homework in [`Lab5.pdf`](../Lab5.pdf) that demonstrates Android background work patterns and a modern app structure.

The app simulates a quest-themed fitness tracker with:
- step tracking using simulated data
- persistent storage with Room
- background, foreground, and bound services
- `AsyncTask` for homework-required background calculation
- coroutines interoperability for asynchronous bound-service access
- Gemini API integration for workout suggestions and encouragement
- Wear OS sync structure for sharing steps, calories, points, milestones, and progress data

Success means the project opens in Android Studio, builds with current Android libraries, uses a clear package structure, and implements the homework features with separated files instead of a single-file app.

## Assumptions
1. The deliverable is source code only; screenshots and demo video are outside code scope.
2. Wear OS sync structure means Android phone app code that prepares and sends fitness data to a wearable layer, not a full separate watch app UI.
3. Gemini integration should be implemented through a repository/client layer with safe placeholder API key configuration.
4. The project should target recent stable Android SDK and AndroidX libraries available in a standard current Android Studio setup.
5. Because the homework explicitly requests `AsyncTask`, the app will include it for the calorie/points calculation even though it is deprecated in modern Android; the rest of the architecture will use current libraries where possible.

## Tech Stack
- Language: Java 17 for Android source
- Build: Gradle with Android Gradle Plugin 8.x
- UI: Android Views + Material Components
- Architecture: simple MVVM-style separation with repositories and service helpers
- Local persistence: Room
- Concurrency:
  - `AsyncTask` for homework-specific calculation
  - Kotlin coroutines runtime dependency for asynchronous service interaction from Java via callback bridge
- Networking: Retrofit + Gson converter + OkHttp logging interceptor
- Background/Wear sync: Google Play Services Wearable API
- Notifications: AndroidX core notification APIs

## Commands
- Build debug APK: `gradlew.bat assembleDebug`
- Run unit tests: `gradlew.bat test`
- Run instrumented tests: `gradlew.bat connectedAndroidTest`
- Lint: `gradlew.bat lint`

## Project Structure
```text
code/
├── settings.gradle
├── build.gradle
├── gradle.properties
├── app/
│   ├── build.gradle
│   ├── proguard-rules.pro
│   └── src/
│       ├── main/
│       │   ├── AndroidManifest.xml
│       │   ├── java/com/example/fitnesstracker/
│       │   │   ├── ui/
│       │   │   │   ├── main/
│       │   │   │   ├── adapter/
│       │   │   │   └── state/
│       │   │   ├── data/
│       │   │   │   ├── db/
│       │   │   │   ├── entity/
│       │   │   │   ├── dao/
│       │   │   │   ├── model/
│       │   │   │   └── repository/
│       │   │   ├── service/
│       │   │   ├── gemini/
│       │   │   ├── wearable/
│       │   │   ├── task/
│       │   │   ├── util/
│       │   │   └── worker/
│       │   └── res/
│       │       ├── layout/
│       │       ├── drawable/
│       │       ├── values/
│       │       ├── values-night/
│       │       └── mipmap-*/
│       ├── test/
│       └── androidTest/
└── SPEC.md
```

## Code Style
- Keep Activities thin.
- Put persistence and network access in repositories.
- Keep each service in its own class.
- Use immutable models where practical.
- Use descriptive names aligned with feature intent.

Example:
```java
public final class FitnessSummary {
    private final int steps;
    private final double calories;
    private final int points;

    public FitnessSummary(int steps, double calories, int points) {
        this.steps = steps;
        this.calories = calories;
        this.points = points;
    }

    public int getSteps() {
        return steps;
    }
}
```

## Testing Strategy
- Unit tests in `app/src/test/`
- Instrumented tests in `app/src/androidTest/`
- Verify:
  - Room DAO insert/query behavior
  - calorie and points calculation logic
  - milestone badge logic
  - Gemini request mapping
- Build verification:
  - project sync succeeds
  - `assembleDebug` succeeds

## Boundaries
- Always:
  - use Java source for Android app logic
  - keep files separated by concern
  - use Room for persistence
  - implement all three service types
  - include `AsyncTask` and coroutine-based async interaction because homework requires both
- Ask first:
  - replacing Java UI with Jetpack Compose
  - removing `AsyncTask` requirement
  - implementing a full standalone Wear OS app module
- Never:
  - hardcode a real Gemini API key
  - collapse the app into a single file
  - remove required homework features for convenience

## Success Criteria
- Android Studio can open the project in [`code/`](.)
- The app is written in Java and organized into multiple packages
- Main screen shows quest-themed fitness dashboard with progress, badges, and controls
- Background service simulates steps and persists them in Room
- Foreground service shows ongoing notification with live steps and motivation
- Bound service returns current stats asynchronously to the Activity
- `AsyncTask` calculates calories and points from current steps
- Coroutine-based bridge is used for async bound-service interaction
- Gemini integration accepts step/calorie/point input and returns suggestion + encouragement
- Wear sync layer packages and sends progress data through the Wearable API

## Open Questions
- None. Scope was confirmed as full homework implementation, excluding demo video generation.