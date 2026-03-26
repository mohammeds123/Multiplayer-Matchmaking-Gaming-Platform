package ca.ucalgary.seng300;

import java.util.List;

/**
 * Platform-level database stub per platform UML.
 * Internally delegates to the existing {@link DatabaseStub}.
 */
public class Database {
    private final DatabaseStub delegate = new DatabaseStub();

    public void saveMatchRecord(Object record) {
        if (record instanceof MatchRecord r) {
            delegate.saveMatchRecord(r.gameType, r.winner, r.loser, r.isDraw);
            return;
        }
        // fallback: accept any object for stub compatibility
        System.out.println("Saved match record: " + record);
    }

    public List<Object> fetchLeaderboard(String gameType) {
        return List.copyOf(delegate.fetchLeaderboard(gameType));
    }
}

