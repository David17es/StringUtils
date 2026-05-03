package com.stringutils;

import com.stringutils.exception.EmptyStringException;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class StringUtilsTest {

    private StringUtils utils;

    @BeforeEach
    void setUp() {
        // Use a real inline implementation of PatternProvider for functional tests
        utils = new StringUtils(() -> "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }

    // ─────────────────────────────────────────
    // isPalindrome - Functional Tests
    // ─────────────────────────────────────────

    @Test
    void isPalindrome_simpleTrue() {
        assertTrue(utils.isPalindrome("racecar"));
    }

    @Test
    void isPalindrome_simpleFalse() {
        assertFalse(utils.isPalindrome("hello"));
    }

    @Test
    void isPalindrome_mixedCase() {
        assertTrue(utils.isPalindrome("RaceCar"));
    }

    @Test
    void isPalindrome_withSpacesAndPunctuation() {
        assertTrue(utils.isPalindrome("A man a plan a canal Panama"));
    }

    @Test
    void isPalindrome_singleCharacter() {
        assertTrue(utils.isPalindrome("a"));
    }

    @Test
    void isPalindrome_nullThrows() {
        assertThrows(EmptyStringException.class, () -> utils.isPalindrome(null));
    }

    @Test
    void isPalindrome_emptyThrows() {
        assertThrows(EmptyStringException.class, () -> utils.isPalindrome(""));
    }

    @Test
    void isPalindrome_onlySymbolsThrows() {
        assertThrows(EmptyStringException.class, () -> utils.isPalindrome("!!!"));
    }

    // ─────────────────────────────────────────
    // isValidEmail - ECP + BVA Tests
    // ─────────────────────────────────────────
    // Equivalence Classes:
    //   EC1 - Valid email (e.g. user@example.com)          → true
    //   EC2 - Missing '@'  (e.g. userexample.com)          → false
    //   EC3 - Missing domain (e.g. user@)                  → false
    //   EC4 - Missing TLD (e.g. user@example)              → false
    //   EC5 - Empty / null string                          → exception
    //
    // Boundary Values:
    //   BV1 - TLD exactly 2 chars (minimum valid)          → true
    //   BV2 - TLD exactly 1 char  (just below minimum)     → false
    //   BV3 - Local part is 1 character (minimum)          → true

    @Test
    void isValidEmail_EC1_validEmail() {
        assertTrue(utils.isValidEmail("user@example.com"));
    }

    @Test
    void isValidEmail_EC2_missingAt() {
        assertFalse(utils.isValidEmail("userexample.com"));
    }

    @Test
    void isValidEmail_EC3_missingDomain() {
        assertFalse(utils.isValidEmail("user@"));
    }

    @Test
    void isValidEmail_EC4_missingTLD() {
        assertFalse(utils.isValidEmail("user@example"));
    }

    @Test
    void isValidEmail_EC5_nullThrows() {
        assertThrows(EmptyStringException.class, () -> utils.isValidEmail(null));
    }

    @Test
    void isValidEmail_EC5_emptyThrows() {
        assertThrows(EmptyStringException.class, () -> utils.isValidEmail(""));
    }

    @Test
    void isValidEmail_BV1_tldTwoChars() {
        assertTrue(utils.isValidEmail("user@example.co"));
    }

    @Test
    void isValidEmail_BV2_tldOneChar() {
        assertFalse(utils.isValidEmail("user@example.c"));
    }

    @Test
    void isValidEmail_BV3_localPartOneChar() {
        assertTrue(utils.isValidEmail("u@example.com"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"user@example.com", "a@b.org", "test.name@mail.co.uk"})
    void isValidEmail_parameterized_validEmails(String email) {
        assertTrue(utils.isValidEmail(email));
    }

    @ParameterizedTest
    @ValueSource(strings = {"notanemail", "@nodomain.com", "missing@tld"})
    void isValidEmail_parameterized_invalidEmails(String email) {
        assertFalse(utils.isValidEmail(email));
    }

    // ─────────────────────────────────────────
    // countOccurrences - Functional Tests
    // ─────────────────────────────────────────

    @Test
    void countOccurrences_charPresentMultipleTimes() {
        assertEquals(3, utils.countOccurrences("banana", 'a'));
    }

    @Test
    void countOccurrences_charNotPresent() {
        assertEquals(0, utils.countOccurrences("hello", 'z'));
    }

    @Test
    void countOccurrences_singleCharString() {
        assertEquals(1, utils.countOccurrences("a", 'a'));
    }

    @Test
    void countOccurrences_caseSensitive() {
        assertEquals(0, utils.countOccurrences("Hello", 'h'));
    }

    @Test
    void countOccurrences_nullThrows() {
        assertThrows(EmptyStringException.class, () -> utils.countOccurrences(null, 'a'));
    }

    @Test
    void countOccurrences_emptyThrows() {
        assertThrows(EmptyStringException.class, () -> utils.countOccurrences("", 'a'));
    }

    // ─────────────────────────────────────────
    // normalizeWhitespace - Functional Tests
    // ─────────────────────────────────────────

    @Test
    void normalizeWhitespace_multipleSpaces() {
        assertEquals("hello world", utils.normalizeWhitespace("hello   world"));
    }

    @Test
    void normalizeWhitespace_leadingAndTrailing() {
        assertEquals("hello world", utils.normalizeWhitespace("  hello world  "));
    }

    @Test
    void normalizeWhitespace_tabs() {
        assertEquals("hello world", utils.normalizeWhitespace("hello\t\tworld"));
    }

    @Test
    void normalizeWhitespace_alreadyNormal() {
        assertEquals("hello world", utils.normalizeWhitespace("hello world"));
    }

    @Test
    void normalizeWhitespace_nullThrows() {
        assertThrows(EmptyStringException.class, () -> utils.normalizeWhitespace(null));
    }

    @Test
    void normalizeWhitespace_blankThrows() {
        assertThrows(EmptyStringException.class, () -> utils.normalizeWhitespace("   "));
    }

    // ─────────────────────────────────────────
    // reverseWords - Functional Tests
    // ─────────────────────────────────────────

    @Test
    void reverseWords_multipleWords() {
        assertEquals("world hello", utils.reverseWords("hello world"));
    }

    @Test
    void reverseWords_singleWord() {
        assertEquals("hello", utils.reverseWords("hello"));
    }

    @Test
    void reverseWords_extraSpacesBetweenWords() {
        assertEquals("world hello", utils.reverseWords("hello   world"));
    }

    @Test
    void reverseWords_threeWords() {
        assertEquals("three two one", utils.reverseWords("one two three"));
    }

    @Test
    void reverseWords_nullThrows() {
        assertThrows(EmptyStringException.class, () -> utils.reverseWords(null));
    }

    @Test
    void reverseWords_blankThrows() {
        assertThrows(EmptyStringException.class, () -> utils.reverseWords("   "));
    }
}