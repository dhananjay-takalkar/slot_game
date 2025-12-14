package com.relaxgaming.slotgame.config;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for GameConstants class.
 */
class GameConstantsTest {
    
    @Test
    void testGridSize() {
        assertEquals(8, GameConstants.GRID_SIZE);
    }
    
    @Test
    void testBaseBet() {
        assertEquals(10.0, GameConstants.BASE_BET, 0.001);
    }
    
    @Test
    void testMinClusterSize() {
        assertEquals(5, GameConstants.MIN_CLUSTER_SIZE);
    }
    
    @Test
    void testGambleWinProbability() {
        assertEquals(0.5, GameConstants.GAMBLE_WIN_PROBABILITY, 0.001);
    }
    
    @Test
    void testCannotInstantiate() {
        // Verify that attempting to instantiate throws exception
        try {
            var constructor = GameConstants.class.getDeclaredConstructor();
            constructor.setAccessible(true);
            constructor.newInstance();
            fail("Expected an exception to be thrown");
        } catch (Exception e) {
            // Reflection wraps the exception in InvocationTargetException
            assertTrue(e.getCause() instanceof UnsupportedOperationException);
        }
    }
}

