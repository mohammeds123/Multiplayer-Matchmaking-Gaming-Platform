package ca.ucalgary.seng300.player;

import ca.ucalgary.seng300.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Tests for player validation: username uniqueness, username format rules, and player ID format rules. Going to add password and email checking aswell.
 */
public class PlayerValidationTest {

    private Player[] existingPlayers;

    @BeforeEach
    void setUp() { // list of players being used for these tests
        Player p1 = new Player();
        p1.setUsername("alice");

        Player p2 = new Player();
        p2.setUsername("bob");

        Player p3 = new Player();
        p3.setUsername("charlie");

        existingPlayers = new Player[]{p1, p2, p3};
    }


    // Username Uniqueness Tests, Assuming the isUsernameUnique will take in a list of existing players


    @Test
    void testUniqueUsernameNotTaken() {
        assertTrue(Player.isUsernameUnique("dave", existingPlayers));
    }

    @Test
    void testUniqueUsernameAlreadyTaken() {
        assertFalse(Player.isUsernameUnique("alice", existingPlayers));
    }

    @Test
    void testUniqueUsernameSecondPlayerTaken() {
        assertFalse(Player.isUsernameUnique("bob", existingPlayers));
    }

    @Test
    void testUniqueUsernameCaseSensitive() {
        assertTrue(Player.isUsernameUnique("Alice", existingPlayers));
    }

    @Test
    void testUniqueUsernameEmptyList() {  //First player to be added
        assertTrue(Player.isUsernameUnique("dave", new Player[]{}));
    }

    @Test
    void testUniqueUsernameNullUsername() {  // figure out what error this would throw, but also not sure if this is even possible
        assertFalse(Player.isUsernameUnique(null, existingPlayers));
    }

    @Test
    void testUniqueUsernameWithNullPlayerInArray() {  // in situation where a player is removed from the list and there is a null spot
        Player[] withNull = new Player[]{existingPlayers[0], null, existingPlayers[2]};
        assertTrue(Player.isUsernameUnique("dave", withNull));
    }

    @Test
    void testUniqueUsernameWithNullPlayerDoesNotMatchTaken() { // in situation where a player is removed from the list and there is a null spot
        Player[] withNull = new Player[]{existingPlayers[0], null, existingPlayers[2]};
        assertFalse(Player.isUsernameUnique("alice", withNull));
    }


    // Username Format Validation Tests, Will adjust what should be true and what should be false


    @Test
    void testValidUsernameLettersOnly() {
        assertTrue(Player.isValidUsername("player"));
    }

    @Test
    void testValidUsernameWithDigits() {
        assertTrue(Player.isValidUsername("player123"));
    }

    @Test
    void testValidUsernameWithUnderscore() {
        assertTrue(Player.isValidUsername("player_one"));
    }

    @Test
    void testValidUsernameExactly3Chars() {
        assertTrue(Player.isValidUsername("abc"));
    }

    @Test
    void testValidUsernameMixedCase() {
        assertTrue(Player.isValidUsername("PlayerOne"));
    }

    @Test
    void testValidUsernameAllDigits() {
        assertTrue(Player.isValidUsername("12345"));
    }

    @Test
    void testValidUsernameAllUnderscores() {
        assertTrue(Player.isValidUsername("___"));
    }

    @Test
    void testInvalidUsernameNull() {
        assertFalse(Player.isValidUsername(null));
    }

    @Test
    void testInvalidUsernameEmpty() {
        assertFalse(Player.isValidUsername(""));
    }

    @Test
    void testInvalidUsernameBlankSpaces() {
        assertFalse(Player.isValidUsername("   "));
    }

    @Test
    void testInvalidUsernameTooShort2Chars() {
        assertFalse(Player.isValidUsername("ab"));
    }

    @Test
    void testInvalidUsernameTooShort1Char() {
        assertFalse(Player.isValidUsername("a"));
    }

    @Test
    void testInvalidUsernameTooLong21Chars() {
        assertFalse(Player.isValidUsername("a".repeat(21)));
    }

    @Test
    void testInvalidUsernameWithSpace() {
        assertFalse(Player.isValidUsername("player one"));
    }

    @Test
    void testInvalidUsernameWithExclamation() {
        assertFalse(Player.isValidUsername("player!"));
    }

    @Test
    void testInvalidUsernameWithAtSign() {
        assertFalse(Player.isValidUsername("player@fff"));
    }

    @Test
    void testInvalidUsernameWithHash() {
        assertFalse(Player.isValidUsername("player#aaaa"));
    }

    @Test
    void testInvalidUsernameWithDollar() {
        assertFalse(Player.isValidUsername("$money"));
    }

    @Test
    void testInvalidUsernameWithPercent() {
        assertFalse(Player.isValidUsername("aaaa%aaa"));
    }

    @Test
    void testInvalidUsernameWithDash() {
        assertFalse(Player.isValidUsername("aaa-aaa"));
    }

    @Test
    void testInvalidUsernameWithDot() {
        assertFalse(Player.isValidUsername("aaa.aaa"));
    }

    @Test
    void testInvalidUsernameLeadingSpace() {
        assertFalse(Player.isValidUsername(" player"));
    }

    @Test
    void testInvalidUsernameTrailingSpace() {
        assertFalse(Player.isValidUsername("player "));
    }

}