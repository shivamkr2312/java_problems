# 024. Integer Power by Recursive Halving

Difficulty: Easy

## Problem

Read a base b (-10 to 10) and exponent e (0 to 18). Calculate b raised to e as an exact long without Math.pow. Define b^0 = 1, including 0^0 for this exercise. Print Invalid input when the integers are outside these bounds.

## Approach

1. If e is 0, return 1.
2. Compute half = power(b, e / 2) once and reuse its result.
3. Let squared = half * half. For an even exponent, squared is the answer.
4. For an odd exponent, one extra factor b is needed; return squared * b.

## Dry run

```text
power(2, 5) calls power(2, 2)
power(2, 2) calls power(2, 1)
power(2, 1) calls power(2, 0)
power(2, 0) returns 1
e = 1: 1 * 1 * 2 = 2
e = 2: 2 * 2 = 4
e = 5: 4 * 4 * 2 = 32
```

## Java solution

```java
import java.util.Scanner;

public class RecursiveIntegerPower {
    static long power(long b, int e) {
        if (e == 0) {
            return 1;
        }
        long half = power(b, e / 2);
        long squared = half * half;

        if (e % 2 == 0) {
            return squared;
        }
        return squared * b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int b = sc.nextInt();
        int e = sc.nextInt();

        if (b < -10 || b > 10 || e < 0 || e > 18) {
            System.out.println("Invalid input");
        } else {
            System.out.println(power(b, e));
        }
        sc.close();
    }
}
```

Run: `javac RecursiveIntegerPower.java` then `java RecursiveIntegerPower`.

## Sample input and output

Input:
```text
2 5
```
Output:
```text
32
```

## Test cases

| Input | Expected output | Purpose |
| --- | --- | --- |
| `2 5` | `32` | Sample |
| `-3 3` | `-27` | Odd exponent |
| `-3 4` | `81` | Even exponent |
| `0 5` | `0` | Zero base |
| `0 0` | `1` | Defined base case |
| `10 18` | `1000000000000000000` | Largest magnitude |
| `2 -1` | `Invalid input` | Negative exponent |
| `11 1` | `Invalid input` | Base outside range |
| `2 19` | `Invalid input` | Exponent outside range |

## Complexity

Time: O(log(e + 1) + 1); auxiliary space: O(log(e + 1) + 1). For e >= 1 this is commonly written O(log e) for growing e; e = 0 takes constant time and space.

## Alternative approach

Multiplying b by itself e times takes O(e) time; a direct recursive version also uses O(e) stack space. Halving e on each call needs only logarithmic depth. The stated bounds keep every intermediate product within long, since |b|^e is at most 10^18.

## References

- [Princeton: Recursion (halving a parameter and reducing subproblems)](https://introcs.cs.princeton.edu/java/23recursion/)
- [Oracle Java Language Specification §4.2: integer types and ranges](https://docs.oracle.com/javase/specs/jls/se21/html/jls-4.html#jls-4.2)
