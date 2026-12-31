# 020 — Transpose a Matrix

**Difficulty:** Easy

## Problem

Read positive dimensions r and c, then r*c signed int values in row order. Print the transpose, with c rows and r columns. Separate values by a single space without a trailing space. Print Invalid size if either dimension is not positive.

## Approach

Store the original matrix using row-first traversal. In the output, let j select an original column and let i move down each row. Printing a[i][j] in this order exchanges the row and column positions without needing another matrix.

Building a separate transpose is useful if later calculations need it, but direct column-first output avoids another r*c array.

## Dry run

For rows [1, 2, 3] and [4, 5, 6], output original column 0 as 1 4, column 1 as 2 5, and column 2 as 3 6.

## Java code

```java
import java.util.Scanner;

public class MatrixTranspose {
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

        for (int j = 0; j < c; j++) {
            for (int i = 0; i < r; i++) {
                if (i > 0) System.out.print(" ");
                System.out.print(a[i][j]);
            }
            System.out.println();
        }
        sc.close();
    }
}
```

## Sample input

```text
2 3
1 2 3
4 5 6
```

## Sample output

```text
1 4
2 5
3 6
```

## Edge cases and tests

The slash separates lines in the input and output. Do not type it literally.

| Input | Expected output |
| --- | --- |
| `2 3 / 1 2 3 / 4 5 6` | `1 4 / 2 5 / 3 6` |
| `3 1 / 7 / -2 / 0` | `7 -2 0` |
| `1 3 / 9 5 2` | `9 / 5 / 2` |
| `2 2 / 1 -2 / 3 4` | `1 3 / -2 4` |
| `1 1 / 42` | `42` |
| `0 3` | `Invalid size` |
| `2 -1` | `Invalid size` |

## Complexity

Time O(r*c); total array storage O(r*c); printing uses O(1) extra variables.

## Run

```bash
java MatrixTranspose.java
```

Java 11+ source-file execution. Verified with OpenJDK 21 on the 7 input/output cases above.

## References

- [Oracle Java Tutorials: Arrays](https://docs.oracle.com/javase/tutorial/java/nutsandbolts/arrays.html)
- [LeetCode: Transpose Matrix](https://leetcode.com/problems/transpose-matrix/)
