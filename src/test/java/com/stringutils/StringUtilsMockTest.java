package com.stringutils;

import com.stringutils.exception.EmptyStringException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StringUtilsMockTest {

    @Mock
    private PatternProvider patternProvider;

    @InjectMocks
    private StringUtils utils;

    // ─────────────────────────────────────────
    // Mockito Tests - isValidEmail via PatternProvider
    // ─────────────────────────────────────────

    @Test
    void isValidEmail_mockReturnsValidPattern_validEmail() {
        when(patternProvider.getEmailPattern())
                .thenReturn("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

        boolean result = utils.isValidEmail("user@example.com");

        assertTrue(result);
        verify(patternProvider, times(1)).getEmailPattern();
    }

    @Test
    void isValidEmail_mockReturnsValidPattern_invalidEmail() {
        when(patternProvider.getEmailPattern())
                .thenReturn("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

        boolean result = utils.isValidEmail("notanemail");

        assertFalse(result);
        verify(patternProvider, times(1)).getEmailPattern();
    }

    @Test
    void isValidEmail_mockReturnsPermissivePattern_acceptsAnything() {
        // Mock returns a pattern that accepts any non-empty string
        when(patternProvider.getEmailPattern()).thenReturn(".*");

        boolean result = utils.isValidEmail("literally-anything");

        assertTrue(result);
        verify(patternProvider, times(1)).getEmailPattern();
    }

    @Test
    void isValidEmail_mockReturnsRestrictivePattern_rejectsEverything() {
        // Mock returns a pattern that rejects everything
        when(patternProvider.getEmailPattern()).thenReturn("(?!.*)");

        boolean result = utils.isValidEmail("user@example.com");

        assertFalse(result);
        verify(patternProvider, times(1)).getEmailPattern();
    }

    @Test
    void isValidEmail_nullInput_throwsWithoutCallingMock() {
        assertThrows(EmptyStringException.class, () -> utils.isValidEmail(null));

        // PatternProvider should never be called if input is invalid
        verify(patternProvider, never()).getEmailPattern();
    }

    @Test
    void isValidEmail_emptyInput_throwsWithoutCallingMock() {
        assertThrows(EmptyStringException.class, () -> utils.isValidEmail(""));

        verify(patternProvider, never()).getEmailPattern();
    }
}