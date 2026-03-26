package ca.ucalgary.seng300.player;

import ca.ucalgary.seng300.Player;
import ca.ucalgary.seng300.Rank;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class RankTest {

    @Test
    void testBronzeExists() {
        assertEquals("BRONZE", Rank.BRONZE.name());
    }

    @Test
    void testSilverExists() {
        assertEquals("SILVER", Rank.SILVER.name());
    }

    @Test
    void testGoldExists() {
        assertEquals("GOLD", Rank.GOLD.name());
    }

    @Test
    void testPlatinumExists() {
        assertEquals("PLATINUM", Rank.PLATINUM.name());
    }

    @Test
    void testDiamondExists() {
        assertEquals("DIAMOND", Rank.DIAMOND.name());
    }

    @Test
    void testMasterExists() {
        assertEquals("MASTER", Rank.MASTER.name());
    }

    @Test
    void testGrandmasterExists() {
        assertEquals("GRANDMASTER", Rank.GRANDMASTER.name());
    }

    @Test
    void testTotalRankCount() {
        assertEquals(7, Rank.values().length);
    }
}
