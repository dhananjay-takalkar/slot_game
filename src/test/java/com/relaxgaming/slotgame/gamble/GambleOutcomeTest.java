package com.relaxgaming.slotgame.gamble;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for GambleOutcome DTO.
 */
class GambleOutcomeTest {
    
    @Test
    void testCollectedFactory() {
        GambleOutcome outcome = GambleOutcome.collected(15.0);
        
        assertEquals(GambleChoice.COLLECT, outcome.getChoice());
        assertEquals(15.0, outcome.getOriginalAmount());
        assertEquals(15.0, outcome.getFinalAmount());
        assertFalse(outcome.isGambled());
        assertNull(outcome.getWon());
    }
    
    @Test
    void testFromGambleResultWin() {
        GambleResult result = new GambleResult(10.0, true, 20.0, 12345L);
        GambleOutcome outcome = GambleOutcome.fromGambleResult(result);
        
        assertEquals(GambleChoice.GAMBLE, outcome.getChoice());
        assertEquals(10.0, outcome.getOriginalAmount());
        assertEquals(20.0, outcome.getFinalAmount());
        assertTrue(outcome.isGambled());
        assertTrue(outcome.getWon());
    }
    
    @Test
    void testFromGambleResultLoss() {
        GambleResult result = new GambleResult(10.0, false, 0.0, 12345L);
        GambleOutcome outcome = GambleOutcome.fromGambleResult(result);
        
        assertEquals(GambleChoice.GAMBLE, outcome.getChoice());
        assertEquals(10.0, outcome.getOriginalAmount());
        assertEquals(0.0, outcome.getFinalAmount());
        assertTrue(outcome.isGambled());
        assertFalse(outcome.getWon());
    }
    
    @Test
    void testToString() {
        GambleOutcome outcome = GambleOutcome.collected(10.0);
        String toString = outcome.toString();
        
        assertTrue(toString.contains("GambleOutcome"));
        assertTrue(toString.contains("COLLECT"));
    }
}

