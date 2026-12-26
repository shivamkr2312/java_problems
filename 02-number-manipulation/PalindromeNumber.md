# 006 — Palindrome Number

Difficulty: Easy

## Problem

Read one valid Java int and print true if its decimal representation is unchanged when read backwards, otherwise print false. Negative numbers are not palindromes because the minus sign would move to the end.

## Intuition

Keep the original value, reverse its digits in a long, then compare. The original is unchanged because only n is modified. A two-pointer string solution is another option; a half-reversal arithmetic method avoids reversing the full number, but the full-reversal approach builds directly on problem 005 and is simpler here.

## Steps

1. Read n and save original = n.
2. For positive digits, repeatedly append n % 10 to reverse and divide n by 10.
3. Check that the original was non-negative and equals reverse.
4. Print true or false.

## Dry run

Input: `1221`

| n before | Digit | Reverse after | n after |
| --- | --- | --- | --- |
| 1221 | 1 | 1 | 122 |
| 122 | 2 | 12 | 12 |
| 12 | 2 | 122 | 1 |
| 1 | 1 | 1221 | 0 |

Original 1221 equals reversed 1221. Output: true

## Java code and run

See [PalindromeNumber.java](PalindromeNumber.java). Compile in this folder using `javac PalindromeNumber.java`, then `java PalindromeNumber`. Enter an integer and press Enter. With Java 11+, `java PalindromeNumber.java` also works.

## Tests

| Input | Expected output | Case |
| --- | --- | --- |
| `1221` | `true` | Even-length palindrome |
| `123` | `false` | Not a palindrome |
| `0` | `true` | Zero |
| `-121` | `false` | Negative |
| `10` | `false` | Trailing zero |
| `2147447412` | `true` | Large palindrome |
| `2147483647` | `false` | Reverse exceeds int |
| `-2147483648` | `false` | Minimum int |

Zero is a palindrome. Negative values (including Integer.MIN_VALUE) are rejected by the comparison without taking their absolute value. For positive int values, long safely stores a reversed 10-digit result.

## Complexity

Time: O(d) for positive numbers and O(1) for zero or negative numbers. Auxiliary space: O(1).

## References and related practice

- [Dev.java - Java operators](https://dev.java/learn/language/constructs/basics/using-operators/)
- [Dev.java - control flow](https://dev.java/learn/language-basics/controlling-flow/)
- [LeetCode #9 - Palindrome Number](https://leetcode.com/problems/palindrome-number/)

Original learning solution, inspired by the problem pattern; not a copied submission.
