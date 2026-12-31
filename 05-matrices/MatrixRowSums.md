# 019 — Row Sums of a Matrix

**Difficulty:** Easy

## Problem

Read positive row and column counts r and c, followed by r*c signed int values in row order. Print the sum of each row, one per line. If either dimension is zero or negative, print Invalid size. Assume the required integers are provided.

## Approach

Store the matrix in int[][] a using nested loops. For each row, reset a long sum to zero; then add every column value in that row. Print the sum before starting the next row.

A long accumulator avoids int overflow. Resetting it inside the outer loop prevents earlier row values from affecting later totals.

## Dry run

For rows [2, 5, -1] and [4, 0, 3], the first row totals 6 and the second totals 7. Print 6, then 7 on a new line.

## Java code

```java
import java.util.Scanner;

public class MatrixRowSums {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int r = sc.nextInt(), c = sc.nextInt();
        if (r <= 0 || c <= 0) {
            System.out.println("Invalid size");
            sc.close();
            return;
        }
        int[][] a = new int[r][c];
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                a[i][j] = sc.nextInt();

        for (int i = 0; i < r; i++) {
            long sum = 0;
            for (int j = 0; j < c; j++)
                sum += a[i][j];
            System.out.println(sum);
        }
        sc.close();
    }
}
```

## Sample input

```text
2 3
2 5 -1
4 0 3
```

## Sample output

```text
6
7
```

## Edge cases and tests

The slash separates lines in the input and output. Do not type it literally.

| Input | Expected output |
| --- | --- |
| `2 3 / 2 5 -1 / 4 0 3` | `6 / 7` |
| `1 1 / -5` | `-5` |
| `3 1 / 1 / 0 / -2` | `1 / 0 / -2` |
| `1 2 / 2147483647 2147483647` | `4294967294` |
| `2 2 / 0 0 / 0 0` | `0 / 0` |
| `0 2` | `Invalid size` |
| `1 -3` | `Invalid size` |

## Complexity

Time O(r*c); total array storage O(r*c); summation needs O(1) extra variables.

## Run

```bash
java MatrixRowSums.java
```

Java 11+ source-file execution. Verified with OpenJDK 21 on the 7 input/output cases above.

## References

- [Oracle Java Tutorials: Arrays](https://docs.oracle.com/javase/tutorial/java/nutsandbolts/arrays.html)
- [LeetCode: Richest Customer Wealth (related row-sum variant)](https://leetcode.com/problems/richest-customer-wealth/)
