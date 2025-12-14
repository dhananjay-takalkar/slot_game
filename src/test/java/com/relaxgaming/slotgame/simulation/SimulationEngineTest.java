package com.relaxgaming.slotgame.simulation;

import com.relaxgaming.slotgame.avalanche.AvalancheProcessor;
import com.relaxgaming.slotgame.calculator.PayoutCalculator;
import com.relaxgaming.slotgame.config.ConfigurationFactory;
import com.relaxgaming.slotgame.config.GameConstants;
import com.relaxgaming.slotgame.config.PayoutConfig;
import com.relaxgaming.slotgame.config.SymbolWeightConfig;
import com.relaxgaming.slotgame.destroyer.SymbolDestroyer;
import com.relaxgaming.slotgame.detector.ClusterDetector;
import com.relaxgaming.slotgame.engine.GameRoundEngine;
import com.relaxgaming.slotgame.generator.GridGenerator;
import com.relaxgaming.slotgame.generator.SymbolGenerator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for SimulationEngine.
 */
class SimulationEngineTest {
    private SimulationEngine simulationEngine;
    
    @BeforeEach
    void setUp() {
        PayoutConfig payoutConfig = ConfigurationFactory.createPayoutConfig();
        SymbolWeightConfig symbolWeightConfig = ConfigurationFactory.createSymbolWeightConfig();
        SymbolGenerator symbolGenerator = new SymbolGenerator(symbolWeightConfig, 12345L);
        GridGenerator gridGenerator = new GridGenerator(symbolGenerator, GameConstants.GRID_SIZE);
        ClusterDetector clusterDetector = new ClusterDetector(GameConstants.GRID_SIZE, GameConstants.MIN_CLUSTER_SIZE);
        PayoutCalculator payoutCalculator = new PayoutCalculator(payoutConfig);
        SymbolDestroyer symbolDestroyer = new SymbolDestroyer(GameConstants.GRID_SIZE);
        AvalancheProcessor avalancheProcessor = new AvalancheProcessor(gridGenerator, GameConstants.GRID_SIZE);
        
        GameRoundEngine gameEngine = new GameRoundEngine(
            gridGenerator, clusterDetector, payoutCalculator, symbolDestroyer, avalancheProcessor
        );
        
        simulationEngine = new SimulationEngine(gameEngine);
    }
    
    @Test
    void testSmallSimulation() {
        SimulationConfig config = SimulationConfig.builder()
            .numberOfRounds(100)
            .betAmount(10.0)
            .randomSeed(12345L)
            .build();
        
        SimulationResult result = simulationEngine.runSimulation(config);
        
        assertEquals(100, result.getTotalRounds());
        assertEquals(1000.0, result.getTotalBets(), 0.01);
        assertTrue(result.getRtpBeforeGamble() >= 0);
        assertTrue(result.getRtpBeforeGamble() <= 200); // Reasonable RTP range
        assertTrue(result.getExecutionTimeMs() > 0);
    }
    
    @Test
    void testSimulationWithDetailedStats() {
        SimulationConfig config = SimulationConfig.builder()
            .numberOfRounds(100)
            .betAmount(10.0)
            .randomSeed(12345L)
            .collectDetailedStats(true)
            .build();
        
        SimulationResult result = simulationEngine.runSimulation(config);
        
        assertNotNull(result.getStatistics());
        SimulationStatistics stats = result.getStatistics();
        
        assertEquals(100, stats.getRoundsWithWin() + stats.getRoundsWithoutWin());
        assertTrue(stats.getWinFrequency() >= 0 && stats.getWinFrequency() <= 100);
        assertTrue(stats.getAverageAvalanches() >= 0);
    }
    
    @Test
    void testSimulationWithoutDetailedStats() {
        SimulationConfig config = SimulationConfig.builder()
            .numberOfRounds(100)
            .betAmount(10.0)
            .collectDetailedStats(false)
            .build();
        
        SimulationResult result = simulationEngine.runSimulation(config);
        
        assertNull(result.getStatistics());
    }
    
    @Test
    void testDeterministicSimulation() {
        SimulationConfig config = SimulationConfig.builder()
            .numberOfRounds(50)
            .betAmount(10.0)
            .randomSeed(99999L)
            .build();
        
        SimulationResult result1 = simulationEngine.runSimulation(config);
        
        // Re-create engine with same seed
        SymbolWeightConfig symbolWeightConfig = ConfigurationFactory.createSymbolWeightConfig();
        SymbolGenerator symbolGenerator = new SymbolGenerator(symbolWeightConfig, 12345L);
        GridGenerator gridGenerator = new GridGenerator(symbolGenerator, GameConstants.GRID_SIZE);
        ClusterDetector clusterDetector = new ClusterDetector(GameConstants.GRID_SIZE, GameConstants.MIN_CLUSTER_SIZE);
        PayoutCalculator payoutCalculator = new PayoutCalculator(ConfigurationFactory.createPayoutConfig());
        SymbolDestroyer symbolDestroyer = new SymbolDestroyer(GameConstants.GRID_SIZE);
        AvalancheProcessor avalancheProcessor = new AvalancheProcessor(gridGenerator, GameConstants.GRID_SIZE);
        
        GameRoundEngine gameEngine = new GameRoundEngine(
            gridGenerator, clusterDetector, payoutCalculator, symbolDestroyer, avalancheProcessor
        );
        SimulationEngine newEngine = new SimulationEngine(gameEngine);
        
        SimulationResult result2 = newEngine.runSimulation(config);
        
        // Results should be identical with same seed
        assertEquals(result1.getTotalWinsBeforeGamble(), result2.getTotalWinsBeforeGamble(), 0.01);
        assertEquals(result1.getRtpBeforeGamble(), result2.getRtpBeforeGamble(), 0.01);
    }
    
    @Test
    void testProgressReporting() {
        final int[] progressCalls = {0};
        ProgressReporter reporter = (completed, total) -> {
            progressCalls[0]++;
            assertTrue(completed <= total);
            assertTrue(completed > 0);
        };
        
        SimulationConfig config = SimulationConfig.builder()
            .numberOfRounds(2500)
            .betAmount(10.0)
            .progressReporter(reporter)
            .build();
        
        simulationEngine.runSimulation(config);
        
        // Should be called at 1000 and 2000 rounds (every 1000)
        assertEquals(2, progressCalls[0]);
    }
    
    @Test
    void testLargerSimulation() {
        SimulationConfig config = SimulationConfig.builder()
            .numberOfRounds(1000)
            .betAmount(10.0)
            .randomSeed(12345L)
            .build();
        
        SimulationResult result = simulationEngine.runSimulation(config);
        
        assertEquals(1000, result.getTotalRounds());
        assertEquals(10000.0, result.getTotalBets(), 0.01);
        assertTrue(result.getRtpBeforeGamble() >= 0);
        assertTrue(result.getRtpBeforeGamble() <= 200);
        assertTrue(result.getExecutionTimeMs() > 0);
    }
}

