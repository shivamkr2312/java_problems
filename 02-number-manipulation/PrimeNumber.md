# 007 — Prime Number

Difficulty: Easy

## Problem

Read one Java int. Print true if it is prime (an integer greater than 1 with exactly two positive divisors); otherwise print false.

## Intuition

Test trial divisors from 2 onward. If n has a factor greater than its square root, the paired factor is smaller, so testing beyond the square root is unnecessary. Cast i to long before multiplying to avoid int overflow. A full loop up to n - 1 also works, but takes more iterations.

## Steps

1. Read n and initialise prime = (n >= 2).
2. Try divisors i from 2 while prime is true and i * i <= n.
3. If n % i == 0, set prime to false; the loop stops.
4. Print prime.

## Dry run

Input: `49`

| i | i * i | 49 % i | prime |
| --- | --- | --- | --- |
| 2 | 4 | 1 | true |
| 3 | 9 | 1 | true |
| 4 | 16 | 1 | true |
| 5 | 25 | 4 | true |
| 6 | 36 | 1 | true |
| 7 | 49 | 0 | false |

Output: false (7 divides 49 exactly).

## Java code and run

See [PrimeNumber.java](PrimeNumber.java). Compile using `javac PrimeNumber.java`, then `java PrimeNumber`. Enter the input values separated by whitespace and press Enter. With Java 11+, `java PrimeNumber.java` also works.

## Tests

| Input | Expected output | Case |
| --- | --- | --- |
| `49` | `false` | Perfect square |
| `29` | `true` | Prime |
| `2` | `true` | Smallest prime |
| `1` | `false` | Not prime |
| `0` | `false` | Zero |
| `-7` | `false` | Negative |
| `2147483647` | `true` | Maximum int |
| `2147395600` | `false` | Large square |

Any number below 2 is not prime. Checking the square root itself is important: 49 has factor 7. The long multiplication avoids wraparound near Integer.MAX_VALUE.

## Complexity

Worst-case time: O(sqrt(n)) for n >= 2; O(1) for n < 2. Auxiliary space: O(1).

## References and related practice

- [Cornell CS 482 - trial division](https://www.cs.cornell.edu/courses/cs482/2008sp/handouts/mrpt.pdf)
- [Dev.java - Java operators](https://dev.java/learn/language/constructs/basics/using-operators/)
- [Dev.java - control flow](https://dev.java/learn/language/constructs/basics/controlling-flow/)

Original learning solution, inspired by the problem pattern; not a copied submission.
