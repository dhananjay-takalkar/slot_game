package com.relaxgaming.slotgame.gamble;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for GambleResult DTO.
 */
class GambleResultTest {
    
    @Test
    void testConstructorAndGettersWin() {
        GambleResult result = new GambleResult(10.0, true, 20.0, 12345L);
        
        assertEquals(10.0, result.getOriginalAmount());
        assertTrue(result.isWon());
        assertEquals(20.0, result.getFinalAmount());
        assertEquals(12345L, result.getTimestamp());
    }
    
    @Test
    void testConstructorAndGettersLoss() {
        GambleResult result = new GambleResult(10.0, false, 0.0, 12345L);
        
        assertEquals(10.0, result.getOriginalAmount());
        assertFalse(result.isWon());
        assertEquals(0.0, result.getFinalAmount());
    }
    
    @Test
    void testToString() {
        GambleResult result = new GambleResult(10.0, true, 20.0, 12345L);
        String toString = result.toString();
        
        assertTrue(toString.contains("GambleResult"));
        assertTrue(toString.contains("10.0"));
        assertTrue(toString.contains("true"));
        assertTrue(toString.contains("20.0"));
    }
}

