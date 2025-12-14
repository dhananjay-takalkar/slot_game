package com.relaxgaming.slotgame.config;

/**
 * Game constants used throughout the application.
 * This class cannot be instantiated.
 */
public final class GameConstants {
    
    /** Size of the game grid (8x8) */
    public static final int GRID_SIZE = 8;
    
    /** Base bet amount in EUR */
    public static final double BASE_BET = 10.0;
    
    /** Minimum number of symbols required to form a winning cluster */
    public static final int MIN_CLUSTER_SIZE = 5;
    
    /** Probability of winning the gamble (50%) */
    public static final double GAMBLE_WIN_PROBABILITY = 0.5;
    
    /**
     * Private constructor to prevent instantiation.
     */
    private GameConstants() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}

