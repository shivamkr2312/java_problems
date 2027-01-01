# 023. Count Decimal Digits (Recursion)

Difficulty: Easy

## Problem

Read any signed 32-bit Java int. Print the number of digits in its decimal representation, ignoring the minus sign. Zero has one digit; leading zeros in the input do not count because the input represents an integer. Assume the input is a valid int.

## Approach

1. Use integer division by 10 to remove the last digit, even for a negative number.
2. If n is between -9 and 9 inclusive, it has just one digit. Return 1.
3. Otherwise return 1 + countDigits(n / 10).
4. Avoid Math.abs(n), which cannot represent the magnitude of Integer.MIN_VALUE as an int.

## Dry run

```text
countDigits(-5072) = 1 + countDigits(-507)
countDigits(-507) = 1 + countDigits(-50)
countDigits(-50) = 1 + countDigits(-5)
countDigits(-5) = 1
Return phase: 2, 3, 4
```

## Java solution

```java
import java.util.Scanner;

public class RecursiveDigitCount {
    static int countDigits(int n) {
        if (n >= -9 && n <= 9) {
            return 1;
        }
        return 1 + countDigits(n / 10);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(countDigits(n));
        sc.close();
    }
}
```

Run: `javac RecursiveDigitCount.java` then `java RecursiveDigitCount`.

## Sample input and output

Input:
```text
-5072
```
Output:
```text
4
```

## Test cases

| Input | Expected output | Purpose |
| --- | --- | --- |
| `-5072` | `4` | Sample |
| `0` | `1` | Zero |
| `8` | `1` | One digit |
| `-9` | `1` | Negative one digit |
| `100000` | `6` | Trailing zeros |
| `2147483647` | `10` | Integer.MAX_VALUE |
| `-2147483648` | `10` | Integer.MIN_VALUE |

## Complexity

Time: O(d); auxiliary space: O(d), where d is the digit count. For Java int, d is at most 10.

## Alternative approach

An iterative division loop uses O(d) time and O(1) space. Converting to a string also needs O(d) characters and requires ignoring the sign. The recursive method demonstrates shrinking by a factor of ten and handles negative integers directly.

## References

- [Oracle Java Language Specification §15.17.2: integer division](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.17.2)
- [Princeton: Recursion](https://introcs.cs.princeton.edu/java/23recursion/)
