# 025. Count Even Array Elements (Recursion)

Difficulty: Easy

## Problem

An integer n (0–500), followed by n signed 32-bit integers. Print the number of even elements. Zero and negative even numbers count.

## Approach

At index i, recursively count even elements to its right. Add one if a[i] is even. At index n, no elements remain, so return zero. The index increases by one on every call.

## Dry run

Input array [3, -2, 0, 7]. countEven(a, 4) returns 0; index 3 returns 0 (7 odd); index 2 returns 1 (0 even); index 1 returns 2 (-2 even); index 0 returns 2 (3 odd).

## Example

Input:
```text
4
3 -2 0 7
```
Output:
```text
2
```

## Edge cases

Empty array returns 0. Zero counts as even. Negative even integers count normally. Invalid lengths return Invalid size. Input tokens must be valid integers.

## Alternative approach

A loop would count using constant extra space; recursion illustrates combining a result with the current element. Prefer a loop for large arrays.

## Complexity

O(n) time, O(n) auxiliary call-stack space, excluding the input array. The 500-item cap is a training bound, not a universal stack guarantee.

## Test cases

Input and output are JSON-escaped here to make spaces and blank lines visible. Each expected output ends with a newline.

| Input | Expected output |
| --- | --- |
| `"4\n3 -2 0 7\n"` | `"2"` |
| `"0\n"` | `"0"` |
| `"1\n-2147483648\n"` | `"1"` |
| `"5\n1 3 5 -7 9\n"` | `"0"` |
| `"5\n2 -4 0 6 8\n"` | `"5"` |
| `"-1\n"` | `"Invalid size"` |
| `"501\n"` | `"Invalid size"` |

All 7 cases verified with OpenJDK 21.

## Run

```sh
javac RecursiveEvenCount.java
java RecursiveEvenCount
```

## Further reading

- https://runestone.academy/ns/books/published/csjava/Unit11-Recursion/topic-11-1-recursion-day1.html
- https://docs.oracle.com/javase/tutorial/java/nutsandbolts/arrays.html
