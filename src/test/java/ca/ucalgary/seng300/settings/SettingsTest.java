package ca.ucalgary.seng300.settings;
import ca.ucalgary.seng300.PlayerProfile;
import ca.ucalgary.seng300.Stubs.DatabaseStub;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ca.ucalgary.seng300.Settings;
import static org.junit.jupiter.api.Assertions.*;

class SettingsTest {

    private PlayerProfile player;
    private DatabaseStub database;
    private Settings settings;

    @BeforeEach
    void setUp() {
        // Assuming Player has basic constructor
        player = new PlayerProfile("user1", "email@test.com");
        database = new DatabaseStub();

        settings = new Settings(player, database);
    }

    // -------------------------
    // deleteAccount Tests

    @Test
    void deleteAccount_correctPassword_returnsTrue() {
        boolean result = settings.deleteAccount("password123");

        assertTrue(result);
    }

    @Test
    void deleteAccount_wrongPassword_returnsFalse() {
        boolean result = settings.deleteAccount("wrong");

        assertFalse(result);
    }

    // -------------------------
    // changeUsername Tests

    @Test
    void changeUsername_validUsername_returnsTrue() {
        boolean result = settings.changeUsername("newUser");

        assertTrue(result);
    }

    @Test
    void changeUsername_emptyUsername_returnsFalse() {
        boolean result = settings.changeUsername("");

        assertFalse(result);
    }

    // -------------------------
    // changeEmail Tests

    @Test
    void changeEmail_validEmail_returnsTrue() {
        boolean result = settings.changeEmail("new@email.com");

        assertTrue(result);
    }

    @Test
    void changeEmail_invalidEmail_returnsFalse() {
        boolean result = settings.changeEmail("invalid-email");

        assertFalse(result);
    }

    // -------------------------
    // changePassword Tests

    @Test
    void changePassword_correctOldPassword_validNewPassword_returnsTrue() {
        boolean result = settings.changePassword("password123", "newPass123");

        assertTrue(result);
    }

    @Test
    void changePassword_wrongOldPassword_returnsFalse() {
        boolean result = settings.changePassword("wrong", "newPass123");

        assertFalse(result);
    }

    @Test
    void changePassword_invalidNewPassword_returnsFalse() {
        boolean result = settings.changePassword("password123", "");

        assertFalse(result);
    }

    // -------------------------
    // logout Tests

    @Test
    void logout_alwaysReturnsTrue() {
        boolean result = settings.logout();

        assertTrue(result);
    }
}