package com.relaxgaming.slotgame.gamble;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for GambleChoice enum.
 */
class GambleChoiceTest {
    
    @Test
    void testEnumValues() {
        GambleChoice[] choices = GambleChoice.values();
        assertEquals(2, choices.length);
        assertEquals(GambleChoice.GAMBLE, choices[0]);
        assertEquals(GambleChoice.COLLECT, choices[1]);
    }
    
    @Test
    void testValueOf() {
        assertEquals(GambleChoice.GAMBLE, GambleChoice.valueOf("GAMBLE"));
        assertEquals(GambleChoice.COLLECT, GambleChoice.valueOf("COLLECT"));
    }
}

