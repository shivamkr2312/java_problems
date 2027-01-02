# 026. Check Nondecreasing Array (Recursion)

Difficulty: Easy

## Problem

An integer n (0–500), followed by n signed 32-bit integers. Print Sorted if values never decrease, otherwise Not sorted. Equal neighbours are allowed.

## Approach

Compare the current element with the next. If the current one is greater, stop with false. Otherwise recursively check the suffix. With fewer than two elements left, return true.

## Dry run

Array [-3, 2, 2, 1]. At index 0, -3 <= 2; at index 1, 2 <= 2; at index 2, 2 > 1, so return false. Calls above it return false, and main prints Not sorted.

## Example

Input:
```text
4
-3 2 2 1
```
Output:
```text
Not sorted
```

## Edge cases

Empty or one-element arrays are sorted. Duplicates are allowed; descending pairs are not. Invalid sizes are rejected. Input tokens must be valid integers.

## Alternative approach

An iterative scan is equally fast and uses constant auxiliary space. Sorting first is incorrect because it changes the original order and hides any inversion.

## Complexity

O(n) worst-case time and O(n) auxiliary stack space; the first decreasing pair allows early return. The 500-item cap is a training bound.

## Test cases

Input and output are JSON-escaped here to make spaces and blank lines visible. Each expected output ends with a newline.

| Input | Expected output |
| --- | --- |
| `"4\n-3 2 2 1\n"` | `"Not sorted"` |
| `"0\n"` | `"Sorted"` |
| `"1\n10\n"` | `"Sorted"` |
| `"5\n-5 -3 0 0 9\n"` | `"Sorted"` |
| `"4\n5 4 3 2\n"` | `"Not sorted"` |
| `"2\n2147483647 -2147483648\n"` | `"Not sorted"` |
| `"3\n4 4 4\n"` | `"Sorted"` |
| `"501\n"` | `"Invalid size"` |

All 8 cases verified with OpenJDK 21.

## Run

```sh
javac RecursiveSortedArray.java
java RecursiveSortedArray
```

## Further reading

- https://runestone.academy/ns/books/published/csjava/Unit11-Recursion/topic-11-1-recursion-day1.html
- https://docs.oracle.com/javase/tutorial/java/nutsandbolts/arrays.html
