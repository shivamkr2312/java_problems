# 021 — Diagonal Difference

**Difficulty:** Easy

## Problem

Read a positive integer n followed by n*n signed int values of a square matrix in row order. Print the absolute difference between its two diagonal sums. Print Invalid size for n <= 0.

## Approach

Store the square matrix. At row i, the main diagonal entry is a[i][i]; the opposite diagonal entry is a[i][n-1-i]. Add both into separate long accumulators and print Math.abs(main - other).

Using row and column equality checks for every cell would also identify both diagonals, but once the matrix is loaded, direct indexing needs only n iterations.

## Dry run

For rows [1, 2, 3], [4, 5, 6], [7, 8, 0], the main diagonal totals 6, the other totals 15. Their absolute difference is 9. The centre 5 belongs to both sums.

## Java code

```java
import java.util.Scanner;

public class MatrixDiagonalDifference {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Invalid size");
            sc.close();
            return;
        }
        int[][] a = new int[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                a[i][j] = sc.nextInt();

        long main = 0, other = 0;
        for (int i = 0; i < n; i++) {
            main += a[i][i];
            other += a[i][n - 1 - i];
        }

        System.out.println(Math.abs(main - other));
        sc.close();
    }
}
```

## Sample input

```text
3
1 2 3
4 5 6
7 8 0
```

## Sample output

```text
9
```

## Edge cases and tests

The slash separates lines in the input and output. Do not type it literally.

| Input | Expected output |
| --- | --- |
| `3 / 1 2 3 / 4 5 6 / 7 8 0` | `9` |
| `1 / -10` | `0` |
| `2 / 1 2 / 3 4` | `0` |
| `2 / -4 1 / 2 -3` | `10` |
| `2 / 2147483647 -2147483648 / -2147483648 2147483647` | `8589934590` |
| `0` | `Invalid size` |
| `-2` | `Invalid size` |

## Complexity

Time O(n*n) including input; diagonal traversal O(n). Total matrix storage O(n*n); diagonal calculation uses O(1) extra variables.

## Run

```bash
java MatrixDiagonalDifference.java
```

Java 11+ source-file execution. Verified with OpenJDK 21 on the 7 input/output cases above.

## References

- [Oracle Java Tutorials: Arrays](https://docs.oracle.com/javase/tutorial/java/nutsandbolts/arrays.html)
- [HackerRank: Diagonal Difference](https://www.hackerrank.com/challenges/diagonal-difference/problem)
