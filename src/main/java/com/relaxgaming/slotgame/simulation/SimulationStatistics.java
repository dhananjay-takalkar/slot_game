package com.relaxgaming.slotgame.simulation;

import com.relaxgaming.slotgame.model.Symbol;
import java.util.Collections;
import java.util.Map;

/**
 * Detailed statistics from a simulation run.
 */
public class SimulationStatistics {
    // Win statistics
    private final int roundsWithWin;
    private final int roundsWithoutWin;
    private final double winFrequency;
    private final double averageWin;
    private final double maxWin;
    private final double minWin;
    
    // Avalanche statistics
    private final double averageAvalanches;
    private final int maxAvalanches;
    private final Map<Integer, Integer> avalancheDistribution;
    
    // Cluster statistics
    private final Map<Symbol, Integer> clustersBySymbol;
    private final Map<Integer, Integer> clusterSizeDistribution;
    private final double averageClusterSize;
    
    // Gamble statistics
    private final int gamblesAttempted;
    private final int gamblesWon;
    private final int gamblesLost;
    private final double gambleWinRate;
    
    /**
     * Creates new simulation statistics.
     */
    public SimulationStatistics(int roundsWithWin,
                                int roundsWithoutWin,
                                double winFrequency,
                                double averageWin,
                                double maxWin,
                                double minWin,
                                double averageAvalanches,
                                int maxAvalanches,
                                Map<Integer, Integer> avalancheDistribution,
                                Map<Symbol, Integer> clustersBySymbol,
                                Map<Integer, Integer> clusterSizeDistribution,
                                double averageClusterSize,
                                int gamblesAttempted,
                                int gamblesWon,
                                int gamblesLost,
                                double gambleWinRate) {
        this.roundsWithWin = roundsWithWin;
        this.roundsWithoutWin = roundsWithoutWin;
        this.winFrequency = winFrequency;
        this.averageWin = averageWin;
        this.maxWin = maxWin;
        this.minWin = minWin;
        this.averageAvalanches = averageAvalanches;
        this.maxAvalanches = maxAvalanches;
        this.avalancheDistribution = Collections.unmodifiableMap(avalancheDistribution);
        this.clustersBySymbol = Collections.unmodifiableMap(clustersBySymbol);
        this.clusterSizeDistribution = Collections.unmodifiableMap(clusterSizeDistribution);
        this.averageClusterSize = averageClusterSize;
        this.gamblesAttempted = gamblesAttempted;
        this.gamblesWon = gamblesWon;
        this.gamblesLost = gamblesLost;
        this.gambleWinRate = gambleWinRate;
    }
    
    // Win statistics getters
    public int getRoundsWithWin() { return roundsWithWin; }
    public int getRoundsWithoutWin() { return roundsWithoutWin; }
    public double getWinFrequency() { return winFrequency; }
    public double getAverageWin() { return averageWin; }
    public double getMaxWin() { return maxWin; }
    public double getMinWin() { return minWin; }
    
    // Avalanche statistics getters
    public double getAverageAvalanches() { return averageAvalanches; }
    public int getMaxAvalanches() { return maxAvalanches; }
    public Map<Integer, Integer> getAvalancheDistribution() { return avalancheDistribution; }
    
    // Cluster statistics getters
    public Map<Symbol, Integer> getClustersBySymbol() { return clustersBySymbol; }
    public Map<Integer, Integer> getClusterSizeDistribution() { return clusterSizeDistribution; }
    public double getAverageClusterSize() { return averageClusterSize; }
    
    // Gamble statistics getters
    public int getGamblesAttempted() { return gamblesAttempted; }
    public int getGamblesWon() { return gamblesWon; }
    public int getGamblesLost() { return gamblesLost; }
    public double getGambleWinRate() { return gambleWinRate; }
}

