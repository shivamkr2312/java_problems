# 011 — Count Vowels and Consonants

Difficulty: Easy

## Problem

Read one full line. Count English vowels A, E, I, O, U (uppercase or lowercase) and consonants among the 26 ASCII English letters. Ignore spaces, digits, punctuation and non-ASCII characters. Treat Y as a consonant.

## Intuition

Use charAt to inspect each character once. First determine whether it is an ASCII English letter. Then check whether the letter appears in the vowel string. The vowel string has a fixed length, so the membership check is constant time.

## Steps

1. Read a full line with nextLine and start both counts at zero.
2. Visit one character at a time with charAt(i).
3. If it is an English letter, increase the vowel count when it is in aeiouAEIOU; otherwise increase the consonant count.
4. Print the two counts on separate lines.

## Dry run

Input: `Hi, 2U!`

| Char | Type | Vowels | Consonants |
| --- | --- | --- | --- |
| H | Consonant | 0 | 1 |
| i | Vowel | 1 | 1 |
| , 2 | Ignored | 1 | 1 |
| U | Vowel | 2 | 1 |
| ! | Ignored | 2 | 1 |

Vowels: 2; Consonants: 1

## Java code and run

See [CountVowelsConsonants.java](CountVowelsConsonants.java). Compile using `javac CountVowelsConsonants.java`, then run `java CountVowelsConsonants`. Enter the input and press Enter. With Java 11+, `java CountVowelsConsonants.java` also works.

Sample input:

```text
Hi, 2U!
```

Sample output:

```text
Vowels: 2
Consonants: 1
```

## Tests

| Input | Expected output | Case |
| --- | --- | --- |
| `Hi, 2U!` | `Vowels: 2`<br>`Consonants: 1` | Mixed |
| `AEIOU` | `Vowels: 5`<br>`Consonants: 0` | All vowels |
| `rhythm` | `Vowels: 0`<br>`Consonants: 6` | Y is consonant |
| `123 !` | `Vowels: 0`<br>`Consonants: 0` | No letters |
| (empty line) | `Vowels: 0`<br>`Consonants: 0` | Empty line |
| `JaVa` | `Vowels: 2`<br>`Consonants: 2` | Mixed case |
| `Café` | `Vowels: 1`<br>`Consonants: 2` | Ignore non-ASCII |

The letter test limits counting to A-Z and a-z; other Unicode letters are deliberately ignored. An empty line returns 0 and 0. The output shows the vowel count first and the consonant count second.

## Complexity

Time: O(n), where n is the input's length. Auxiliary space: O(1), excluding the input string.

## References and related practice

- [Oracle Java 17 - String charAt and indexOf](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/String.html)
- [Dev.java - Strings](https://dev.java/learn/strings/)
- [Oracle Java 17 - Scanner](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/Scanner.html)
