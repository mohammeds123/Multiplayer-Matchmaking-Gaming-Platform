package ca.ucalgary.seng300.player;

import ca.ucalgary.seng300.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for player ID validation and uniqueness.
 *
 * A valid player ID:
 *   - Must be exactly 4 digits long (e.g. "0001", "1234", "9999")
 *   - Can only contain whole numbers (0-9)
 *   - Must be unique in the database (no two players can share the same ID)
 */

public class PlayerIDValidationTest {

    private Player[] existingPlayers;

    @BeforeEach
    void setUp() {
        Player p1 = new Player();
        p1.playerId = "1001";

        Player p2 = new Player();
        p2.playerId = "2002";

        Player p3 = new Player();
        p3.playerId = "3003";

        existingPlayers = new Player[]{p1, p2, p3};
    }

    // Valid Player ID Format Tests

    @Test
    void testValidPlayerId4Digits() {
        assertTrue(Player.isValidPlayerId("1234"));
    }

    @Test
    void testValidPlayerIdAllZeros() {
        assertTrue(Player.isValidPlayerId("0000"));
    }

    @Test
    void testValidPlayerIdAllNines() {
        assertTrue(Player.isValidPlayerId("9999"));
    }

    @Test
    void testValidPlayerIdLeadingZero() {
        assertTrue(Player.isValidPlayerId("0001"));
    }

    @Test
    void testValidPlayerIdSequential() {
        assertTrue(Player.isValidPlayerId("5678"));
    }

    // Invalid Player ID Format Tests

    @Test
    void testInvalidPlayerIdNull() {
        assertFalse(Player.isValidPlayerId(null));
    }

    @Test
    void testInvalidPlayerIdEmpty() {
        assertFalse(Player.isValidPlayerId(""));
    }

    @Test
    void testInvalidPlayerIdTooShort1Digit() {
        assertFalse(Player.isValidPlayerId("1"));
    }

    @Test
    void testInvalidPlayerIdTooShort2Digits() {
        assertFalse(Player.isValidPlayerId("12"));
    }

    @Test
    void testInvalidPlayerIdTooShort3Digits() {
        assertFalse(Player.isValidPlayerId("123"));
    }

    @Test
    void testInvalidPlayerIdTooLong5Digits() {
        assertFalse(Player.isValidPlayerId("12345"));
    }

    @Test
    void testInvalidPlayerIdWithLettersMixed() {
        assertFalse(Player.isValidPlayerId("12ab"));
    }

    @Test
    void testInvalidPlayerIdAllLetters() {
        assertFalse(Player.isValidPlayerId("abcd"));
    }

    @Test
    void testInvalidPlayerIdWithSpace() {
        assertFalse(Player.isValidPlayerId("12 4"));
    }

    @Test
    void testInvalidPlayerIdAllSpaces() {
        assertFalse(Player.isValidPlayerId("    "));
    }

    @Test
    void testInvalidPlayerIdWithHash() {
        assertFalse(Player.isValidPlayerId("12#4"));
    }

    @Test
    void testInvalidPlayerIdWithExclamation() {
        assertFalse(Player.isValidPlayerId("12!4"));
    }

    @Test
    void testInvalidPlayerIdWithAtSign() {
        assertFalse(Player.isValidPlayerId("12@4"));
    }

    @Test
    void testInvalidPlayerIdWithDash() {
        assertFalse(Player.isValidPlayerId("-123"));
    }

    @Test
    void testInvalidPlayerIdWithDecimalPoint() {
        assertFalse(Player.isValidPlayerId("12.4"));
    }

    @Test
    void testInvalidPlayerIdNegativeNumber() {
        assertFalse(Player.isValidPlayerId("-001"));
    }

    @Test
    void testInvalidPlayerIdWithUnderscore() {
        assertFalse(Player.isValidPlayerId("12_4"));
    }

    // Player ID Uniqueness Tests

    @Test
    void testUniquePlayerIdNotTaken() {
        assertTrue(Player.isPlayerIdUnique("4004", existingPlayers));
    }

    @Test
    void testUniquePlayerIdAlreadyTakenFirst() {
        assertFalse(Player.isPlayerIdUnique("1001", existingPlayers));
    }

    @Test
    void testUniquePlayerIdAlreadyTakenSecond() {
        assertFalse(Player.isPlayerIdUnique("2002", existingPlayers));
    }

    @Test
    void testUniquePlayerIdAlreadyTakenThird() {
        assertFalse(Player.isPlayerIdUnique("3003", existingPlayers));
    }

    @Test
    void testUniquePlayerIdEmptyList() {
        assertTrue(Player.isPlayerIdUnique("1234", new Player[]{}));
    }

    @Test
    void testUniquePlayerIdNullId() {
        assertFalse(Player.isPlayerIdUnique(null, existingPlayers));
    }

    @Test
    void testUniquePlayerIdWithNullPlayerInArray() {
        Player[] withNull = new Player[]{existingPlayers[0], null, existingPlayers[2]};
        assertTrue(Player.isPlayerIdUnique("5005", withNull));
    }

    @Test
    void testNonUniquePlayerIdWithNullPlayerInArray() {
        Player[] withNull = new Player[]{existingPlayers[0], null, existingPlayers[2]};
        assertFalse(Player.isPlayerIdUnique("1001", withNull));
    }

    @Test
    void testUniquePlayerIdCompletelyDifferent() {
        assertTrue(Player.isPlayerIdUnique("9999", existingPlayers));
    }

}
