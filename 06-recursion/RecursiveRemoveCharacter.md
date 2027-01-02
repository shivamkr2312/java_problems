# 027. Remove a Character from a String (Recursion)

Difficulty: Easy

## Problem

Two lines: first a string of 0–500 UTF-16 code units, then exactly one target Java char. Spaces are part of each line. Print the string without any occurrence of the target, keeping the order of other characters. Comparison is case-sensitive.

## Approach

Visit each character from left to right. Append it to a shared StringBuilder only if it differs from the target. Increase the index recursively until it equals the string length. Passing the same builder keeps insertion order and avoids repeatedly creating longer intermediate strings.

## Dry run

String banana, target a. Index 0 append b -> b; index 1 skip a; index 2 append n -> bn; index 3 skip a; index 4 append n -> bnn; index 5 skip a; index 6 returns. Print bnn.

## Example

Input:
```text
banana
a
```
Output:
```text
bnn
```

## Edge cases

Empty input string or all-target input prints an empty line. Case-sensitive. Spaces may be removed by using a single space as target. The target must be a single UTF-16 char; supplementary Unicode code points requiring two chars are outside this exercise.

## Alternative approach

A loop with the same builder is a production-friendly alternative. Repeated substring creation or string concatenation may copy characters many times; index traversal and a builder avoid that overhead.

## Complexity

O(n) amortized time, O(n) auxiliary call stack; output builder requires O(n) in the worst case. Length cap is a training bound.

## Test cases

Input and output are JSON-escaped here to make spaces and blank lines visible. Each expected output ends with a newline.

| Input | Expected output |
| --- | --- |
| `"banana\na\n"` | `"bnn"` |
| `"hello\nz\n"` | `"hello"` |
| `"aaaa\na\n"` | `""` |
| `"\nx\n"` | `""` |
| `"a b c\n \n"` | `"abc"` |
| `"AaAa\na\n"` | `"AA"` |
| `"abc\nxy\n"` | `"Invalid input"` |
| `"abc\n\n"` | `"Invalid input"` |
| `"  a\nb\n"` | `"  a"` |

All 9 cases verified with OpenJDK 21.

## Run

```sh
javac RecursiveRemoveCharacter.java
java RecursiveRemoveCharacter
```

## Further reading

- https://runestone.academy/ns/books/published/csjava/Unit11-Recursion/topic-11-1-recursion-day1.html
- https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/String.html
- https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/StringBuilder.html
