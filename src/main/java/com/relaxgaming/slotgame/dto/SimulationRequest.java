package com.relaxgaming.slotgame.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Request DTO for running a simulation.
 */
public class SimulationRequest {
    @JsonProperty("numberOfRounds")
    private int numberOfRounds;

    @JsonProperty("betAmount")
    private double betAmount;

    @JsonProperty("randomSeed")
    private Long randomSeed; // Optional, null for random

    @JsonProperty("collectDetailedStats")
    private boolean collectDetailedStats = true;

    /**
     * Default constructor for Jackson.
     */
    public SimulationRequest() {
    }

    /**
     * Creates a new simulation request.
     * 
     * @param numberOfRounds       number of rounds to simulate
     * @param betAmount            bet amount per round
     * @param randomSeed           optional random seed (null for random)
     * @param collectDetailedStats whether to collect detailed statistics
     */
    public SimulationRequest(int numberOfRounds, double betAmount, Long randomSeed, boolean collectDetailedStats) {
        this.numberOfRounds = numberOfRounds;
        this.betAmount = betAmount;
        this.randomSeed = randomSeed;
        this.collectDetailedStats = collectDetailedStats;
    }

    public int getNumberOfRounds() {
        return numberOfRounds;
    }

    public void setNumberOfRounds(int numberOfRounds) {
        this.numberOfRounds = numberOfRounds;
    }

    public double getBetAmount() {
        return betAmount;
    }

    public void setBetAmount(double betAmount) {
        this.betAmount = betAmount;
    }

    public Long getRandomSeed() {
        return randomSeed;
    }

    public void setRandomSeed(Long randomSeed) {
        this.randomSeed = randomSeed;
    }

    public boolean isCollectDetailedStats() {
        return collectDetailedStats;
    }

    public void setCollectDetailedStats(boolean collectDetailedStats) {
        this.collectDetailedStats = collectDetailedStats;
    }
}
