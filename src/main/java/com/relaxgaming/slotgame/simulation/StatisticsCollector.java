package com.relaxgaming.slotgame.simulation;

import com.relaxgaming.slotgame.engine.GameRoundResult;
import com.relaxgaming.slotgame.engine.SpinResult;
import com.relaxgaming.slotgame.model.Cluster;
import com.relaxgaming.slotgame.model.Symbol;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Collects statistics during simulation runs.
 */
public class StatisticsCollector {
    private final List<Double> wins = new ArrayList<>();
    private final List<Integer> avalancheCounts = new ArrayList<>();
    private final Map<Symbol, Integer> clusterCounts = new HashMap<>();
    private final Map<Integer, Integer> clusterSizeDistribution = new HashMap<>();
    private final Map<Integer, Integer> avalancheDistribution = new HashMap<>();
    private final List<Integer> clusterSizes = new ArrayList<>();
    
    /**
     * Records data from a completed game round.
     * 
     * @param roundResult the game round result
     * @param gambleOutcome ignored (kept for compatibility, can be null)
     */
    public void recordRound(GameRoundResult roundResult, Object gambleOutcome) {
        // Record win amount
        wins.add(roundResult.getTotalWinAmount());
        
        // Record avalanche count
        int avalancheCount = roundResult.getNumberOfAvalanches();
        avalancheCounts.add(avalancheCount);
        avalancheDistribution.merge(avalancheCount, 1, Integer::sum);
        
        // Record cluster statistics
        for (SpinResult spin : roundResult.getSpins()) {
            for (Cluster cluster : spin.getClusters()) {
                // Count by symbol
                clusterCounts.merge(cluster.getSymbol(), 1, Integer::sum);
                
                // Count by size
                int size = cluster.getSize();
                clusterSizeDistribution.merge(size, 1, Integer::sum);
                clusterSizes.add(size);
            }
        }
    }
    
    /**
     * Computes final statistics from collected data.
     * 
     * @return simulation statistics
     */
    public SimulationStatistics computeStatistics() {
        int totalRounds = wins.size();
        
        // Win statistics
        int roundsWithWin = (int) wins.stream().filter(w -> w > 0).count();
        int roundsWithoutWin = totalRounds - roundsWithWin;
        double winFrequency = totalRounds > 0 ? (roundsWithWin * 100.0 / totalRounds) : 0.0;
        double averageWin = wins.stream().mapToDouble(Double::doubleValue).average().orElse(0.0);
        double maxWin = wins.stream().mapToDouble(Double::doubleValue).max().orElse(0.0);
        double minWin = wins.stream().mapToDouble(Double::doubleValue).min().orElse(0.0);
        
        // Avalanche statistics
        double averageAvalanches = avalancheCounts.stream()
            .mapToInt(Integer::intValue)
            .average()
            .orElse(0.0);
        int maxAvalanches = avalancheCounts.stream()
            .mapToInt(Integer::intValue)
            .max()
            .orElse(0);
        
        // Cluster statistics
        double averageClusterSize = clusterSizes.stream()
            .mapToInt(Integer::intValue)
            .average()
            .orElse(0.0);
        
        return new SimulationStatistics(
            roundsWithWin,
            roundsWithoutWin,
            winFrequency,
            averageWin,
            maxWin,
            minWin,
            averageAvalanches,
            maxAvalanches,
            new HashMap<>(avalancheDistribution),
            new HashMap<>(clusterCounts),
            new HashMap<>(clusterSizeDistribution),
            averageClusterSize,
            0,  // gamblesAttempted
            0,  // gamblesWon
            0,  // gamblesLost
            0.0 // gambleWinRate
        );
    }
}

