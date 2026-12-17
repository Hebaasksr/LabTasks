# Lab 4 - Answers

Device: Pixel 5 emulator, API 36. Screenshots are in `docs/screenshots/`.

## Task 1
- **1.1** `.MainActivity`
- **1.2** `<action android:name="android.intent.action.MAIN" />` and `<category android:name="android.intent.category.LAUNCHER" />`
- **1.3** `super.onCreate(savedInstanceState)`, then `enableEdgeToEdge()`, then `setContent { ... }`
- **1.4** The app was installed, but its icon was missing from the app drawer, so a user could not open it. After the line was restored the icon returned.

## Task 2
- **2.1** The session title, the number of students checked in, and one button.
- **2.2** The number of students checked in, and whether this student is checked in (it decides if the button is enabled).
- **2.3** `onCheckIn`

## Task 3
- **3.5** The button is enabled in the first preview and disabled in the second. The field `isCheckedIn` caused it.

## Task 4
**4.4 Trace of one tap**

| Step | What happens | Which function |
|---|---|---|
| 1 | The user taps the Button | `AttendanceScreen` |
| 2 | The lambda `onCheckIn` is called | `AttendanceScreen` reports to `AttendanceRoute` |
| 3 | `copy` creates a new state object and it is stored in `uiState` | `AttendanceRoute` |
| 4 | Compose sees the new value and recomposes with it | `AttendanceRoute` calls `AttendanceScreen` |
| 5 | The count shows 13 and the button is disabled | `AttendanceScreen` |

**4.6** Nothing changes: the count stays at 12 and the button stays enabled. Step 3 failed. The new number was calculated but never stored in `uiState`, so there was nothing to recompose.
