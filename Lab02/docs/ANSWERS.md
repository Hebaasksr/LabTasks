# Lab 2 - Answers

Part A was compiled and run with `kotlinc`. Device: Pixel 5 emulator, API 36. Screenshots are in `docs/screenshots/`.

## Part A console output (Tasks 1-4)

```text
CSC 402 has 28 students enrolled (3 credit hours).
CSC 402 has 30 students enrolled (3 credit hours).
University name length: 38

----------------------------------------
CSC 402 Lab 2
----------------------------------------
Welcome to CSC 402, Sara!
Welcome to CSC 311, Omar!
Positional arguments: 92.5
Named arguments: 92.5

Mark 97 -> A+ (Pass)
Mark 88 -> B+ (Pass)
Mark 74 -> C (Pass)
Mark 61 -> D (Pass)
Mark 45 -> F (Fail)
Mark 130 -> Invalid (Fail)

19
null
no nickname set
Team: Team Falcon (11 characters)
Team not registered yet
```

## Q1
Only `studentsEnrolled` is a `var`, because students can join or leave. The other four never change after they are set, so they are `val`. The compiler error is: `error: 'val' cannot be reassigned.`

## Q2
`finalMark(80.0, 95.0, 90.0)` does not say which number is the project and which is the exam, and swapping two of them still compiles. `finalMark(quizzes = 80.0, project = 95.0, finalExam = 90.0)` shows the meaning at the call itself.

## Q3
`status` should check the valid range first and use three branches: `when (mark) { !in 0..100 -> "Invalid"; in 60..100 -> "Pass"; else -> "Fail" }`. Then a mark of 130 is reported as Invalid in both columns.

## Q4
`!!` threw `NullPointerException` on the line `println(nickname!!)`. It tells the compiler to stop checking for null, so a mistake becomes a crash for the user. `?.`, `?:` and `let` make the code handle the missing value instead.

## Q5
No. The original entry still has 3 credits; `copy(credits = 4)` returned a new object. The properties are `val`, so an existing object cannot change, and other code that uses the same list is not affected by surprise.

## Q6
With `var count = 0`, tapping + three times left the number at 0. A plain variable is not **state**, so Compose does not know it changed and never starts a **recomposition**; the screen keeps the old value. `mutableStateOf` makes Compose watch the value, and `remember` keeps that same state object between recompositions so it is not reset to 0 each time the function runs.

## Q7
`LazyColumn` composes only the rows that are visible, plus a few around them. A `Column` with `verticalScroll` would create all two hundred rows at once, which costs time and memory for rows nobody is looking at.

## Q8
The summary strip counts the tasks in the list owned by the parent. If `TaskRow` kept its own `isDone`, ticking a row would change only that private copy, so Done and Open would keep their old numbers. The row reports the tap with `onToggle`, the list changes, and both the row and the strip are redrawn from the same data.
