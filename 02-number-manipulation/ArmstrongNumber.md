# 009 — Armstrong Number

Difficulty: Easy

## Problem

Read one non-negative Java int n. Print true if n equals the sum of each of its decimal digits raised to the number of digits, or false otherwise. For example, 153 = 1^3 + 5^3 + 3^3. Zero has one digit.

## Intuition

Count digits using integer division as in the [Sum of Digits](SumOfDigits.md) problem. Then take each digit from the original value, multiply it by itself the required number of times starting from 1, and add to the sum. Use do-while so zero is processed once, and long for powers and sum to avoid overflow.

## Steps

1. Read n; copy it to temp; count digits using a do-while loop.
2. Restore temp = n and initialise sum to 0.
3. For each digit temp % 10, compute its power with a for loop and add it.
4. Remove the digit, repeat until temp is 0, and print sum == n.

## Dry run

Input: `153`

| temp | Digit | Digit^3 | Sum |
| --- | --- | --- | --- |
| 153 | 3 | 27 | 27 |
| 15 | 5 | 125 | 152 |
| 1 | 1 | 1 | 153 |

Three digits. Sum 153 equals input: true.

## Java code and run

See [ArmstrongNumber.java](ArmstrongNumber.java). Compile using `javac ArmstrongNumber.java`, then `java ArmstrongNumber`. Enter the input values separated by whitespace and press Enter. With Java 11+, `java ArmstrongNumber.java` also works.

## Tests

| Input | Expected output | Case |
| --- | --- | --- |
| `153` | `true` | Three digits |
| `9474` | `true` | Four digits |
| `407` | `true` | Contains zero |
| `0` | `true` | Zero |
| `9` | `true` | One digit |
| `10` | `false` | Not Armstrong |
| `4150` | `false` | Not fourth powers |
| `2147483647` | `false` | Maximum int |

Every non-negative single-digit number is Armstrong, including 0. The exponent is the number of digits, not always 3. At most 10 decimal digits of a Java int yield a sum bounded by 10 * 9^10, which fits in long. Negatives are outside the contract.

## Complexity

Time: O(d^2), where d is digit count (d digits, d multiplications each). Auxiliary space: O(1).

## References and related practice

- [OEIS A005188 - Armstrong numbers](https://oeis.org/A005188)
- [Michigan Tech - three-digit Armstrong exercise](https://pages.mtu.edu/~shene/COURSES/cs201/NOTES/chap04/arms.html)
- [Dev.java - control flow](https://dev.java/learn/language/constructs/basics/controlling-flow/)

Original learning solution, inspired by the problem pattern; not a copied submission.
