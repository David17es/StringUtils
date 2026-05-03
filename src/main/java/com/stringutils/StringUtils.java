package com.stringutils;

import com.stringutils.exception.EmptyStringException;

public class StringUtils {

    private final PatternProvider patternProvider;

    public StringUtils(PatternProvider patternProvider) {
        this.patternProvider = patternProvider;
    }

    // Method 1 - isPalindrome
    // Branching logic -> cyclomatic complexity analysis

    public boolean isPalindrome(String s) {
        if (s == null) throw new EmptyStringException("Input must not be null");
        if (s.isEmpty()) throw new EmptyStringException("Input must not be empty");

        String cleaned = s.toLowerCase().replaceAll("[^a-z0-9]", "");
        if (cleaned.isEmpty()) throw new EmptyStringException("Input contains no alphanumeric characters");

        int left = 0;
        int right = cleaned.length() - 1;
        while (left < right) {
            if (cleaned.charAt(left) != cleaned.charAt(right)) return false;

            left++;
            right--;
        }
        return true;
    }

    // Method 2 - isValidEmail
    // Uses PatternProvider interface -> Mockito test

    public boolean isValidEmail(String s) {
        if (s == null) throw new EmptyStringException("Input must not be null");
        if (s.isEmpty()) throw new EmptyStringException("Input must not be empty");

        String pattern = patternProvider.getEmailPattern();
        return s.matches(pattern);
    }

    // Method 3 - countOccurrences
    // Clean ECP + BVA candidate

    public int countOccurrences(String s, char c) {
        if (s == null) throw new EmptyStringException("Input must not be null");
        if (s.isEmpty()) throw new EmptyStringException("Input must not be empty");

        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            if(s.charAt(i) == c) count++;
        }
        return count;
    }

    // Method 4 - normalizeWhitespace
    // Edge cases (tabs, multiple spaces, leading/trailing)

    public String normalizeWhitespace(String s) {
        if (s == null) throw new EmptyStringException("Input must not be null");
        if (s.isBlank()) throw new EmptyStringException("Input must not be blank");

        return s.trim().replaceAll("\\s+", " ");
    }

    // Method 5 - reverseWords
    // Additional functional testing coverage

    public String reverseWords(String s) {
        if (s == null) throw new EmptyStringException("Input must not be null");
        if (s.isBlank()) throw new EmptyStringException("Input must not be blank");

        String[] words = s.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (int i = words.length - 1; i >= 0; i--) {
            sb.append(words[i]);
            if (i != 0) sb.append(" ");
        }
        return sb.toString();
    }
}