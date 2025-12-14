package com.relaxgaming.slotgame.gamble;

import org.junit.jupiter.api.Test;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for GambleEngine.
 */
class GambleEngineTest {
    
    @Test
    void testGambleWin() {
        // Use seeded Random that produces low value (< 0.5)
        Random seededRandom = new Random(123L);
        GambleEngine engine = new GambleEngine(seededRandom, 0.5);
        
        // Find a seed that produces a win
        boolean foundWin = false;
        for (int i = 0; i < 100; i++) {
            GambleResult result = engine.performGamble(10.0);
            if (result.isWon()) {
                assertEquals(10.0, result.getOriginalAmount());
                assertEquals(20.0, result.getFinalAmount());
                foundWin = true;
                break;
            }
        }
        assertTrue(foundWin, "Should find at least one win in 100 attempts");
    }
    
    @Test
    void testGambleLose() {
        // Use seeded Random
        Random seededRandom = new Random(456L);
        GambleEngine engine = new GambleEngine(seededRandom, 0.5);
        
        // Find a seed that produces a loss
        boolean foundLoss = false;
        for (int i = 0; i < 100; i++) {
            GambleResult result = engine.performGamble(10.0);
            if (!result.isWon()) {
                assertEquals(10.0, result.getOriginalAmount());
                assertEquals(0.0, result.getFinalAmount());
                foundLoss = true;
                break;
            }
        }
        assertTrue(foundLoss, "Should find at least one loss in 100 attempts");
    }
    
    @Test
    void testGambleProbability() {
        // Run 10,000 gambles to verify 50/50 probability
        GambleEngine engine = new GambleEngine(new Random(), 0.5);
        int wins = 0;
        int losses = 0;
        
        for (int i = 0; i < 10000; i++) {
            GambleResult result = engine.performGamble(10.0);
            if (result.isWon()) {
                wins++;
            } else {
                losses++;
            }
        }
        
        // Expected: ~5000 wins, ~5000 losses (±5% variance = 4750-5250)
        assertTrue(wins >= 4750 && wins <= 5250, 
            "Win rate should be ~50% (4750-5250), got: " + wins);
        assertTrue(losses >= 4750 && losses <= 5250, 
            "Loss rate should be ~50% (4750-5250), got: " + losses);
        assertEquals(10000, wins + losses);
    }
    
    @Test
    void testGambleZeroAmount() {
        GambleEngine engine = new GambleEngine(new Random(123L), 0.5);
        GambleResult result = engine.performGamble(0.0);
        
        assertEquals(0.0, result.getOriginalAmount());
        assertEquals(0.0, result.getFinalAmount()); // 0 * 2 = 0 or 0
    }
    
    @Test
    void testGambleLargeAmount() {
        GambleEngine engine = new GambleEngine(new Random(123L), 0.5);
        
        // Find a win to test doubling
        boolean foundWin = false;
        for (int i = 0; i < 100; i++) {
            GambleResult result = engine.performGamble(1000000.0);
            if (result.isWon()) {
                assertEquals(2000000.0, result.getFinalAmount(), 0.001);
                foundWin = true;
                break;
            }
        }
        assertTrue(foundWin);
    }
    
    @Test
    void testExpectedValueZero() {
        // Run many gambles and verify expected value is ~0 (fair game)
        GambleEngine engine = new GambleEngine(new Random(), 0.5);
        double totalBet = 0.0;
        double totalReturn = 0.0;
        
        for (int i = 0; i < 10000; i++) {
            double betAmount = 10.0;
            GambleResult result = engine.performGamble(betAmount);
            totalBet += betAmount;
            totalReturn += result.getFinalAmount();
        }
        
        // Expected value: (0.5 * 2 * bet) + (0.5 * 0) = bet
        // So total return should be ~= total bet
        double ratio = totalReturn / totalBet;
        assertTrue(ratio >= 0.95 && ratio <= 1.05, 
            "Expected value should be ~1.0 (fair game), got: " + ratio);
    }
    
    @Test
    void testDifferentAmounts() {
        Random seededRandom = new Random(789L);
        GambleEngine engine = new GambleEngine(seededRandom, 0.5);
        
        // Test various amounts
        double[] amounts = {5.0, 10.0, 50.0, 100.0, 1000.0};
        
        for (double amount : amounts) {
            GambleResult result = engine.performGamble(amount);
            assertEquals(amount, result.getOriginalAmount());
            // Final amount should be either 0 or 2x original
            assertTrue(result.getFinalAmount() == 0.0 || 
                      Math.abs(result.getFinalAmount() - amount * 2) < 0.001);
        }
    }
    
    @Test
    void testInvalidProbability() {
        Random random = new Random();
        
        assertThrows(IllegalArgumentException.class, () -> {
            new GambleEngine(random, -0.1);
        });
        
        assertThrows(IllegalArgumentException.class, () -> {
            new GambleEngine(random, 1.5);
        });
    }
    
    @Test
    void testDefaultConstructor() {
        GambleEngine engine = new GambleEngine(new Random());
        assertEquals(0.5, engine.getWinProbability());
    }
    
    @Test
    void testCustomProbability() {
        GambleEngine engine = new GambleEngine(new Random(), 0.7);
        assertEquals(0.7, engine.getWinProbability());
    }
}

