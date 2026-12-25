# 001. Even or Odd

Difficulty: Easy

## Problem

Given an integer n, determine whether it is even or odd.

## Approach

An even number is divisible by 2. Use the remainder operator (%): if the remainder is zero, the number is even; otherwise it is odd.

## Dry run

- n = -7: -7 % 2 = -1, so the result is odd.
- n = 12: 12 % 2 = 0, so the result is even.

## Code

[EvenOdd.java](EvenOdd.java)

## Test cases and edge cases

0 → even; -7 → odd; 12 → even; -4 → even.

## Complexity

Time O(1), space O(1).

## Run

```sh
javac EvenOdd.java
java -ea EvenOdd
```

The `-ea` option enables the assertions in the main method.
