package ca.ucalgary.seng300.player;

import ca.ucalgary.seng300.Player;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for email validation.
 *
 * valid email:
 *   - Must contain exactly one "@" symbol
 *   - Before the "@": at least one character, which can be a letter or a number (0-9)
 *   - After the "@": must follow the format of at least one letter, a ".", and at least one more letter
 *     (e.g. "gmail.com", "mail.ca") because emails require a .something ending
 *   - No special characters are allowed other than the mandatory "@" and the "." in the domain
 *
 */
public class EmailValidationTest {

    // Valid Email Tests

    @Test
    void testValidEmailSimple() {
        assertTrue(Player.isValidEmail("user@mail.com"));
    }

    @Test
    void testValidEmailSingleCharBeforeAt() {
        assertTrue(Player.isValidEmail("a@mail.com"));
    }

    @Test
    void testValidEmailNumberBeforeAt() {
        assertTrue(Player.isValidEmail("1@mail.com"));
    }

    @Test
    void testValidEmailMixedBeforeAt() {
        assertTrue(Player.isValidEmail("user123@mail.com"));
    }

    @Test
    void testValidEmailUpperCaseBeforeAt() {
        assertTrue(Player.isValidEmail("USER@mail.com"));
    }

    @Test
    void testValidEmailShortDomain() {
        assertTrue(Player.isValidEmail("user@m.co"));
    }

    @Test
    void testValidEmailMinimalAfterAt() {
        assertTrue(Player.isValidEmail("user@a.b"));
    }

    @Test
    void testValidEmailUpperCaseDomain() {
        assertTrue(Player.isValidEmail("user@MAIL.COM"));
    }

    @Test
    void testValidEmailLongLocalPart() {
        assertTrue(Player.isValidEmail("aaaaaaaaaaaaaaaaaaaaaaaaa13@mail.com"));
    }

    // Invalid Email Tests and Null / Empty cases

    @Test
    void testInvalidEmailNull() {
        assertFalse(Player.isValidEmail(null));
    }

    @Test
    void testInvalidEmailEmpty() {
        assertFalse(Player.isValidEmail(""));
    }

    // Invalid Email Tests - Missing "@"

    @Test
    void testInvalidEmailNoAtSymbol() {
        assertFalse(Player.isValidEmail("usermail.com"));
    }

    @Test
    void testInvalidEmailJustText() {
        assertFalse(Player.isValidEmail("user"));
    }

    // Invalid Email Tests - Nothing Before "@"

    @Test
    void testInvalidEmailNothingBeforeAt() {
        assertFalse(Player.isValidEmail("@mail.com"));
    }

    // Invalid Email Tests - Invalid After "@"

    @Test
    void testInvalidEmailNothingAfterAt() {
        assertFalse(Player.isValidEmail("user@"));
    }

    // Tests around the "."

    @Test
    void testInvalidEmailNoDotAfterAt() {
        assertFalse(Player.isValidEmail("user@gmail"));
    }

    @Test
    void testInvalidEmailDotButNothingAfter() {
        assertFalse(Player.isValidEmail("user@gmail."));
    }

    @Test
    void testInvalidEmailDotButNothingBefore() {
        assertFalse(Player.isValidEmail("user@.com"));
    }

    @Test
    void testInvalidEmailOnlyDotAfterAt() {
        assertFalse(Player.isValidEmail("user@."));
    }

    // Invalid Email Tests - Special Characters

    @Test
    void testInvalidEmailExclamationBeforeAt() {
        assertFalse(Player.isValidEmail("us!er@mail.com"));
    }

    @Test
    void testInvalidEmailHashBeforeAt() {
        assertFalse(Player.isValidEmail("us#er@mail.com"));
    }

    @Test
    void testInvalidEmailDollarBeforeAt() {
        assertFalse(Player.isValidEmail("us$er@mail.com"));
    }

    @Test
    void testInvalidEmailPercentBeforeAt() {
        assertFalse(Player.isValidEmail("us%er@mail.com"));
    }

    @Test
    void testInvalidEmailSpaceBeforeAt() {
        assertFalse(Player.isValidEmail("us er@mail.com"));
    }

    @Test
    void testInvalidEmailDotBeforeAt() {
        assertFalse(Player.isValidEmail("user.name@mail.com"));
    }

    @Test
    void testInvalidEmailUnderscoreBeforeAt() {
        assertFalse(Player.isValidEmail("user_name@mail.com"));
    }

    @Test
    void testInvalidEmailDashBeforeAt() {
        assertFalse(Player.isValidEmail("user-name@mail.com"));
    }

    @Test
    void testInvalidEmailSpaceAfterAt() {
        assertFalse(Player.isValidEmail("user@ mail.com"));
    }

    // Invalid Email Tests - Multiple "@" Symbols

    @Test
    void testInvalidEmailDoubleAt() {
        assertFalse(Player.isValidEmail("user@@mail.com"));
    }

    // Invalid Email Tests - Edge Cases

    @Test
    void testInvalidEmailOnlyAtSymbol() {
        assertFalse(Player.isValidEmail("@"));
    }


    @Test
    void testInvalidEmailAtAndDotOnly() {
        assertFalse(Player.isValidEmail("@."));
    }
}