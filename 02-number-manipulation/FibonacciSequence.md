# 010 — Fibonacci Sequence

Difficulty: Easy

## Problem

Read an integer n and print the first n Fibonacci numbers, beginning with 0 and 1, separated by spaces. Accept 0 through 93 terms; reject other counts with the message Use 0 to 93.

## Intuition

Each new term is the sum of the previous two. Store those terms in a and b, then update both after printing their sum. Print the first two terms only when requested. This avoids repeated work from recursive calls and avoids computing F(93), which is too large for long.

## Steps

1. Read n; check that 0 <= n <= 93.
2. Set a = 0 and b = 1, then print the initial terms as needed.
3. From the third term, calculate next = a + b and print it.
4. Set a = b and b = next, continuing until n terms are printed.

## Dry run

Input: `6`

| Step | a | b | Printed |
| --- | --- | --- | --- |
| Initial | 0 | 1 | 0 1 |
| i = 2 | 1 | 1 | 1 |
| i = 3 | 1 | 2 | 2 |
| i = 4 | 2 | 3 | 3 |
| i = 5 | 3 | 5 | 5 |

Output: 0 1 1 2 3 5

## Java code and run

See [FibonacciSequence.java](FibonacciSequence.java). Compile using `javac FibonacciSequence.java`, then run `java FibonacciSequence`. Enter the input and press Enter. With Java 11+, `java FibonacciSequence.java` also works.

Sample input:

```text
6
```

Sample output:

```text
0 1 1 2 3 5
```

## Tests

| Input | Expected output | Case |
| --- | --- | --- |
| `6` | `0 1 1 2 3 5` | Typical |
| `1` | `0` | One term |
| `2` | `0 1` | Two terms |
| `0` | (empty line) | No terms |
| `-1` | `Use 0 to 93` | Invalid |
| `94` | `Use 0 to 93` | Overflow bound |
| `93` | `93 terms; see note` | Maximum |

For input 93, the exact output has all terms from F(0) = 0 through F(92) = 7540113804746346429.

For n = 0, the result is an empty line. The largest supported request has 93 terms, ending with F(92) = 7540113804746346429. The program checks the range before running.

## Complexity

Time: O(n) for n valid terms. Auxiliary space: O(1), excluding input/output storage.

## References and related practice

- [NIST DLMF - Fibonacci numbers, section 24.15(iv)](https://dlmf.nist.gov/24.15)
- [Dev.java - control flow](https://dev.java/learn/language/constructs/basics/controlling-flow/)
- [Oracle Java 17 - Scanner](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/Scanner.html)
