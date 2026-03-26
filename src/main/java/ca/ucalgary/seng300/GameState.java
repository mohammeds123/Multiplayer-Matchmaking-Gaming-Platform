package ca.ucalgary.seng300;

public class GameState {
    public String gameType;
    public GameStatus status;
    public int activePlayerIndex;
    public Object boardPayload;

    public GameState(String gameType, GameStatus status, int activePlayerIndex, Object boardPayload) {
        this.gameType = gameType;
        this.status = status;
        this.activePlayerIndex = activePlayerIndex;
        this.boardPayload = boardPayload;
    }


    public String getGameType() {
        return gameType;
    }

    public GameStatus getGameStatus() {
        return status;
    }

    public int getActivePlayerIndex() {
        return activePlayerIndex;
    }

    public Object getBoardPayLoad() {
        return boardPayload;
    }

    public void setBoardPayLoad(Object boardPayLoad) {
        this.boardPayload = boardPayLoad;
    }

    public void setGameStatus(GameStatus gameStatus) {
        this.status = gameStatus;
    }

    public void setActivePlayerIndex(int activePlayerIndex) {
        this.activePlayerIndex = activePlayerIndex;
    }
}
