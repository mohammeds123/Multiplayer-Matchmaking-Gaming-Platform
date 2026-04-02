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
    void testValidPlayerIdMiddleZeros() {
        assertTrue(Player.isValidPlayerId("1001"));
    }

    @Test
    void testValidPlayerIdSequential() {
        assertTrue(Player.isValidPlayerId("5678"));
    }

    @Test
    void testValidPlayerIdRepeatingDigit() {
        assertTrue(Player.isValidPlayerId("4444"));
    }

}
