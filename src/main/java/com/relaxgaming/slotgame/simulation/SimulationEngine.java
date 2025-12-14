package com.relaxgaming.slotgame.simulation;

import com.relaxgaming.slotgame.engine.GameRoundEngine;
import com.relaxgaming.slotgame.engine.GameRoundResult;
import com.relaxgaming.slotgame.generator.RoundSeeds;
import com.relaxgaming.slotgame.generator.SeedManager;

/**
 * Engine for running large-scale simulations to calculate RTP.
 */
public class SimulationEngine {
    private final GameRoundEngine gameEngine;
    
    /**
     * Creates a new simulation engine.
     * 
     * @param gameEngine the game round engine
     */
    public SimulationEngine(GameRoundEngine gameEngine) {
        this.gameEngine = gameEngine;
    }
    
    /**
     * Runs a simulation according to the given configuration.
     * 
     * @param config the simulation configuration
     * @return the simulation result
     */
    public SimulationResult runSimulation(SimulationConfig config) {
        long startTime = System.currentTimeMillis();
        
        StatisticsCollector collector = config.isCollectDetailedStats() 
            ? new StatisticsCollector() 
            : null;
        
        double totalBets = 0;
        double totalWins = 0;
        
        for (int i = 0; i < config.getNumberOfRounds(); i++) {
            // Generate seeds for this round
            String clientSeed = "sim_" + i;
            String serverSeed = SeedManager.generateServerSeed();
            RoundSeeds roundSeeds = new RoundSeeds(clientSeed, serverSeed);
            
            // Play round
            GameRoundResult roundResult = gameEngine.playRound(config.getBetAmount(), roundSeeds);
            totalBets += config.getBetAmount();
            totalWins += roundResult.getTotalWinAmount();
            
            // Collect statistics
            if (collector != null) {
                collector.recordRound(roundResult, null);
            }
            
            // Report progress
            if (config.getProgressReporter() != null && (i + 1) % 1000 == 0) {
                config.getProgressReporter().reportProgress(i + 1, config.getNumberOfRounds());
            }
        }
        
        // Calculate RTP
        double rtp = RTPCalculator.calculateRTP(totalBets, totalWins);
        
        // Compute statistics
        SimulationStatistics stats = collector != null 
            ? collector.computeStatistics() 
            : null;
        
        long executionTime = System.currentTimeMillis() - startTime;
        
        return new SimulationResult(
            config.getNumberOfRounds(),
            totalBets,
            totalWins,
            totalWins,
            rtp,
            rtp,
            stats,
            executionTime
        );
    }
}

