# 014 — Count Words in a Line

**Difficulty:** Easy

## Problem

Read one complete line and print its word count. A word is any maximal sequence of non-whitespace characters, including punctuation. Spaces and tabs separate words; repeated, leading and trailing whitespace do not introduce extra words. An empty line has zero words.

## Approach

Keep a boolean inWord. Scan from left to right. A whitespace character resets inWord to false. A non-whitespace character when inWord is false begins a new word, so increase count and set inWord to true. Subsequent characters in that word do not change the count.

Splitting on whitespace can also count words but needs care with blank input and creates an array. The boolean state avoids both issues.

## Dry run

For '  Java  is fun ': the J starts word 1; a space ends it; i starts word 2; another space ends it; f starts word 3. The trailing space does not add another word.

## Java code

```java
import java.util.Scanner;

public class CountWords {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();
        int count = 0;
        boolean inWord = false;

        for (int i = 0; i < text.length(); i++) {
            if (Character.isWhitespace(text.charAt(i))) {
                inWord = false;
            } else if (!inWord) {
                count++;
                inWord = true;
            }
        }

        System.out.println(count);
        sc.close();
    }
}
```

## Sample input

```text
  Java  is fun 
```

## Sample output

```text
3
```

## Edge cases and tests

In the table, `·` means a space, `\t` means a tab, `/` separates input lines, and `(empty)` means submit a blank line. These symbols are only for readability.

| Input | Expected output |
| --- | --- |
| `··Java··is·fun·` | `3` |
| `Java` | `1` |
| `(empty)` | `0` |
| `···` | `0` |
| `a\tb\tc` | `3` |
| `hi,·world!` | `2` |
| `one····two` | `2` |

## Complexity

Time O(n), scanning each character once; extra space O(1), excluding input storage.

## Run

```bash
java CountWords.java
```

Java 11+ source-file execution. Verified with OpenJDK 21 on the 7 input/output cases above.

## References

- [Oracle Java 21 Character.isWhitespace](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Character.html#isWhitespace(char))
- [Oracle Java 21 Scanner](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Scanner.html)
