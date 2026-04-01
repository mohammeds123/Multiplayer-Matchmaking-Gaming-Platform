package ca.ucalgary.seng300.player;

import ca.ucalgary.seng300.Player;
import ca.ucalgary.seng300.Rank;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


/**
 * Tests for Player object creation, field initialization, and basic getter/setter behavior.
 * Validates that player profiles are constructed correctly with all expected fields.
 */

public class PlayerCreationTest {

    private Player player;

    @BeforeEach
    void setUp() {
        player = new Player();
        player.playerId = "1111";
        player.setUsername("testUser");
        player.setEmail("test@example.com");
        player.setPassword("Welcome123");
        player.setRanking(Rank.BRONZE);
    }

    // Getter tests

    @Test
    void testGetUsername() {
        assertEquals("testUser", player.getUsername());
    }

    @Test
    void testGetEmail() {
        assertEquals("test@example.com", player.getEmail());
    }

    @Test
    void testGetPassword() {
        assertEquals("Pass123", player.getPassword());
    }

    @Test
    void testGetRanking() {
        assertEquals(Rank.BRONZE, player.getRanking());
    }

    @Test
    void testGetPlayerId() {
        assertEquals("1111", player.playerId);
    }

    // Setter Tests

    @Test
    void testSetUsername() {
        player.setUsername("newUser");
        assertEquals("newUser", player.getUsername());
    }

    @Test
    void testSetEmail() {
        player.setEmail("new@example.com");
        assertEquals("new@example.com", player.getEmail());
    }

    @Test
    void testSetPassword() {
        player.setPassword("NewPass456");
        assertEquals("NewPass456", player.getPassword());
    }

    @Test
    void testSetRankingSimple() {
        player.setRanking(Rank.GOLD);
        assertEquals(Rank.GOLD, player.getRanking());
    }

    //Rank Variants Tests

    @Test
    void testSetRankingSilver() {
        player.setRanking(Rank.SILVER);
        assertEquals(Rank.SILVER, player.getRanking());
    }

    @Test
    void testSetRankingPlatinum() {
        player.setRanking(Rank.PLATINUM);
        assertEquals(Rank.PLATINUM, player.getRanking());
    }

    @Test
    void testSetRankingDiamond() {
        player.setRanking(Rank.DIAMOND);
        assertEquals(Rank.DIAMOND, player.getRanking());
    }

    @Test
    void testSetRankingMaster() {
        player.setRanking(Rank.MASTER);
        assertEquals(Rank.MASTER, player.getRanking());
    }

    @Test
    void testSetRankingGrandmaster() {
        player.setRanking(Rank.GRANDMASTER);
        assertEquals(Rank.GRANDMASTER, player.getRanking());
    }


    //Default Constructor Tests

    @Test
    void testDefaultConstructorCreatesPlayerWithNullUsername() {
        Player defaultPlayer = new Player();
        assertNull(defaultPlayer.getUsername());
    }

    @Test
    void testDefaultConstructorCreatesPlayerWithNullEmail() {
        Player defaultPlayer = new Player();
        assertNull(defaultPlayer.getEmail());
    }

    @Test
    void testDefaultConstructorCreatesPlayerWithNullPassword() {
        Player defaultPlayer = new Player();
        assertNull(defaultPlayer.getPassword());
    }

    @Test
    void testDefaultConstructorCreatesPlayerWithNullRanking() {
        Player defaultPlayer = new Player();
        assertNull(defaultPlayer.getRanking(),
                "Default constructor should leave ranking as null");
    }

    @Test
    void testDefaultConstructorNotLoggedIn() {
        Player defaultPlayer = new Player();
        assertFalse(defaultPlayer.isLoggedIn());
    }

    @Test
    void testPlayerIdDefaultsToNull() {
        Player defaultPlayer = new Player();
        assertNull(defaultPlayer.playerId);
    }

    //PlayerId Tests

    @Test
    void testPlayerIdCanBeSetDirectly() {
        player.playerId = "PLAYER_001";
        assertEquals("PLAYER_001", player.playerId,
                "playerId is public and should be settable directly");
    }


    /*  NOT SURE HOW WE WANT TO DEAL WITH EMPTY OR WEIRD IDS YET, WILL COME BACK LATER
    @Test
    void testPlayerIdAcceptsEmptyString() {
        player.playerId = "";
        assertEquals("", player.playerId,
                "playerId should accept an empty string value");
    }
     */

    @Test
    void testPlayerIdCanBeOverwritten() {
        player.playerId = "FIRST_ID";
        player.playerId = "SECOND_ID";
        assertEquals("SECOND_ID", player.playerId,
                "playerId should reflect the most recently assigned value");
    }

    //Player Rank Assignment Tests

    @Test
    void testPlayerCanHoldEveryRank() {
        Player player = new Player();
        for (Rank rank : Rank.values()) {
            player.setRanking(rank);
            assertEquals(rank, player.getRanking());
        }
    }

    @Test
    void testPlayerRankCanBePromoted() {
        Player player = new Player();
        player.setRanking(Rank.BRONZE);
        assertEquals(Rank.BRONZE, player.getRanking());

        player.setRanking(Rank.SILVER);
        assertEquals(Rank.SILVER, player.getRanking());
    }

    @Test
    void testPlayerRankCanBeDemoted() {
        Player player = new Player();
        player.setRanking(Rank.DIAMOND);
        assertEquals(Rank.DIAMOND, player.getRanking());

        player.setRanking(Rank.GOLD);
        assertEquals(Rank.GOLD, player.getRanking());
    }

    //Edge Case Tests

    @Test
    void testSetUsernameWithSpaces() { // going to change these to throw exceptions later
        player.setUsername("test user name");
        assertEquals("test user name", player.getUsername());
    }

    @Test
    void testSetUsernameWithSpecialCharacters() { // going to change these to throw exceptions later
        player.setUsername("user@#$%");
        assertEquals("user@#$%", player.getUsername());
    }

    @Test
    void testSetEmailWithLongValue() {
        String longEmail = "a".repeat(100) + "@example.com";
        player.setEmail(longEmail);
        assertEquals(longEmail, player.getEmail());
    }

    @Test
    void testTwoPlayersAreIndependent() {
        Player p2 = new Player();
        p2.setUsername("otherUser");
        p2.setEmail("other@example.com");

        assertEquals("testUser", player.getUsername());
        assertEquals("otherUser", p2.getUsername());
    }
}