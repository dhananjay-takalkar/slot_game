package com.relaxgaming.slotgame.engine;

import com.relaxgaming.slotgame.model.Cluster;
import com.relaxgaming.slotgame.model.Symbol;
import java.util.HashMap;
import java.util.Map;

/**
 * Utility class for analyzing game round statistics.
 * Provides methods for calculating various metrics from game round results.
 */
public class RoundStatistics {
    
    /**
     * Private constructor to prevent instantiation.
     */
    private RoundStatistics() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    /**
     * Counts the number of avalanches in a round.
     * 
     * @param result the game round result
     * @return the number of avalanches
     */
    public static int countAvalanches(GameRoundResult result) {
        return result.getNumberOfAvalanches();
    }
    
    /**
     * Counts winning clusters by symbol type across all spins.
     * 
     * @param result the game round result
     * @return map of symbol to cluster count
     */
    public static Map<Symbol, Integer> countWinningClusters(GameRoundResult result) {
        Map<Symbol, Integer> clusterCounts = new HashMap<>();
        
        for (SpinResult spin : result.getSpins()) {
            for (Cluster cluster : spin.getClusters()) {
                Symbol symbol = cluster.getSymbol();
                clusterCounts.merge(symbol, 1, Integer::sum);
            }
        }
        
        return clusterCounts;
    }
    
    /**
     * Calculates the average cluster size across all spins.
     * 
     * @param result the game round result
     * @return the average cluster size, or 0 if no clusters
     */
    public static double getAverageClusterSize(GameRoundResult result) {
        int totalSize = 0;
        int clusterCount = 0;
        
        for (SpinResult spin : result.getSpins()) {
            for (Cluster cluster : spin.getClusters()) {
                totalSize += cluster.getSize();
                clusterCount++;
            }
        }
        
        return clusterCount > 0 ? (double) totalSize / clusterCount : 0.0;
    }
    
    /**
     * Finds the largest cluster size in the round.
     * 
     * @param result the game round result
     * @return the largest cluster size, or 0 if no clusters
     */
    public static int getLargestClusterSize(GameRoundResult result) {
        int largest = 0;
        
        for (SpinResult spin : result.getSpins()) {
            for (Cluster cluster : spin.getClusters()) {
                largest = Math.max(largest, cluster.getSize());
            }
        }
        
        return largest;
    }
    
    /**
     * Counts the total number of winning clusters in the round.
     * 
     * @param result the game round result
     * @return the total number of clusters
     */
    public static int getTotalClusterCount(GameRoundResult result) {
        int count = 0;
        
        for (SpinResult spin : result.getSpins()) {
            count += spin.getClusterCount();
        }
        
        return count;
    }
    
    /**
     * Calculates the average payout per spin (excluding zero-payout spins).
     * 
     * @param result the game round result
     * @return the average payout per winning spin
     */
    public static double getAveragePayoutPerSpin(GameRoundResult result) {
        double totalPayout = 0;
        int winningSpins = 0;
        
        for (SpinResult spin : result.getSpins()) {
            if (spin.hasWin()) {
                totalPayout += spin.getTotalPayout();
                winningSpins++;
            }
        }
        
        return winningSpins > 0 ? totalPayout / winningSpins : 0.0;
    }
}

