package com.relaxgaming.slotgame.simulation;

/**
 * Strategy for gamble decisions during simulation.
 */
public enum GambleStrategy {
    /**
     * Never gamble, always collect winnings.
     */
    NEVER,
    
    /**
     * Always gamble when there are winnings.
     */
    ALWAYS,
    
    /**
     * Randomly gamble 50% of the time.
     */
    RANDOM_50_50
}

