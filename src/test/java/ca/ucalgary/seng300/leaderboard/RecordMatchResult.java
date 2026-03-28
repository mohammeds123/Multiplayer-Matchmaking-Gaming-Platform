package ca.ucalgary.seng300.leaderboard;

import ca.ucalgary.seng300.Player;
import ca.ucalgary.seng300.PlayerProfile;
import ca.ucalgary.seng300.Service.LeaderboardManager;
import ca.ucalgary.seng300.Stubs.DatabaseStub;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class RecordMatchResult {

    LeaderboardManager leaderboardManager;
    DatabaseStub databaseStub;

    @BeforeEach
    void setUp() {
        databaseStub = new DatabaseStub();
        leaderboardManager = new LeaderboardManager(databaseStub);
    }

    @Test
    void recordMatchResult() {

        // arrange
        String gameType = "testGameType";
        PlayerProfile winner = new PlayerProfile("1", "user1");
        PlayerProfile loser = new PlayerProfile("2", "user2");
        boolean isDraw = false;

        // act
        leaderboardManager.recordMatchResult(gameType,winner,loser,isDraw);

        // assert - need to mock the database and assert on value given by mock database

    }
}