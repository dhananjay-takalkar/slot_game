package com.relaxgaming.slotgame.gamble;

import java.util.Random;

/**
 * Engine for performing double-or-nothing gamble.
 * Uses 50/50 probability by default.
 */
public class GambleEngine {
    private final Random random;
    private final double winProbability;
    
    /**
     * Creates a new gamble engine.
     * 
     * @param random the random number generator
     * @param winProbability the probability of winning (0.5 for 50%)
     */
    public GambleEngine(Random random, double winProbability) {
        if (winProbability < 0 || winProbability > 1) {
            throw new IllegalArgumentException("Win probability must be between 0 and 1");
        }
        this.random = random;
        this.winProbability = winProbability;
    }
    
    /**
     * Creates a new gamble engine with 50% win probability.
     * 
     * @param random the random number generator
     */
    public GambleEngine(Random random) {
        this(random, 0.5);
    }
    
    /**
     * Performs a gamble on the given amount.
     * 
     * Algorithm:
     * 1. Generate random value [0.0, 1.0)
     * 2. If value < winProbability: player wins (doubles amount)
     * 3. Otherwise: player loses (loses all)
     * 
     * @param amount the amount to gamble
     * @return gamble result with outcome
     */
    public GambleResult performGamble(double amount) {
        // Generate random number [0.0, 1.0)
        double randomValue = random.nextDouble();
        
        // Check if win
        boolean won = randomValue < winProbability;
        
        // Calculate final amount
        double finalAmount = won ? amount * 2.0 : 0.0;
        
        // Return result
        return new GambleResult(amount, won, finalAmount, System.currentTimeMillis());
    }
    
    /**
     * Gets the win probability.
     * 
     * @return the win probability
     */
    public double getWinProbability() {
        return winProbability;
    }
}

