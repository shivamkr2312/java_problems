# 004 — Sum of Digits

Difficulty: Easy

## Problem

Read a non-negative integer and print the sum of all its decimal digits. The input is one valid Java int in the range 0 to 2,147,483,647.

## Intuition

Take one digit at a time from the right. The remainder n % 10 gives that digit, and integer division n / 10 drops it. Adding every removed digit gives the answer. A string conversion also works, but this approach needs no extra character storage.

## Steps

1. Read n; initialise sum to 0.
2. While n > 0, add n % 10 to sum.
3. Divide n by 10 to remove the digit.
4. When n is 0, print sum.

## Dry run

Input: `572`

| n before | Digit | Sum after | n after |
| --- | --- | --- | --- |
| 572 | 2 | 2 | 57 |
| 57 | 7 | 9 | 5 |
| 5 | 5 | 14 | 0 |

Output: 14

## Java code and run

See [SumOfDigits.java](SumOfDigits.java). Compile in this folder using `javac SumOfDigits.java`, then `java SumOfDigits`. Enter an integer and press Enter. With Java 11+, `java SumOfDigits.java` also works.

## Tests

| Input | Expected output | Case |
| --- | --- | --- |
| `572` | `14` | Typical |
| `0` | `0` | Zero |
| `1002` | `3` | Internal zeroes |
| `9` | `9` | Single digit |
| `2147483647` | `46` | Maximum int |

For 0 the loop does not run, so sum remains 0. The sum cannot overflow for a non-negative int; at most 10 digits contribute at most 9 each. Negative or malformed input is outside this beginner exercise's contract.

## Complexity

Time: O(d), where d is the number of digits; O(1) for zero. Auxiliary space: O(1).

## References and related practice

- [Dev.java - Java operators](https://dev.java/learn/language/constructs/basics/using-operators/)
- [Dev.java - control flow](https://dev.java/learn/language-basics/controlling-flow/)
- [Oracle Java 17 - Scanner](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/Scanner.html)
- [University of Illinois - digit-sum exercise (recursive variant)](https://courses.grainger.illinois.edu/cs277/sp2024/labs/lab-recursion/)

Original learning solution, inspired by the problem pattern; not a copied submission.
