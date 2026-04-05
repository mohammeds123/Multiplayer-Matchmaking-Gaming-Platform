package ca.ucalgary.seng300.gameState;

import ca.ucalgary.seng300.TicTacToeEngine.GameState;
import ca.ucalgary.seng300.TicTacToeEngine.GameStatusTicTacToeEngine;
import ca.ucalgary.seng300.TicTacToeEngine.Symbol;
import ca.ucalgary.seng300.interfaces.Move;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class TicTacToeGameStateTest {

    private Symbol[][] board;
    private List<Move> moveHistory;
    private List<String> playerIds;
    private GameState gameState;

    @BeforeEach
    void init() {
        board = new Symbol[][]{
                {Symbol.X, Symbol.O, Symbol.EMPTY},
                {Symbol.EMPTY, Symbol.X, Symbol.EMPTY},
                {Symbol.O, Symbol.EMPTY, Symbol.X}
        };

        moveHistory = new ArrayList<>();
        playerIds = new ArrayList<>(Arrays.asList("p1", "p2"));

        gameState = new GameState(
                board,
                "p1",
                GameStatusTicTacToeEngine.IN_PROGRESS,
                moveHistory,
                playerIds
        );
    }

    // -------------------------
    // Board Tests

    @Test
    void getCell_returnsCorrectSymbol() {
        assertEquals(Symbol.X, gameState.getCell(0, 0));
        assertEquals(Symbol.O, gameState.getCell(0, 1));
        assertEquals(Symbol.EMPTY, gameState.getCell(1, 0));
    }

    @Test
    void constructor_defensiveCopy_boardNotAffectedByExternalChange() {
        board[0][0] = Symbol.O;

        assertEquals(Symbol.X, gameState.getCell(0, 0));
    }

    @Test
    void getBoard_returnsDeepCopy_notSameReference() {
        Symbol[][] copy = gameState.getBoard();

        assertNotSame(board, copy);
        assertNotSame(board[0], copy[0]);
    }

    @Test
    void getBoard_modifyingReturnedBoard_doesNotAffectState() {
        Symbol[][] copy = gameState.getBoard();
        copy[0][0] = Symbol.O;

        assertEquals(Symbol.X, gameState.getCell(0, 0));
    }

    // -------------------------
    // Basic Getters

    @Test
    void getActivePlayerId_returnsCorrectValue() {
        assertEquals("p1", gameState.getActivePlayerId());
    }

    @Test
    void getStatus_returnsCorrectValue() {
        assertEquals(GameStatusTicTacToeEngine.IN_PROGRESS, gameState.getStatus());
    }

    // -------------------------
    // Move History Tests

    @Test
    void constructor_defensiveCopy_moveHistoryNotAffected() {
        moveHistory.add(null);

        assertTrue(gameState.getMoveHistory().isEmpty());
    }

    @Test
    void getMoveHistory_returnsUnmodifiableList() {
        List<Move> history = gameState.getMoveHistory();

        assertThrows(UnsupportedOperationException.class, () -> history.add(null));
    }

    // -------------------------
    // toString Tests

    @Test
    void toString_containsGameInfoAndBoardRepresentation() {
        String output = gameState.toString();

        assertTrue(output.contains("status=IN_PROGRESS"));
        assertTrue(output.contains("activePlayer=p1"));

        // Board symbols
        assertTrue(output.contains("X"));
        assertTrue(output.contains("O"));
        assertTrue(output.contains("."));
    }
}