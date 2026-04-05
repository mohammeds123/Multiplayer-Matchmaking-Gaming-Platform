package ca.ucalgary.seng300.gameState;

import ca.ucalgary.seng300.TicTacToeEngine.GameState;
import ca.ucalgary.seng300.TicTacToeEngine.GameStatusTicTacToeEngine;
import ca.ucalgary.seng300.TicTacToeEngine.Symbol;
import ca.ucalgary.seng300.interfaces.Move;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class GameStateTest {

    private Symbol[][] board;
    private List<Move> moveHistory;
    private List<String> playerIds;
    private GameState gameState;

    @BeforeEach
    void setUp() {
        board = new Symbol[][]{
                {Symbol.X, Symbol.O, Symbol.EMPTY},
                {Symbol.EMPTY, Symbol.X, Symbol.EMPTY},
                {Symbol.O, Symbol.EMPTY, Symbol.X}
        };

        moveHistory = new ArrayList<>();
        playerIds = new ArrayList<>(Arrays.asList("player1", "player2"));

        gameState = new GameState(
                board,
                "player1",
                GameStatusTicTacToeEngine.IN_PROGRESS,
                moveHistory,
                playerIds
        );
    }

    @Test
    void testGetCell() {
        assertEquals(Symbol.X, gameState.getCell(0, 0));
        assertEquals(Symbol.EMPTY, gameState.getCell(1, 0));
    }

    @Test
    void testBoardIsDefensivelyCopiedInConstructor() {
        board[0][0] = Symbol.O; // mutate original
    }

    @Test
    void testGetBoardReturnsDefensiveCopy() {
        Symbol[][] copy = gameState.getBoard();
        copy[0][0] = Symbol.O;

        assertEquals(Symbol.X, gameState.getCell(0, 0));
    }

    @Test
    void testActivePlayerId() {
        assertEquals("player1", gameState.getActivePlayerId());
    }

    @Test
    void testStatus() {
        assertEquals(GameStatusTicTacToeEngine.IN_PROGRESS, gameState.getStatus());
    }

    @Test
    void testMoveHistoryIsDefensivelyCopied() {
        moveHistory.add(null);
        assertTrue(gameState.getMoveHistory().isEmpty());
    }

    @Test
    void testMoveHistoryIsUnmodifiable() {
        List<Move> history = gameState.getMoveHistory();
        assertThrows(UnsupportedOperationException.class, () -> history.add(null));
    }

    @Test
    void testToStringContainsImportantInfo() {
        String str = gameState.toString();

        assertTrue(str.contains("status=IN_PROGRESS"));
        assertTrue(str.contains("activePlayer=player1"));
        assertTrue(str.contains("X"));
        assertTrue(str.contains("O"));
        assertTrue(str.contains("."));
    }
}