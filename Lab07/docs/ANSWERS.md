# Lab 7 - Answers

Device: Pixel 5 emulator, API 36. Screenshots are in `docs/screenshots/`.

## Task 1 - Reading the old code
- **1.1** `setContentView(R.layout.activity_rate)` turns the XML into View objects.
- **1.2** Imperative. The code finds the label and changes its text by hand with `label.text = ...`; it does not describe the screen as a result of state.
- **1.3** `addToBackStack("news")`. Without it, Back does not return to the previous Fragment; it leaves the Activity.
- **1.4**

| Old code | In this lab |
|---|---|
| `RatingBar` in XML | `StarRating`, an `AndroidView` that wraps the RatingBar |
| `RateActivity` with `findViewById` | `CourseRatingRoute` and the stateless `CourseRatingScreen` |
| `label.text = ...` | `Text("You gave ${uiState.stars} stars")`, redrawn when the state changes |
| `NewsFragment` with a WebView | `CampusNewsScreen` with `CampusWebPage` |
| FragmentTransaction and `addToBackStack` | `navController.navigate(CampusNews)` in the `NavHost` |

## Task 2 - StarRating
- **2.4** Tapping the fourth star shows "You gave 4.0 stars". Reset empties the stars and shows "You gave 0.0 stars".
- **2.5** `factory` was logged once. `update` was logged four times: 0.0 at the start, then 2.0, 3.0 and 4.0 for the three taps.
- **2.6** After Reset the text showed 0.0 but four stars stayed filled. The "state flows down" half broke; events still went up.
- **2.7** Reset changes `stars` in code, so the listener is called with `fromUser = false` and the `if` ignores it. This prevents a loop between the View and the state.
- **2.8** With `rememberSaveable` the rating was still 4.0 after rotation. With `remember` it went back to 0.0, because rotation creates the Activity again and only saved values return.

## Task 3 - Campus news
- **3.4** Without `webViewClient`, the page left the app and Chrome opened. It happened while the page was loading, before any link was tapped.
- **3.5** Without the INTERNET permission, on a fresh install, the WebView showed "Webpage not available" with `net::ERR_CACHE_MISS`.
- **3.6** `factory` runs once, so the page is loaded once. In `update`, the page would load again on recompositions and the user would lose their place.

## Task 4 - One Activity
**4.4**

| Action | Back stack (bottom to top) |
|---|---|
| The app starts | Home |
| Tap Rate CSC 402 | Home, CourseRating(CSC 402) |
| System Back | Home |
| Tap Campus news | Home, CampusNews |
| Tap the Back button | Home |

**4.5** `navigate(CampusNews)` does the work of both `replace` and `addToBackStack`: it shows the new screen and adds it to the back stack. `popBackStack()` is the matching way back.

**4.6** One Activity in the manifest; no Fragment classes and no `findViewById` in the code; `AndroidView` only in `StarRating` and `CampusWebPage`; only `CourseApp` uses `navController`.
