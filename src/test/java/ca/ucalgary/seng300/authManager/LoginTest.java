package ca.ucalgary.seng300.authManager;

import ca.ucalgary.seng300.PlayerProfile;
import ca.ucalgary.seng300.Service.AuthManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

public class LoginTest {

    private AuthManager authManager;

    @BeforeEach
    void setUp() {
        authManager = new AuthManager();
    }

    @Test
    void loginTest() {

        // act
        String username = "someTestUser";

        // action
        PlayerProfile playerProfile = authManager.login(username);

        // assert
        assert playerProfile != null;
    }

    @Test
    void getActivePlayersTest() {

        // act
        String username = "someTestUser";

        // action
        PlayerProfile playerProfile = authManager.login(username);
        List<PlayerProfile> activePlayers = authManager.getActivePlayers();

        // assert
        assert playerProfile != null;
        assert activePlayers.size() == 1;
    }

}
