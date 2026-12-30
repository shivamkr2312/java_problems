# 016 — Sum of Array Elements

**Difficulty:** Easy

## Problem

Read a non-negative integer n, followed by n integer values. Print the sum of those values. An empty array has sum 0. If n is negative, print Invalid size. Assume the required integer inputs are provided.

## Approach

Store the n integers in an array. Set sum to 0 using the long data type. Visit each index and add its value to sum. long prevents overflow when two or more large int values are added.

If no later operation needs the values, adding them as they are read avoids storing the array. Here, the goal is to practise array traversal.

## Dry run

For n = 4 and values 6, -2, 8, 3, the running totals are 6, 4, 12 and 15. Print 15.

## Java code

```java
import java.util.Scanner;

public class SumOfArray {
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

        long sum = 0;
        for (int i = 0; i < n; i++) {
            sum += a[i];
        }

        System.out.println(sum);
        sc.close();
    }
}
```

## Sample input

```text
4
6 -2 8 3
```

## Sample output

```text
15
```

## Edge cases and tests

The slash separates input lines. Do not type it literally.

| Input | Expected output |
| --- | --- |
| `4 / 6 -2 8 3` | `15` |
| `3 / -4 -3 -2` | `-9` |
| `1 / 0` | `0` |
| `0` | `0` |
| `2 / 2147483647 2147483647` | `4294967294` |
| `2 / -2147483648 -2147483648` | `-4294967296` |
| `-1` | `Invalid size` |

## Complexity

Time O(n). Total additional storage O(n) for the array; the summation uses O(1) extra variables.

## Run

```bash
java SumOfArray.java
```

Java 11+ source-file execution. Verified with OpenJDK 21 on the 7 input/output cases above.

## References

- [Oracle Java Tutorials: Arrays](https://docs.oracle.com/javase/tutorial/java/nutsandbolts/arrays.html)
- [HackerRank: Simple Array Sum (related exercise)](https://www.hackerrank.com/challenges/simple-array-sum/problem)
