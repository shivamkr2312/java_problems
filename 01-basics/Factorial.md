# 003. Factorial of a Number

Difficulty: Easy

## Problem

Calculate n! for an integer n from 0 to 20. By definition, 0! = 1.

## Approach

Start result at 1 and multiply by every integer from 2 to n. A Java long can hold 20!, but not 21!, so reject inputs outside the supported range.

## Dry run

- n = 5: result = 1 → 2 → 6 → 24 → 120.

## Code

[Factorial.java](Factorial.java)

## Test cases and edge cases

0 → 1; 1 → 1; 5 → 120; 20 → 2432902008176640000; −1 or 21 → invalid input.

## Complexity

Time O(n), space O(1).

## Run

```sh
javac Factorial.java
java -ea Factorial
```

The `-ea` option enables the assertions in the main method.
