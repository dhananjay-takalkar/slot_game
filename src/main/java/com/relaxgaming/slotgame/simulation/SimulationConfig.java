package com.relaxgaming.slotgame.simulation;

/**
 * Configuration for running a simulation.
 */
public class SimulationConfig {
    private final int numberOfRounds;
    private final double betAmount;
    private final Long randomSeed;  // null for random
    private final boolean collectDetailedStats;
    private final ProgressReporter progressReporter;
    
    private SimulationConfig(Builder builder) {
        this.numberOfRounds = builder.numberOfRounds;
        this.betAmount = builder.betAmount;
        this.randomSeed = builder.randomSeed;
        this.collectDetailedStats = builder.collectDetailedStats;
        this.progressReporter = builder.progressReporter;
    }
    
    public int getNumberOfRounds() {
        return numberOfRounds;
    }
    
    public double getBetAmount() {
        return betAmount;
    }
    
    public Long getRandomSeed() {
        return randomSeed;
    }
    
    public boolean isCollectDetailedStats() {
        return collectDetailedStats;
    }
    
    public ProgressReporter getProgressReporter() {
        return progressReporter;
    }
    
    /**
     * Creates a new builder for simulation configuration.
     * 
     * @return a new builder instance
     */
    public static Builder builder() {
        return new Builder();
    }
    
    /**
     * Builder for SimulationConfig.
     */
    public static class Builder {
        private int numberOfRounds = 1000;
        private double betAmount = 10.0;
        private Long randomSeed = null;
        private boolean collectDetailedStats = true;
        private ProgressReporter progressReporter = null;
        
        public Builder numberOfRounds(int numberOfRounds) {
            this.numberOfRounds = numberOfRounds;
            return this;
        }
        
        public Builder betAmount(double betAmount) {
            this.betAmount = betAmount;
            return this;
        }
        
        public Builder randomSeed(Long randomSeed) {
            this.randomSeed = randomSeed;
            return this;
        }
        
        public Builder collectDetailedStats(boolean collectDetailedStats) {
            this.collectDetailedStats = collectDetailedStats;
            return this;
        }
        
        public Builder progressReporter(ProgressReporter progressReporter) {
            this.progressReporter = progressReporter;
            return this;
        }
        
        public SimulationConfig build() {
            if (numberOfRounds <= 0) {
                throw new IllegalArgumentException("Number of rounds must be positive");
            }
            if (betAmount <= 0) {
                throw new IllegalArgumentException("Bet amount must be positive");
            }
            return new SimulationConfig(this);
        }
    }
}

