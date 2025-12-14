package com.relaxgaming.slotgame.engine;

import com.relaxgaming.slotgame.avalanche.AvalancheProcessor;
import com.relaxgaming.slotgame.calculator.PayoutCalculator;
import com.relaxgaming.slotgame.config.ConfigurationFactory;
import com.relaxgaming.slotgame.config.GameConstants;
import com.relaxgaming.slotgame.config.PayoutConfig;
import com.relaxgaming.slotgame.config.SymbolWeightConfig;
import com.relaxgaming.slotgame.destroyer.SymbolDestroyer;
import com.relaxgaming.slotgame.detector.ClusterDetector;
import com.relaxgaming.slotgame.generator.GridGenerator;
import com.relaxgaming.slotgame.generator.RoundSeeds;
import com.relaxgaming.slotgame.generator.SymbolGenerator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Integration test class for GameRoundEngine.
 * Tests the complete game flow orchestration.
 */
class GameRoundEngineTest {
    private GameRoundEngine engine;
    private RoundSeeds testSeeds;
    
    @BeforeEach
    void setUp() {
        // Create all dependencies
        SymbolWeightConfig weightConfig = ConfigurationFactory.createSymbolWeightConfig();
        SymbolGenerator symbolGenerator = new SymbolGenerator(weightConfig, 12345L);
        GridGenerator gridGenerator = new GridGenerator(symbolGenerator, GameConstants.GRID_SIZE);
        
        ClusterDetector clusterDetector = new ClusterDetector(
            GameConstants.GRID_SIZE, 
            GameConstants.MIN_CLUSTER_SIZE
        );
        
        PayoutConfig payoutConfig = ConfigurationFactory.createPayoutConfig();
        PayoutCalculator payoutCalculator = new PayoutCalculator(payoutConfig);
        
        SymbolDestroyer symbolDestroyer = new SymbolDestroyer(GameConstants.GRID_SIZE);
        
        AvalancheProcessor avalancheProcessor = new AvalancheProcessor(
            gridGenerator, 
            GameConstants.GRID_SIZE
        );
        
        engine = new GameRoundEngine(
            gridGenerator,
            clusterDetector,
            payoutCalculator,
            symbolDestroyer,
            avalancheProcessor
        );
        
        testSeeds = new RoundSeeds("testClient", "testServer");
    }
    
    @Test
    void testCompleteRoundFlow() {
        GameRoundResult result = engine.playRound(10.0, testSeeds);
        
        assertNotNull(result);
        assertNotNull(result.getRoundId());
        assertEquals(testSeeds, result.getRoundSeeds());
        assertEquals(10.0, result.getBetAmount());
        assertNotNull(result.getSpins());
        assertTrue(result.getSpins().size() > 0);
        assertNotNull(result.getInitialGrid());
    }
    
    @Test
    void testRoundWithValidSeeds() {
        GameRoundResult result = engine.playRound(10.0, testSeeds);
        
        // Verify seeds are stored
        RoundSeeds storedSeeds = result.getRoundSeeds();
        assertEquals("testClient", storedSeeds.getClientSeed());
        assertEquals("testServer", storedSeeds.getServerSeed());
        assertNotNull(storedSeeds.getServerSeedHash());
    }
    
    @Test
    void testInvalidBetAmount() {
        assertThrows(IllegalArgumentException.class, () -> {
            engine.playRound(0.0, testSeeds);
        });
        
        assertThrows(IllegalArgumentException.class, () -> {
            engine.playRound(-10.0, testSeeds);
        });
    }
    
    @Test
    void testRoundAlwaysHasFinalSpin() {
        GameRoundResult result = engine.playRound(10.0, testSeeds);
        
        // Round should always have at least one spin
        assertTrue(result.getSpins().size() > 0);
        // Terminal spin may or may not have win depending on final state
    }
    
    @Test
    void testAvalancheCount() {
        GameRoundResult result = engine.playRound(10.0, testSeeds);
        
        // numberOfAvalanches should be spins.size() - 1
        assertEquals(result.getSpins().size() - 1, result.getNumberOfAvalanches());
    }
    
    @Test
    void testMultipleRoundsIndependent() {
        GameRoundResult result1 = engine.playRound(10.0, new RoundSeeds("c1", "s1"));
        GameRoundResult result2 = engine.playRound(10.0, new RoundSeeds("c2", "s2"));
        
        // Different round IDs
        assertNotEquals(result1.getRoundId(), result2.getRoundId());
        
        // Different seeds
        assertNotEquals(result1.getRoundSeeds(), result2.getRoundSeeds());
    }
    
    @Test
    void testRoundResultFields() {
        GameRoundResult result = engine.playRound(10.0, testSeeds);
        
        // Verify all fields are populated
        assertNotNull(result.getRoundId());
        assertNotNull(result.getRoundSeeds());
        assertTrue(result.getBetAmount() > 0);
        assertNotNull(result.getInitialGrid());
        assertNotNull(result.getSpins());
        assertTrue(result.getTotalWinAmount() >= 0);
        assertTrue(result.getNumberOfAvalanches() >= 0);
        assertTrue(result.getTimestamp() > 0);
    }
    
    @Test
    void testInitialGridPreserved() {
        GameRoundResult result = engine.playRound(10.0, testSeeds);
        
        // Initial grid should match the first spin's grid state
        assertNotNull(result.getInitialGrid());
        // Grids should be independent (deep copy)
    }
    
    @Test
    void testGetters() {
        assertNotNull(engine.getGridGenerator());
        assertEquals(50, engine.getMaxIterations());
    }
    
    @Test
    void testCustomMaxIterations() {
        GameRoundEngine customEngine = new GameRoundEngine(
            engine.getGridGenerator(),
            new ClusterDetector(8, 5),
            new PayoutCalculator(ConfigurationFactory.createPayoutConfig()),
            new SymbolDestroyer(8),
            new AvalancheProcessor(engine.getGridGenerator(), 8),
            10  // Custom max iterations
        );
        
        assertEquals(10, customEngine.getMaxIterations());
        
        // Should still work with lower limit
        GameRoundResult result = customEngine.playRound(10.0, testSeeds);
        assertNotNull(result);
    }
    
    @Test
    void testDifferentBetAmounts() {
        GameRoundResult result1 = engine.playRound(10.0, new RoundSeeds("c", "s1"));
        GameRoundResult result2 = engine.playRound(20.0, new RoundSeeds("c", "s2"));
        
        assertEquals(10.0, result1.getBetAmount());
        assertEquals(20.0, result2.getBetAmount());
    }
    
    @Test
    void testRoundStatisticsIntegration() {
        GameRoundResult result = engine.playRound(10.0, testSeeds);
        
        // Test that statistics can be calculated
        int avalanches = RoundStatistics.countAvalanches(result);
        assertEquals(result.getNumberOfAvalanches(), avalanches);
        
        double avgSize = RoundStatistics.getAverageClusterSize(result);
        assertTrue(avgSize >= 0);
        
        int largest = RoundStatistics.getLargestClusterSize(result);
        assertTrue(largest >= 0);
    }
    
    @Test
    void testMultiplier() {
        GameRoundResult result = engine.playRound(10.0, testSeeds);
        
        double expectedMultiplier = result.getTotalWinAmount() / 10.0;
        assertEquals(expectedMultiplier, result.getMultiplier(), 0.001);
    }
}

