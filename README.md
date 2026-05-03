# StringUtils — Assignment 2: Utility Class with Testing & Metrics

A Java utility class implementing 5 string manipulation and validation methods, developed as part of a Software Engineering course assignment. The project demonstrates unit testing with JUnit 5, Mockito mocking, ECP/BVA analysis, cyclomatic complexity analysis, and CK code metrics.

---

## Project Structure

```
StringUtils/
├── src/
│   ├── main/java/com/stringutils/
│   │   ├── StringUtils.java                  # Main utility class (5 methods)
│   │   ├── PatternProvider.java              # Collaborator interface (Mockito)
│   │   └── exception/
│   │       └── EmptyStringException.java     # Custom unchecked exception
│   └── test/java/com/stringutils/
│       ├── StringUtilsTest.java              # JUnit 5 functional + ECP/BVA tests
│       └── StringUtilsMockTest.java          # Mockito tests
├── pom.xml
└── README.md
```

---

## Utility Methods

| Method | Description |
|--------|-------------|
| `isPalindrome(String s)` | Returns `true` if the string reads the same forwards and backwards, ignoring case, spaces, and punctuation |
| `isValidEmail(String s)` | Validates email format using a regex pattern supplied by `PatternProvider` |
| `countOccurrences(String s, char c)` | Counts how many times a character appears in a string (case-sensitive) |
| `normalizeWhitespace(String s)` | Trims and collapses all internal whitespace to a single space |
| `reverseWords(String s)` | Reverses the order of words in a string |

All methods throw `EmptyStringException` on null, empty, or blank input.

---

## Technologies Used

- **Java 17**
- **Maven** — dependency management and build
- **JUnit 5** — unit testing
- **Mockito 5** — interface mocking and verification
- **MetricsReloaded** (IntelliJ plugin) — CK metrics (WMC, CBO, RFC)
- **PMD** (IntelliJ plugin) — static code analysis

---

## Running the Tests

### Prerequisites
- Java 17+
- Maven 3.8+

### Run all tests
```bash
mvn test
```

### Run a specific test class
```bash
mvn test -Dtest=StringUtilsTest
mvn test -Dtest=StringUtilsMockTest
```

---

## Custom Exception

`EmptyStringException` extends `RuntimeException` and is thrown when:
- The input string is `null`
- The input string is empty (`""`)
- The input string is blank (whitespace only)
- The input string contains no alphanumeric characters after cleaning (applicable to `isPalindrome`)

---

## Collaborator Interface

`PatternProvider` is a single-method interface that supplies the regex pattern used by `isValidEmail`. This design follows the **Dependency Inversion Principle** — the utility class depends on an abstraction rather than a hardcoded pattern, enabling flexible mocking in tests.

```java
public interface PatternProvider {
    String getEmailPattern();
}
```

---

## Testing Approach

### Functional Tests (`StringUtilsTest`)
- Normal and edge-case behaviour covered for all 5 methods
- Parameterized tests (`@ParameterizedTest`) for valid and invalid email inputs
- Exception tests verifying `EmptyStringException` is thrown on invalid input

### ECP + BVA (`isValidEmail`)

| Class | Input | Expected |
|-------|-------|----------|
| EC1 — Valid email | `user@example.com` | `true` |
| EC2 — Missing `@` | `userexample.com` | `false` |
| EC3 — Missing domain | `user@` | `false` |
| EC4 — Missing TLD | `user@example` | `false` |
| EC5 — Null/empty | `null`, `""` | `EmptyStringException` |
| BV1 — TLD 2 chars (min valid) | `user@example.co` | `true` |
| BV2 — TLD 1 char (below min) | `user@example.c` | `false` |
| BV3 — Local part 1 char (min) | `u@example.com` | `true` |

### Mockito Tests (`StringUtilsMockTest`)
- Mocks `PatternProvider` to control returned regex patterns
- Verifies `getEmailPattern()` is called exactly once on valid input
- Verifies `getEmailPattern()` is **never** called when input validation fails

---

## Cyclomatic Complexity

| Method | CC | Risk Level |
|--------|----|------------|
| `isPalindrome` | 6 | Moderate |
| `countOccurrences` | 5 | Low-Moderate |
| `isValidEmail` | 3 | Low |

---

## CK Metrics

| Class | CBO | RFC | WMC |
|-------|-----|-----|-----|
| `StringUtils` | 5 | 20 | 23 |
| `EmptyStringException` | 3 | 2 | 1 |
| `PatternProvider` | — | 1 | — |

---

## Static Analysis (PMD)

51 violations detected across 3 production files using 8 rule sets. Key findings:

- **`ControlStatementBraces`** — if statements without braces (style preference)
- **`ShortVariable`** — parameter names `s`, `c` (conventional for utility methods)
- **`CommentRequired`** — missing Javadoc on public methods
- **`MissingSerialVersionUID`** — `EmptyStringException` should declare `serialVersionUID`
- **`UseLocaleWithCaseConversions`** — `toLowerCase()` should use `Locale.ROOT`
- **`AppendCharacterWithChar`** — `sb.append(" ")` should use `sb.append(' ')`

Most violations are code style suggestions. No critical or error-level violations were found.

---

## License

This project was developed for academic purposes as part of a Software Engineering course assignment.
