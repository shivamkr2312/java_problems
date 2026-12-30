# 017 — Count Positive, Negative and Zero Values

**Difficulty:** Easy

## Problem

Read n followed by n integers. Print three counts in order: positive, negative and zero. Separate counts with one space. n may be zero. For a negative n, print Invalid size. Assume all required integers are provided.

## Approach

Read and store the array. Initialise three counters to zero. Compare each entry with zero. Increase positive if the entry is above zero, negative if below zero, or zero otherwise. Each value belongs to exactly one category.

Three separate loops could count each category. One if/else chain scans only once and guarantees disjoint categories.

## Dry run

For [3, -1, 0, 8, -5], the (positive, negative, zero) counts become (1,0,0), (1,1,0), (1,1,1), (2,1,1), then (2,2,1). Print 2 2 1.

## Java code

```java
import java.util.Scanner;

public class CountNumberSigns {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Invalid size");
            sc.close();
            return;
        }

        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int positive = 0, negative = 0, zero = 0;
        for (int value : a) {
            if (value > 0) positive++;
            else if (value < 0) negative++;
            else zero++;
        }
        System.out.println(positive + " " + negative + " " + zero);
        sc.close();
    }
}
```

## Sample input

```text
5
3 -1 0 8 -5
```

## Sample output

```text
2 2 1
```

## Edge cases and tests

The slash separates input lines. Do not type it literally.

| Input | Expected output |
| --- | --- |
| `5 / 3 -1 0 8 -5` | `2 2 1` |
| `3 / 0 0 0` | `0 0 3` |
| `3 / 1 2 3` | `3 0 0` |
| `3 / -1 -2 -3` | `0 3 0` |
| `0` | `0 0 0` |
| `2 / -2147483648 2147483647` | `1 1 0` |
| `-3` | `Invalid size` |

## Complexity

Time O(n). Total additional storage O(n) for the array; counting needs O(1) extra variables.

## Run

```bash
java CountNumberSigns.java
```

Java 11+ source-file execution. Verified with OpenJDK 21 on the 7 input/output cases above.

## References

- [Oracle Java Tutorials: Arrays](https://docs.oracle.com/javase/tutorial/java/nutsandbolts/arrays.html)
- [HackerRank: Plus Minus (related ratio variant)](https://www.hackerrank.com/challenges/plus-minus/problem)
