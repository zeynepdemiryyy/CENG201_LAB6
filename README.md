# CENG 201 – Lab 6: Browser History and Recursion

## Student Information

- **Name:** SAFİYE ZEYNEP DEMİRYÜLEK
- **Student ID:** 240440010
- **Date:** 23/11/2026

## Project Structure

```text
CENG201_LAB6/
├── README.md
├── .gitignore
├── ANALYSIS_AND_HOMEWORK.md
├── Exercise1/
│   ├── Node.java
│   ├── Stack.java
│   ├── BrowserHistory.java
│   └── BrowserDemo.java
└── Exercise2/
    └── ReverseArray.java
```

## Exercise 1 – Browser History Management

The browser uses two linked-list stacks. `backStack` stores pages visited before the current page; `forwardStack` stores pages that can be reached with Forward after navigating Back. Visiting a new URL clears the forward stack because the old forward path is no longer valid.

### Compile and run

```bash
cd Exercise1
javac Node.java Stack.java BrowserHistory.java BrowserDemo.java
java BrowserDemo
```

### Expected output

```text
Visited: google.com
Visited: youtube.com
Went back to: google.com
Went forward to: youtube.com
Went back to: google.com
Visited: Facebook.com
Visited: stackoverflow.com

Current page: stackoverflow.com
Back stack (top -> bottom): Facebook.com -> google.com
Forward stack (top -> bottom): (empty)
```

### Complexity summary

- Stack `push`, `pop`, and `peek`: O(1).
- `visit`: worst-case O(n), because clearing the forward stack may pop n pages.
- `goBack` and `goForward`: O(1), because each performs a constant number of stack operations.

The detailed state trace, complexity reasoning, and Homework A/B/C answers are in `ANALYSIS_AND_HOMEWORK.md`.

## Exercise 2 – Reverse an Array Using Recursion

`reverseArray` swaps the left and right elements, then recursively processes the smaller inner range. It uses no loop and no auxiliary array.

### Compile and run

```bash
cd Exercise2
javac ReverseArray.java
java ReverseArray
```

### Expected output

```text
Original array: [10, 20, 30, 40, 50]
Reversed array: [50, 40, 30, 20, 10]
```

### Complexity

For n elements, there are approximately n/2 recursive calls, so time complexity is O(n). The recursion call stack has depth O(n), so auxiliary space complexity is O(n). The reversal itself is in-place and uses O(1) extra array storage; the recursive call stack is the O(n) auxiliary space.

## Git and GitHub Submission

Run these commands from the project root after creating an empty GitHub repository named `CENG201_LAB6`:

```bash
git init
git checkout -b lab6-analysis-recursion

git add Exercise1
git commit -m "feat: implement browser history with two stacks"

git add Exercise2
git commit -m "feat: implement recursive in-place array reversal"

git add README.md ANALYSIS_AND_HOMEWORK.md .gitignore
git commit -m "docs: add lab 6 analysis and homework"

git remote add origin https://github.com/zeynepdemiryyy/CENG201_LAB6.git
git push -u origin lab6-analysis-recursion
git status
```

## Common Grading Pitfalls

1. **Forward history after a new visit:** `visit()` must clear `forwardStack`; otherwise stale pages can incorrectly be revisited.
2. **Stack complexity:** linked-list `push`, `pop`, and `peek` are O(1), but `visit()` is worst-case O(n) because clearing forward history is linear.
3. **Recursive reversal constraints:** do not use a loop or an extra array; stop at `left >= right` and recursively move inward.
