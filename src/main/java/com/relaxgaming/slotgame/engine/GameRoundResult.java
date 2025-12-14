package com.relaxgaming.slotgame.engine;

import com.relaxgaming.slotgame.generator.RoundSeeds;
import com.relaxgaming.slotgame.model.Grid;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/**
 * Immutable result object containing complete game round history.
 * Includes all spins, payouts, and round seeds for provably fair verification.
 */
public class GameRoundResult {
    private final String roundId;
    private final RoundSeeds roundSeeds;  // For provably fair verification
    private final double betAmount;
    private final Grid initialGrid;
    private final List<SpinResult> spins;
    private final double totalWinAmount;
    private final int numberOfAvalanches;
    private final long timestamp;
    
    /**
     * Creates a new game round result.
     * 
     * @param roundSeeds the round seeds for provably fair verification
     * @param betAmount the bet amount for this round
     * @param initialGrid the initial grid state
     * @param spins list of all spin results (initial + avalanches + final)
     * @param totalWinAmount the total win amount for the round
     * @param numberOfAvalanches the number of avalanches (spins.size() - 1)
     * @param timestamp the timestamp when the round was played
     */
    public GameRoundResult(RoundSeeds roundSeeds,
                          double betAmount,
                          Grid initialGrid,
                          List<SpinResult> spins,
                          double totalWinAmount,
                          int numberOfAvalanches,
                          long timestamp) {
        this.roundId = UUID.randomUUID().toString();
        this.roundSeeds = roundSeeds;
        this.betAmount = betAmount;
        this.initialGrid = initialGrid;
        this.spins = Collections.unmodifiableList(spins);
        this.totalWinAmount = totalWinAmount;
        this.numberOfAvalanches = numberOfAvalanches;
        this.timestamp = timestamp;
    }
    
    /**
     * Gets the unique round identifier.
     * 
     * @return the round ID
     */
    public String getRoundId() {
        return roundId;
    }
    
    /**
     * Gets the round seeds for provably fair verification.
     * 
     * @return the round seeds
     */
    public RoundSeeds getRoundSeeds() {
        return roundSeeds;
    }
    
    /**
     * Gets the bet amount for this round.
     * 
     * @return the bet amount
     */
    public double getBetAmount() {
        return betAmount;
    }
    
    /**
     * Gets the initial grid state.
     * 
     * @return the initial grid
     */
    public Grid getInitialGrid() {
        return initialGrid;
    }
    
    /**
     * Gets all spin results (initial + avalanches + final).
     * 
     * @return unmodifiable list of spin results
     */
    public List<SpinResult> getSpins() {
        return spins;
    }
    
    /**
     * Gets the total win amount for the round.
     * 
     * @return the total win amount
     */
    public double getTotalWinAmount() {
        return totalWinAmount;
    }
    
    /**
     * Gets the number of avalanches (spins.size() - 1).
     * 
     * @return the number of avalanches
     */
    public int getNumberOfAvalanches() {
        return numberOfAvalanches;
    }
    
    /**
     * Gets the timestamp when the round was played.
     * 
     * @return the timestamp
     */
    public long getTimestamp() {
        return timestamp;
    }
    
    /**
     * Checks if the round has any wins.
     * 
     * @return true if total win amount > 0
     */
    public boolean hasWin() {
        return totalWinAmount > 0;
    }
    
    /**
     * Gets the multiplier for this round (winAmount / betAmount).
     * 
     * @return the multiplier
     */
    public double getMultiplier() {
        return betAmount > 0 ? totalWinAmount / betAmount : 0;
    }
    
    @Override
    public String toString() {
        return "GameRoundResult{" +
                "roundId='" + roundId + '\'' +
                ", betAmount=" + betAmount +
                ", totalWinAmount=" + totalWinAmount +
                ", numberOfAvalanches=" + numberOfAvalanches +
                ", multiplier=" + String.format("%.2f", getMultiplier()) + "x" +
                '}';
    }
}

