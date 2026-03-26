package ca.ucalgary.seng300;

public class MatchRecord {
    public final String gameType;
    public final PlayerProfile winner;
    public final PlayerProfile loser;
    public final boolean isDraw;

    public MatchRecord(String gameType, PlayerProfile winner, PlayerProfile loser, boolean isDraw) {
        this.gameType = gameType;
        this.winner = winner;
        this.loser = loser;
        this.isDraw = isDraw;
    }
}

