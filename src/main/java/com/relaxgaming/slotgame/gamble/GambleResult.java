package com.relaxgaming.slotgame.gamble;

/**
 * Immutable result of a gamble attempt.
 * Contains the original amount, outcome, and final amount.
 */
public class GambleResult {
    private final double originalAmount;
    private final boolean won;
    private final double finalAmount;
    private final long timestamp;
    
    /**
     * Creates a new gamble result.
     * 
     * @param originalAmount the amount that was gambled
     * @param won true if the gamble was won, false if lost
     * @param finalAmount the final amount after gamble (2x or 0)
     * @param timestamp when the gamble occurred
     */
    public GambleResult(double originalAmount, boolean won, double finalAmount, long timestamp) {
        this.originalAmount = originalAmount;
        this.won = won;
        this.finalAmount = finalAmount;
        this.timestamp = timestamp;
    }
    
    /**
     * Gets the original amount that was gambled.
     * 
     * @return the original amount
     */
    public double getOriginalAmount() {
        return originalAmount;
    }
    
    /**
     * Checks if the gamble was won.
     * 
     * @return true if won, false if lost
     */
    public boolean isWon() {
        return won;
    }
    
    /**
     * Gets the final amount after gamble.
     * If won: originalAmount * 2
     * If lost: 0.0
     * 
     * @return the final amount
     */
    public double getFinalAmount() {
        return finalAmount;
    }
    
    /**
     * Gets the timestamp when the gamble occurred.
     * 
     * @return the timestamp
     */
    public long getTimestamp() {
        return timestamp;
    }
    
    @Override
    public String toString() {
        return "GambleResult{" +
                "originalAmount=" + originalAmount +
                ", won=" + won +
                ", finalAmount=" + finalAmount +
                '}';
    }
}

