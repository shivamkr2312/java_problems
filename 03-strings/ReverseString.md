# 012 — Reverse a String

Difficulty: Easy

## Problem

Read one ASCII line of text (letters, digits, spaces or punctuation) and print its characters in reverse order. Preserve spaces and punctuation exactly. The empty line reverses to itself.

## Intuition

Start at the last index and work back to index 0, appending each character to a StringBuilder. Unlike repeatedly concatenating immutable strings inside a loop, this builds the result with linear work. Java also offers StringBuilder.reverse(), but the loop helps practise indices.

## Steps

1. Read one full line and create an empty StringBuilder.
2. Begin at index s.length() - 1.
3. Append s.charAt(i), decrement i, and continue to index 0.
4. Print the completed reversed line.

## Dry run

Input: `Code`

| i | s.charAt(i) | Reversed so far |
| --- | --- | --- |
| 3 | e | e |
| 2 | d | ed |
| 1 | o | edo |
| 0 | C | edoC |

Output: edoC

## Java code and run

See [ReverseString.java](ReverseString.java). Compile using `javac ReverseString.java`, then run `java ReverseString`. Enter the input and press Enter. With Java 11+, `java ReverseString.java` also works.

Sample input:

```text
Code
```

Sample output:

```text
edoC
```

## Tests

| Input | Expected output | Case |
| --- | --- | --- |
| `Code` | `edoC` | Typical |
| `Hello world!` | `!dlrow olleH` | Full line |
| `a` | `a` | One char |
| (empty line) | (empty line) | Empty line |
| `[  abc]` | `[cba  ]` | Spaces kept |
| `1221` | `1221` | Palindrome |

Square brackets mark preserved spaces in the table; they are not printed.

When the input is empty, the starting index is -1 and the loop is skipped. Space characters are preserved. This exercise is defined for ASCII; charAt visits UTF-16 code units, not whole supplementary Unicode characters.

## Complexity

Time: O(n), where n is the input length. Auxiliary space: O(n) for the constructed result.

## References and related practice

- [Dev.java - String builders](https://dev.java/learn/language/constructs/numbers-strings/string-builders/)
- [Oracle Java 17 - StringBuilder](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/StringBuilder.html)
- [Oracle Java 17 - Scanner](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/Scanner.html)
