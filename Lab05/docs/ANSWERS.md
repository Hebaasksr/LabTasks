# Lab 5 - Answers

Device: Pixel 5 emulator, API 36. Screenshots are in `docs/screenshots/`.

## Task 1
**1.1** `onWebsiteClick`, `onCallClick`, `onCoursesClick`

**1.4**

| Button | Action | Data (Uri) | Scheme | App that opened |
|---|---|---|---|---|
| University website | `ACTION_VIEW` | `https://www.iau.edu.sa` | https | Chrome |
| Call the department | `ACTION_DIAL` | `tel:0138000000` | tel | Phone |

**1.5** A short message appeared: "No app can open this" (`6_toast_no_app.png`). No installed app handles the scheme `csc402`, so `startActivity` threw an exception, and the `catch` block handled it.

**1.6** The app closed. Logcat: `android.content.ActivityNotFoundException: No Activity found to handle Intent`

## Task 2
- **2.1** Home, Course list, Course detail
- **2.2** Course detail; it needs the course code.
- **2.3** `object Home`, `object CourseList`, `data class CourseDetail(val code: String)`

## Task 3
- **3.3** It shows CSC 231. The code was carried by `navController.navigate(CourseDetail(code))` and read with `backStackEntry.toRoute()`.
- **3.4** The Home screen. The `NavHost` handles the device Back by removing the top screen from the back stack.
- **3.5** No. It calls the lambda `onCourseClick(code)`, and `CourseApp` decides to navigate.

## Task 4
**4.2** Gmail and Drive were in the sheet. No `try / catch` is needed because the chooser is part of Android: it always opens, even when no app can receive the text.

**4.3**

| Step | What you do | Back stack (bottom to top) |
|---|---|---|
| 1 | The app opens | Home |
| 2 | Tap Browse courses | Home, CourseList |
| 3 | Tap CSC 402 | Home, CourseList, CourseDetail(CSC 402) |
| 4 | Tap the on-screen Back button | Home, CourseList |
| 5 | Tap CSC 231 | Home, CourseList, CourseDetail(CSC 231) |

**4.4** The project still compiled with Gradle, but the app crashed as soon as it started, when the `NavHost` was built. First line of the error:

`kotlinx.serialization.SerializationException: Serializer for class 'CourseDetail' is not found.`
