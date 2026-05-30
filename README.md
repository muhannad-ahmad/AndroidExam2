# Android Exam 2 — Form Validation, Navigation & Swipeable UI

Android application for **Practical Exam: Android Development II**.

It demonstrates secure form authentication, custom back-stack handling, swipeable
tabs, a theme-mode popup menu, and Up (ancestral) navigation.

## Features

### MainActivity — Authentication & App Exit
- Email + Password `EditText` fields and a Login `Button`.
- `TextWatcher`s perform **dynamic validation**: the Login button is enabled only
  when the email is valid (`Patterns.EMAIL_ADDRESS`) and the password is at least
  six characters long.
- **Double-back-press to exit**: the first back press shows a Snackbar
  *"Press back again to exit"*; a second press within 2 seconds exits the app.
- Login navigates to `ModeActivity`.

### ModeActivity — Swipeable Tabs & Navigation
- `TabLayout` + `ViewPager2` with three swipeable tabs: **First**, **Second**, **Third**.
- **Custom back-stack behaviour**:
  - On the Second/Third tab, back returns to the First tab.
  - On the First tab, back returns to `MainActivity` (where the exit Snackbar applies).
- **Set Mode** button opens a `PopupMenu` with **Light / Night / System** options
  (wired to `AppCompatDelegate.setDefaultNightMode`).
- **Up button** (ancestral navigation) returns directly to `MainActivity`.

## Project Structure
```
AndroidExam2/
├── app/
│   └── src/main/
│       ├── java/com/example/exam2/
│       │   ├── MainActivity.java      # Auth + double-back exit
│       │   ├── ModeActivity.java      # Tabs, back-stack, popup, Up nav
│       │   ├── ModePagerAdapter.java  # ViewPager2 adapter (3 pages)
│       │   └── PageFragment.java      # Per-tab content
│       ├── res/                       # Layouts, menu, themes, icons
│       └── AndroidManifest.xml
├── build.gradle / settings.gradle
└── gradlew / gradlew.bat
```

## Build & Run
```bash
./gradlew assembleDebug      # build the debug APK
```
Or open the `AndroidExam2/` folder in Android Studio and Run on an emulator/device
(minSdk 26, targetSdk 34).
