# 018 — Second Largest Distinct Element

**Difficulty:** Easy

## Problem

Read n followed by n integers and print the second largest distinct value. Repeated values count only once. If fewer than two distinct values exist, print No second largest. A negative n is invalid; print Invalid size.

## Approach

Store the values and maintain largest and second as long variables, initially Long.MIN_VALUE. If an entry exceeds largest, move largest to second and replace largest. Otherwise, update second only when the entry is strictly below largest and above second. The sentinel is smaller than any int.

Sorting then skipping equal values also works, but costs O(n log n) time and can change the original array. A running pair of maxima avoids sorting.

## Dry run

For [9, 4, 9, 7], the first 9 becomes largest, 4 becomes second, the next 9 is ignored, and 7 replaces second. Print 7.

## Java code

```java
import java.util.Scanner;

public class SecondLargestDistinct {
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

        long largest = Long.MIN_VALUE;
        long second = Long.MIN_VALUE;
        for (int value : a) {
            if (value > largest) {
                second = largest;
                largest = value;
            } else if (value < largest && value > second) {
                second = value;
            }
        }
        if (second == Long.MIN_VALUE)
            System.out.println("No second largest");
        else
            System.out.println(second);
        sc.close();
    }
}
```

## Sample input

```text
4
9 4 9 7
```

## Sample output

```text
7
```

## Edge cases and tests

The slash separates input lines. Do not type it literally.

| Input | Expected output |
| --- | --- |
| `4 / 9 4 9 7` | `7` |
| `4 / -2 -8 -3 -9` | `-3` |
| `3 / 5 5 5` | `No second largest` |
| `1 / 19` | `No second largest` |
| `0` | `No second largest` |
| `3 / 0 -2147483648 0` | `-2147483648` |
| `4 / 1 2 3 4` | `3` |
| `-2` | `Invalid size` |

## Complexity

Time O(n). Total additional storage O(n) for the array; finding the two values needs O(1) extra variables.

## Run

```bash
java SecondLargestDistinct.java
```

Java 11+ source-file execution. Verified with OpenJDK 21 on the 8 input/output cases above.

## References

- [Oracle Java Tutorials: Arrays](https://docs.oracle.com/javase/tutorial/java/nutsandbolts/arrays.html)
- [LeetCode: Third Maximum Number (related distinct rank)](https://leetcode.com/problems/third-maximum-number/)
