package ca.ucalgary.seng300;

import java.util.List;

public class LeaderboardManager {
    private final Database database;

    public LeaderboardManager(Database database) {
        this.database = database;
    }

    public void recordMatchResult(String gameType, PlayerProfile winner, PlayerProfile loser, boolean isDraw) {
        database.saveMatchRecord(new MatchRecord(gameType, winner, loser, isDraw));
    }

    public List<PlayerProfile> getTopPlayers(String gameType) {
        // Database UML returns List<Object>; our stub stores PlayerProfile objects.
        return database.fetchLeaderboard(gameType).stream()
                .filter(PlayerProfile.class::isInstance)
                .map(PlayerProfile.class::cast)
                .toList();
    }
}

