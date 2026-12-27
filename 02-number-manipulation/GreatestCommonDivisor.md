# 008 — Greatest Common Divisor

Difficulty: Easy

## Problem

Read two non-negative Java int values a and b. Print their greatest common divisor (GCD), also called HCF. For this exercise use GCD(0, 0) = 0 by convention.

## Intuition

Use Euclid's algorithm: the common divisors of a and b are exactly the common divisors of b and the remainder a % b. Replacing the pair with these smaller numbers keeps the GCD unchanged. When the second number is zero, the first is the answer. This is faster than checking every possible common divisor.

## Steps

1. Read a and b.
2. While b is non-zero, compute remainder = a % b.
3. Set a to b and b to remainder.
4. Print a when b becomes zero.

## Dry run

Input: `48 18`

| a | b | a % b | Next pair |
| --- | --- | --- | --- |
| 48 | 18 | 12 | 18, 12 |
| 18 | 12 | 6 | 12, 6 |
| 12 | 6 | 0 | 6, 0 |

Output: 6

## Java code and run

See [GreatestCommonDivisor.java](GreatestCommonDivisor.java). Compile using `javac GreatestCommonDivisor.java`, then `java GreatestCommonDivisor`. Enter the input values separated by whitespace and press Enter. With Java 11+, `java GreatestCommonDivisor.java` also works.

## Tests

| Input | Expected output | Case |
| --- | --- | --- |
| `48 18` | `6` | Typical |
| `18 48` | `6` | Reversed |
| `17 13` | `1` | Coprime |
| `24 24` | `24` | Equal |
| `0 25` | `25` | First zero |
| `25 0` | `25` | Second zero |
| `0 0` | `0` | Convention |

The order of a and b does not matter. If exactly one input is zero, the other is the result; if both are zero, this program returns 0. Negative inputs are outside the contract.

## Complexity

Time: O(log(min(a, b) + 1)) for positive operands; O(1) when either is zero. Auxiliary space: O(1).

## References and related practice

- [NIST DADS - Euclid's algorithm](https://xlinux.nist.gov/dads/HTML/euclidalgo.html)
- [Dev.java - Java operators](https://dev.java/learn/language/constructs/basics/using-operators/)
- [Dev.java - control flow](https://dev.java/learn/language/constructs/basics/controlling-flow/)

Original learning solution, inspired by the problem pattern; not a copied submission.
