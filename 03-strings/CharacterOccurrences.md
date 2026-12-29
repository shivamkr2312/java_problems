# 015 — Count Occurrences of a Character

**Difficulty:** Easy

## Problem

Read an ASCII text line and then a second line containing exactly one ASCII character (including a space). Print how many times the target occurs, using case-sensitive matching. If the second line is empty or contains more than one character, print Invalid target.

## Approach

Read the whole first and second lines. Validate that the second line has length 1. Save its character as target. Visit each character in the first line, adding one whenever it equals the target. Print the counter.

For counting one target, an integer counter is simpler than building a frequency array or map of every character.

## Dry run

For banana and target a: b leaves count 0, a makes it 1, n leaves it 1, a makes it 2, n leaves it 2, a makes it 3.

## Java code

```java
import java.util.Scanner;

public class CharacterOccurrences {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();
        String targetLine = sc.nextLine();

        if (targetLine.length() != 1) {
            System.out.println("Invalid target");
        } else {
            char target = targetLine.charAt(0);
            int count = 0;

            for (int i = 0; i < text.length(); i++) {
                if (text.charAt(i) == target) {
                    count++;
                }
            }
            System.out.println(count);
        }
        sc.close();
    }
}
```

## Sample input

```text
banana
a
```

## Sample output

```text
3
```

## Edge cases and tests

In the table, `·` means a space, `\t` means a tab, `/` separates input lines, and `(empty)` means submit a blank line. These symbols are only for readability.

| Input | Expected output |
| --- | --- |
| `banana / a` | `3` |
| `aaaa / a` | `4` |
| `abc / z` | `0` |
| `AaA / A` | `2` |
| `a·b·c / ·` | `2` |
| `(empty) / a` | `0` |
| `abc / (empty)` | `Invalid target` |
| `abc / ab` | `Invalid target` |

## Complexity

Time O(n) for valid target; extra space O(1), excluding input storage. Target validation takes O(1).

## Run

```bash
java CharacterOccurrences.java
```

Java 11+ source-file execution. Verified with OpenJDK 21 on the 8 input/output cases above.

## References

- [Oracle Java 21 String.charAt](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/String.html#charAt(int))
- [Oracle Java 21 Scanner.nextLine](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Scanner.html#nextLine())
