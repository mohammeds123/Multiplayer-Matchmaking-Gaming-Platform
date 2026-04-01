package ca.ucalgary.seng300.player;

import ca.ucalgary.seng300.Player;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for player ID validation and uniqueness.
 *
 * A valid player ID:
 *   - Must be exactly 4 digits long (e.g. "0001", "1234", "9999")
 *   - Can only contain whole numbers (0-9)
 *   - Must be unique in the database (no two players can share the same ID)
 */

public class PlayerIDValidationTest {
}
