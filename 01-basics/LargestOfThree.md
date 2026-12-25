# 002. Largest of Three Numbers

Difficulty: Easy

## Problem

Given three integers, return the largest value. Equal values are allowed.

## Approach

Start with the first number as the maximum. Compare the second and third numbers and update the maximum if either is greater.

## Dry run

- a = 7, b = 12, c = 9.
- Start max = 7; compare 12, max = 12; compare 9, max stays 12.

## Code

[LargestOfThree.java](LargestOfThree.java)

## Test cases and edge cases

(7,12,9) → 12; (−5,−2,−8) → −2; (4,4,1) → 4.

## Complexity

Time O(1), space O(1).

## Run

```sh
javac LargestOfThree.java
java -ea LargestOfThree
```

The `-ea` option enables the assertions in the main method.
