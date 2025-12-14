package com.relaxgaming.slotgame.gamble;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for GambleManager.
 */
class GambleManagerTest {
    private GambleManager manager;
    private GambleEngine engine;
    
    @BeforeEach
    void setUp() {
        engine = new GambleEngine(new Random(123L), 0.5);
        manager = new GambleManager(engine);
    }
    
    @Test
    void testCollectChoice() {
        GambleOutcome outcome = manager.processGambleChoice(10.0, GambleChoice.COLLECT);
        
        assertEquals(GambleChoice.COLLECT, outcome.getChoice());
        assertFalse(outcome.isGambled());
        assertEquals(10.0, outcome.getOriginalAmount());
        assertEquals(10.0, outcome.getFinalAmount());
        assertNull(outcome.getWon());
    }
    
    @Test
    void testGambleChoice() {
        // Try gamble multiple times until we get a result
        boolean foundResult = false;
        for (int i = 0; i < 100; i++) {
            GambleOutcome outcome = manager.processGambleChoice(10.0, GambleChoice.GAMBLE);
            
            if (outcome.isGambled()) {
                assertEquals(GambleChoice.GAMBLE, outcome.getChoice());
                assertTrue(outcome.isGambled());
                assertEquals(10.0, outcome.getOriginalAmount());
                assertNotNull(outcome.getWon());
                
                // Final amount should be 0 or 20
                assertTrue(outcome.getFinalAmount() == 0.0 || outcome.getFinalAmount() == 20.0);
                foundResult = true;
                break;
            }
        }
        assertTrue(foundResult);
    }
    
    @Test
    void testGambleChoiceWin() {
        // Find a gamble that wins
        boolean foundWin = false;
        for (int i = 0; i < 100; i++) {
            GambleOutcome outcome = manager.processGambleChoice(10.0, GambleChoice.GAMBLE);
            if (outcome.isGambled() && outcome.getWon()) {
                assertEquals(20.0, outcome.getFinalAmount());
                foundWin = true;
                break;
            }
        }
        assertTrue(foundWin, "Should find a win in 100 attempts");
    }
    
    @Test
    void testGambleChoiceLoss() {
        // Find a gamble that loses
        boolean foundLoss = false;
        for (int i = 0; i < 100; i++) {
            GambleOutcome outcome = manager.processGambleChoice(10.0, GambleChoice.GAMBLE);
            if (outcome.isGambled() && !outcome.getWon()) {
                assertEquals(0.0, outcome.getFinalAmount());
                foundLoss = true;
                break;
            }
        }
        assertTrue(foundLoss, "Should find a loss in 100 attempts");
    }
    
    @Test
    void testDifferentAmounts() {
        double[] amounts = {5.0, 15.0, 50.0, 100.0};
        
        for (double amount : amounts) {
            GambleOutcome outcome = manager.processGambleChoice(amount, GambleChoice.COLLECT);
            assertEquals(amount, outcome.getFinalAmount());
        }
    }
    
    @Test
    void testGetEngine() {
        assertEquals(engine, manager.getEngine());
    }
}

