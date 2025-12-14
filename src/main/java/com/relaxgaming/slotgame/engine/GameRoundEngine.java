package com.relaxgaming.slotgame.engine;

import com.relaxgaming.slotgame.avalanche.AvalancheProcessor;
import com.relaxgaming.slotgame.avalanche.AvalancheResult;
import com.relaxgaming.slotgame.calculator.PayoutCalculator;
import com.relaxgaming.slotgame.destroyer.DestructionResult;
import com.relaxgaming.slotgame.destroyer.SymbolDestroyer;
import com.relaxgaming.slotgame.detector.ClusterDetector;
import com.relaxgaming.slotgame.generator.GridGenerator;
import com.relaxgaming.slotgame.generator.RoundSeeds;
import com.relaxgaming.slotgame.model.Cluster;
import com.relaxgaming.slotgame.model.Grid;
import com.relaxgaming.slotgame.model.Payout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Main game engine - handles full round from initial spin to all avalanches
public class GameRoundEngine {
    private final GridGenerator gridGenerator;
    private final ClusterDetector clusterDetector;
    private final PayoutCalculator payoutCalculator;
    private final SymbolDestroyer symbolDestroyer;
    private final AvalancheProcessor avalancheProcessor;
    private final int maxIterations;
    
    public GameRoundEngine(GridGenerator gridGenerator,
                          ClusterDetector clusterDetector,
                          PayoutCalculator payoutCalculator,
                          SymbolDestroyer symbolDestroyer,
                          AvalancheProcessor avalancheProcessor) {
        this(gridGenerator, clusterDetector, payoutCalculator, 
             symbolDestroyer, avalancheProcessor, 50); // safety limit
    }
    
    public GameRoundEngine(GridGenerator gridGenerator,
                          ClusterDetector clusterDetector,
                          PayoutCalculator payoutCalculator,
                          SymbolDestroyer symbolDestroyer,
                          AvalancheProcessor avalancheProcessor,
                          int maxIterations) {
        this.gridGenerator = gridGenerator;
        this.clusterDetector = clusterDetector;
        this.payoutCalculator = payoutCalculator;
        this.symbolDestroyer = symbolDestroyer;
        this.avalancheProcessor = avalancheProcessor;
        this.maxIterations = maxIterations;
    }
    
    public GameRoundResult playRound(double betAmount, RoundSeeds roundSeeds) {
        if (betAmount <= 0) {
            throw new IllegalArgumentException("Bet amount must be positive");
        }
        
        List<SpinResult> spins = new ArrayList<>();
        double totalWinAmount = 0.0;
        
        // Generate initial grid
        Grid grid = gridGenerator.generateInitialGrid();
        Grid initialGrid = grid.deepCopy();
        
        // Main game loop - keep going until no more wins
        int iteration = 0;
        while (iteration < maxIterations) {
            List<Cluster> clusters = clusterDetector.detectClusters(grid);
            
            if (clusters.isEmpty()) {
                // No more wins, we're done
                spins.add(new SpinResult(
                    grid.deepCopy(),
                    Collections.emptyList(),
                    Collections.emptyList(),
                    0.0,
                    null,
                    null,
                    false
                ));
                break;
            }
            
            // Safety check - shouldn't happen but just in case
            if (iteration >= maxIterations - 1) {
                // System.out.println("Warning: Hit max iterations"); // debug
                break;
            }
            
            // Calculate and accumulate winnings
            List<Payout> payouts = payoutCalculator.calculatePayouts(clusters, betAmount);
            double spinPayout = payoutCalculator.calculateTotalPayout(payouts);
            totalWinAmount += spinPayout;
            
            // Destroy winning symbols
            DestructionResult destruction = symbolDestroyer.destroy(grid, clusters);
            
            // Apply avalanche (grid is modified in place)
            AvalancheResult avalanche = avalancheProcessor.processAvalanche(
                grid, 
                destruction.getAllDestroyedPositions()
            );
            
            // Record spin result (with deep copy of grid before avalanche modified it)
            spins.add(new SpinResult(
                avalanche.getGridAfterAvalanche().deepCopy(),
                clusters,
                payouts,
                spinPayout,
                destruction,
                avalanche,
                true
            ));
            
            // Grid is now updated with avalanche results, continue loop
            iteration++;
        }
        
        // Safety check: if max iterations reached, add final state if not already added
        if (iteration >= maxIterations && !spins.isEmpty()) {
            SpinResult lastSpin = spins.get(spins.size() - 1);
            if (lastSpin.hasWin()) {
                // Add terminal spin with no win
                spins.add(new SpinResult(
                    grid.deepCopy(),
                    Collections.emptyList(),
                    Collections.emptyList(),
                    0.0,
                    null,
                    null,
                    false
                ));
            }
        }
        
        // Step 3: Create and return round result
        int numberOfAvalanches = Math.max(0, spins.size() - 1);
        
        return new GameRoundResult(
            roundSeeds,
            betAmount,
            initialGrid,
            spins,
            totalWinAmount,
            numberOfAvalanches,
            System.currentTimeMillis()
        );
    }
    
    /**
     * Gets the grid generator used by this engine.
     * 
     * @return the grid generator
     */
    public GridGenerator getGridGenerator() {
        return gridGenerator;
    }
    
    /**
     * Gets the maximum number of iterations allowed.
     * 
     * @return the max iterations
     */
    public int getMaxIterations() {
        return maxIterations;
    }
}

