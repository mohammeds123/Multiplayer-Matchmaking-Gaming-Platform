package ca.ucalgary.seng300.player;

import ca.ucalgary.seng300.Player;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for password validation.
 *
 * A valid password:
 *   - Must be at least 3 characters long (like a short PIN)
 *   - At most 25 characters long
 *   - Can contain letters (a-z, A-Z), numbers (0-9), or special characters (!@#$%^&* etc.)
 *   - Must NOT contain spaces
 */

public class PasswordValidationTest {

    // Valid Password Tests

    @Test
    void testValidPasswordLettersOnly() {
        assertTrue(Player.isValidPassword("abc"));
    }

    @Test
    void testValidPasswordNumbersOnly() {
        assertTrue(Player.isValidPassword("123"));
    }

    @Test
    void testValidPasswordSpecialCharsOnly() {
        assertTrue(Player.isValidPassword("!@#"));
    }

    @Test
    void testValidPasswordMixedLettersAndNumbers() {
        assertTrue(Player.isValidPassword("abc123"));
    }

    @Test
    void testValidPasswordMixedLettersAndSpecialChars() {
        assertTrue(Player.isValidPassword("pass!@#"));
    }

    @Test
    void testValidPasswordMixedNumbersAndSpecialChars() {
        assertTrue(Player.isValidPassword("123!@#"));
    }

    @Test
    void testValidPasswordAllTypesOfChars() {
        assertTrue(Player.isValidPassword("Pass1!"));
    }

    @Test
    void testValidPasswordExactly3Chars() {
        assertTrue(Player.isValidPassword("aaa"));
    }

    @Test
    void testValidPasswordExactly25Chars() {
        assertTrue(Player.isValidPassword("a".repeat(25)));
    }

    @Test
    void testValidPasswordUpperCaseLetters() {
        assertTrue(Player.isValidPassword("ABC"));
    }

    @Test
    void testValidPasswordMixedCase() {
        assertTrue(Player.isValidPassword("AbCdEf"));
    }

    @Test
    void testValidPasswordWithDashes() {
        assertTrue(Player.isValidPassword("pass-word"));
    }

    @Test
    void testValidPasswordWithUnderscores() {
        assertTrue(Player.isValidPassword("pass_word"));
    }

    @Test
    void testValidPasswordWithDots() {
        assertTrue(Player.isValidPassword("p.a.s"));
    }

    @Test
    void testValidPasswordAllSpecialChars() {
        assertTrue(Player.isValidPassword("!@#$%^&*()"));
    }

    @Test
    void testValidPasswordNumericPin() {
        assertTrue(Player.isValidPassword("0000"));
    }

    // Invalid Password Tests

    @Test
    void testInvalidPasswordNull() {
        assertFalse(Player.isValidPassword(null));
    }

    @Test
    void testInvalidPasswordEmpty() {
        assertFalse(Player.isValidPassword(""));
    }

    @Test
    void testInvalidPasswordTooShort1Char() {
        assertFalse(Player.isValidPassword("a"));
    }

    @Test
    void testInvalidPasswordTooShort2Chars() {
        assertFalse(Player.isValidPassword("aa"));
    }

    @Test
    void testInvalidPasswordTooLong26Chars() {
        assertFalse(Player.isValidPassword("a".repeat(26)));
    }

    @Test
    void testInvalidPasswordSingleSpace() {
        assertFalse(Player.isValidPassword("   "));
    }

    @Test
    void testInvalidPasswordWithSpaceInMiddle() {
        assertFalse(Player.isValidPassword("pass word"));
    }

    @Test
    void testInvalidPasswordWithLeadingSpace() {
        assertFalse(Player.isValidPassword(" password"));
    }

    @Test
    void testInvalidPasswordWithTrailingSpace() {
        assertFalse(Player.isValidPassword("password "));
    }

    @Test
    void testInvalidPasswordWithMultipleSpaces() {
        assertFalse(Player.isValidPassword("p a s s"));
    }
}
