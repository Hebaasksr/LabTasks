# Lab 3 - Answers

Device: Pixel 5 emulator, API 36. Screenshots are in `docs/screenshots/`.

## Q1 - Arrangement and alignment
In a `Column`, `verticalArrangement` works on the main axis and decides the space between the children. In a `Row`, the vertical direction is the cross axis, so `verticalAlignment` decides where each child sits within the row's height. If the outer `Column` became a `Row`, the header, divider, email and city would be placed side by side and squeezed, and `verticalArrangement` would not compile because `Row` has no such parameter.

## Q2 - Modifier order
Result 1 is Chain B, Result 2 is Chain A, Result 3 is Chain C (`04_order_puzzle.png`).

Modifiers apply from the outside in. All three chains describe the same `Text` in the composition phase. In layout, `padding` reduces the space given to whatever comes after it. In drawing, `background` fills the size it has at its own position in the chain. In Chain A the background is outside the padding, so the colour covers the padded area. In Chain B the padding is outside, so a clear gap stays around the colour. In Chain C `clip` comes first, so the colour is drawn inside rounded corners.

**Tap targets.** With `.clickable{}.padding(16.dp)` a tap in the padded area was received. With `.padding(16.dp).clickable{}` the same tap did nothing, and only the text itself responded.

## Q3 - Why composables return Unit
A composable does not build and return a view object. It describes the UI to the Compose runtime, which records it in the composition and can call the function again when the data changes. This is the job of the Compose runtime layer, below Compose UI and Material 3.

## Task 5 - Status dot
The dot uses `tertiary`, because `primary` is already the colour of the avatar behind it and the dot would be hard to see.

## Q4 - Dark mode
Nothing broke, because every colour is a role from the theme and each role has a dark value. As a test, the name was given the fixed colour `0xFF08091A`. In dark mode it became almost invisible on the dark card (`07_dark_hard_coded_colour.png`), while the other texts stayed readable.

## Q5 - innerPadding
`innerPadding` is the space taken by the Scaffold's bars. When it is ignored, the content starts under the top bar and the top of the card is hidden (`08_inner_padding_ignored.png` and `08_inner_padding_applied.png`). Scaffold cannot apply it itself because it does not know how the content should use it: a fixed column needs normal padding, while a list or a full-screen image may need to scroll or draw behind the bars.

## Q6 - Team theme
The source colour is NEXA purple `0xFF6133E0`, the main colour of the team project, so the app is recognised as part of it. The card did not change because of two earlier decisions: it uses only `MaterialTheme.colorScheme` roles (Task 5) and only `MaterialTheme.typography` styles (Task 6).

| Colour | Why |
|---|---|
| Primary `0xFF6133E0` | The team's brand colour, used for the most important elements |
| Secondary and tertiary `0xFF11B5C2` | The team's teal, clearly different from purple for small accents |
| Background `0xFFF5F3FA` / `0xFF08091A` | A soft lavender in light mode and the team's navy in dark mode |
| Card `0xFFEAE6F5` / `0xFF24284D` | Separates a card from the background without a border |
| Secondary text `0xFF5A5F7A` / `0xFFC9C5DC` | Quieter than the name, with contrast of 5.1:1 and 8.4:1 on the card |

Dynamic colour is off so the wallpaper of a phone cannot replace the team's colours.
