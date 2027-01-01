# 022. Sum of First N Natural Numbers (Recursion)

Difficulty: Easy

## Problem

Read an integer n from 0 to 1000. Compute 1 + 2 + ... + n using recursion. The empty sum at n = 0 is 0. Print Invalid input if n is outside the stated range. Assume the input is a valid integer.

## Approach

1. Create a method sum(n) that returns the sum from 1 to n.
2. When n is 0, return 0. This is the base case.
3. Otherwise return n + sum(n - 1). The parameter decreases until it reaches 0.
4. During the return phase, each pending addition is evaluated.

## Dry run

```text
sum(4) = 4 + sum(3)
sum(3) = 3 + sum(2)
sum(2) = 2 + sum(1)
sum(1) = 1 + sum(0)
sum(0) = 0
Return phase: 1, 3, 6, 10
```

## Java solution

```java
import java.util.Scanner;

public class RecursiveNaturalSum {
    static int sum(int n) {
        if (n == 0) {
            return 0;
        }
        return n + sum(n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if (n < 0 || n > 1000) {
            System.out.println("Invalid input");
        } else {
            System.out.println(sum(n));
        }
        sc.close();
    }
}
```

Run: `javac RecursiveNaturalSum.java` then `java RecursiveNaturalSum`.

## Sample input and output

Input:
```text
4
```
Output:
```text
10
```

## Test cases

| Input | Expected output | Purpose |
| --- | --- | --- |
| `4` | `10` | Sample |
| `0` | `0` | Base case |
| `1` | `1` | Single number |
| `1000` | `500500` | Maximum |
| `100` | `5050` | Typical |
| `-1` | `Invalid input` | Below range |
| `1001` | `Invalid input` | Above range |

## Complexity

Time: O(n). Auxiliary space: O(n), from the active calls (n + 1 frames).

## Alternative approach

A loop needs O(n) time and O(1) space. The formula n * (n + 1) / 2 uses O(1) time and space. This exercise intentionally uses recursion to practice the call stack. The bound keeps arithmetic safe and limits the recursion depth.

## References

- [Princeton: Recursion (base cases and smaller subproblems)](https://introcs.cs.princeton.edu/java/23recursion/)
