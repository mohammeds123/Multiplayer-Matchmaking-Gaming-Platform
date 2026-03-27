package ca.ucalgary.seng300.player;

import ca.ucalgary.seng300.Player;
import ca.ucalgary.seng300.Rank;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PlayerLoginLogoutTests {

    private Player player;

    @BeforeEach
    void setUp() {
        player = new Player();
        player.playerId = "1111";
        player.setUsername("testUser");
        player.setEmail("test@example.com");
        player.setPassword("Pass123");
        player.setRanking(Rank.BRONZE);
    }

    //Login Tests

    @Test
    void testPlayerStartsLoggedOut() {
        Player p = new Player();
        assertFalse(p.isLoggedIn());
    }

    @Test
    void testLoginSetsLoggedIn() {
        player.login();
        assertTrue(player.isLoggedIn());
    }

    @Test
    void testLoginTwiceStaysLoggedIn() {
        player.login();
        player.login();
        assertTrue(player.isLoggedIn());
    }

    /*          Not sure if we need these but could be a good same measure
    @Test
    void testLoginDoesNotAffectUsername() {
        player.login();
        assertEquals("testUser", player.getUsername());
    }

    @Test
    void testLoginDoesNotAffectEmail() {
        player.login();
        assertEquals("test@example.com", player.getEmail());
    }

    @Test
    void testLoginDoesNotAffectRanking() {
        player.login();
        assertEquals(Rank.BRONZE, player.getRanking());
    }
     */

    //Logout Tests

    @Test
    void testLogoutSetsLoggedOut() {
        player.login();
        player.logout();
        assertFalse(player.isLoggedIn());
    }

    @Test
    void testLogoutWithoutLoginStaysLoggedOut() {
        player.logout();
        assertFalse(player.isLoggedIn());
    }

    @Test
    void testLogoutTwiceStaysLoggedOut() {
        player.login();
        player.logout();
        player.logout();
        assertFalse(player.isLoggedIn());
    }

    //Login/Logout Cycle Tests

    @Test
    void testLoginLogoutCycle() {
        player.login();
        assertTrue(player.isLoggedIn());
        player.logout();
        assertFalse(player.isLoggedIn());
    }

    @Test
    void testLoginAfterLogout() {
        player.login();
        player.logout();
        player.login();
        assertTrue(player.isLoggedIn());
    }

    //Login State With Updates Tests because just in case

    @Test
    void testCanUpdateUsernameWhileLoggedIn() {
        player.login();
        player.updateUsername("testUser", "newUser");
        assertEquals("newUser", player.getUsername());
        assertTrue(player.isLoggedIn());
    }

    @Test
    void testCanUpdateEmailWhileLoggedIn() {
        player.login();
        player.updateEmail("testUser", "new@example.com");
        assertEquals("new@example.com", player.getEmail());
    }

    @Test
    void testCanUpdatePasswordWhileLoggedIn() {
        player.login();
        player.updatePassword("testUser", "NewPass");
        assertEquals("NewPass", player.getPassword());
    }

}
