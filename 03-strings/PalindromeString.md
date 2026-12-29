# 013 — Palindrome String

**Difficulty:** Easy

## Problem

Read one line of ASCII text. Print Palindrome if the text reads the same from left to right and right to left; otherwise print Not a palindrome. Case, spaces and punctuation count. The empty line is a palindrome.

## Approach

Use two indexes, left = 0 and right = length - 1. Compare the characters. If they differ, set the flag to false and stop. Otherwise move both indexes inward. When the indexes meet or cross, all mirrored pairs have matched.

Reversing the text and comparing would also work, but would store an additional O(n) characters. This approach needs only indexes and a flag.

## Dry run

For radar: compare index 0 (r) with index 4 (r), then index 1 (a) with index 3 (a). The middle d requires no comparison. The flag stays true.

## Java code

```java
import java.util.Scanner;

public class PalindromeString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();
        int left = 0, right = text.length() - 1;
        boolean palindrome = true;

        while (left < right) {
            if (text.charAt(left) != text.charAt(right)) {
                palindrome = false;
                break;
            }
            left++;
            right--;
        }

        if (palindrome) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not a palindrome");
        }
        sc.close();
    }
}
```

## Sample input

```text
radar
```

## Sample output

```text
Palindrome
```

## Edge cases and tests

In the table, `·` means a space, `\t` means a tab, `/` separates input lines, and `(empty)` means submit a blank line. These symbols are only for readability.

| Input | Expected output |
| --- | --- |
| `radar` | `Palindrome` |
| `hello` | `Not a palindrome` |
| `abba` | `Palindrome` |
| `a` | `Palindrome` |
| `(empty)` | `Palindrome` |
| `Racecar` | `Not a palindrome` |
| `a·b·a` | `Palindrome` |
| `a!a` | `Palindrome` |

## Complexity

Time O(n) in the worst case (at most n/2 comparisons); extra space O(1), excluding input storage.

## Run

```bash
java PalindromeString.java
```

Java 11+ source-file execution. Verified with OpenJDK 21 on the 8 input/output cases above.

## References

- [LeetCode: Valid Palindrome (related variant, different rules)](https://leetcode.com/problems/valid-palindrome/)
- [Oracle Java 21 String](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/String.html)
