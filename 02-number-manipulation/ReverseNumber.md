# 005 — Reverse a Number

Difficulty: Easy

## Problem

Read a non-negative Java int and print the integer formed by its decimal digits in reverse order. Ignore leading zeroes in the reversed result. Return the full reversed value using long, not a restricted 32-bit result.

## Intuition

Each iteration removes the rightmost digit. Multiplying the current result by 10 opens a new units place, and adding the digit fills it. A string-based reversal would allocate a sequence of characters; arithmetic needs only numeric variables. Use long to avoid overflow when the reversed value exceeds int capacity.

## Steps

1. Read n; initialise reverse to 0 (long).
2. While n > 0, calculate reverse * 10 + n % 10.
3. Remove the last digit by dividing n by 10.
4. Print reverse.

## Dry run

Input: `1203`

| n before | Digit | Reverse after | n after |
| --- | --- | --- | --- |
| 1203 | 3 | 3 | 120 |
| 120 | 0 | 30 | 12 |
| 12 | 2 | 302 | 1 |
| 1 | 1 | 3021 | 0 |

Output: 3021

## Java code and run

See [ReverseNumber.java](ReverseNumber.java). Compile in this folder using `javac ReverseNumber.java`, then `java ReverseNumber`. Enter an integer and press Enter. With Java 11+, `java ReverseNumber.java` also works.

## Tests

| Input | Expected output | Case |
| --- | --- | --- |
| `1203` | `3021` | Typical |
| `1200` | `21` | Trailing zeroes |
| `0` | `0` | Zero |
| `7` | `7` | Single digit |
| `2147483647` | `7463847412` | Needs long |

Trailing zeroes become leading zeroes and have no effect on the numeric result. The largest possible reversal has at most 10 decimal digits and fits in long. Negative or malformed input is outside the contract.

## Complexity

Time: O(d), where d is the number of digits; O(1) for zero. Auxiliary space: O(1).

## References and related practice

- [Dev.java - Java operators](https://dev.java/learn/language/constructs/basics/using-operators/)
- [Dev.java - control flow](https://dev.java/learn/language-basics/controlling-flow/)
- [LeetCode #7 - Reverse Integer (different overflow contract)](https://leetcode.com/problems/reverse-integer/)

Original learning solution, inspired by the problem pattern; not a copied submission.
