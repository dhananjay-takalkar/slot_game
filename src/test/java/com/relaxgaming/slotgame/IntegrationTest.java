package com.relaxgaming.slotgame;

import com.relaxgaming.slotgame.dto.GameResponse;
import com.relaxgaming.slotgame.generator.SeedManager;
import com.relaxgaming.slotgame.simulation.SimulationConfig;
import com.relaxgaming.slotgame.simulation.SimulationEngine;
import com.relaxgaming.slotgame.simulation.SimulationResult;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * End-to-end integration tests for the complete game system.
 */
class IntegrationTest {
    
    @Test
    void testCompleteGameFlow() {
        // Create factory and dependencies
        GameFactory factory = new GameFactory(12345L);
        GameService service = new GameService(factory.getSymbolWeightConfig());
        
        // Play a round
        GameResponse response = service.playRound("client", "server", 10.0);
        
        // Verify response structure
        assertNotNull(response);
        assertNotNull(response.getRoundId());
        assertNotNull(response.getSeedInfo());
        assertNotNull(response.getInitialGrid());
        assertNotNull(response.getSpins());
        assertTrue(response.getSpins().size() >= 1);
        assertEquals(10.0, response.getBetAmount());
    }
    
    @Test
    void testProvablyFairVerification() {
        GameFactory factory = new GameFactory(null); // Random
        GameService service = new GameService(factory.getSymbolWeightConfig());
        
        // Step 1: Generate server seed and hash BEFORE client chooses
        String serverSeed = SeedManager.generateServerSeed();
        String serverSeedHash = SeedManager.hashServerSeed(serverSeed);
        
        // Step 2: Client chooses seed
        String clientSeed = "myLuckySeed123";
        
        // Step 3: Play round
        GameResponse originalRound = service.playRound(clientSeed, serverSeed, 10.0);
        
        // Step 4: Verify hash matches
        assertEquals(serverSeedHash, originalRound.getSeedInfo().getServerSeedHash());
        String recomputedHash = SeedManager.hashServerSeed(serverSeed);
        assertEquals(serverSeedHash, recomputedHash);
        
        // Step 5: Replay round with same seeds
        GameResponse verifiedRound = service.playRound(clientSeed, serverSeed, 10.0);
        
        // Step 6: Verify results match
        assertEquals(originalRound.getTotalWin(), verifiedRound.getTotalWin());
        assertEquals(originalRound.getSpins().size(), verifiedRound.getSpins().size());
        
        // Verify grid matches
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                assertEquals(
                    originalRound.getInitialGrid().getSymbols()[row][col],
                    verifiedRound.getInitialGrid().getSymbols()[row][col],
                    "Grid position [" + row + "][" + col + "] should match"
                );
            }
        }
    }
    
    @Test
    void testSimulationIntegration() {
        GameFactory factory = new GameFactory(12345L);
        SimulationEngine simEngine = factory.createSimulationEngine();
        
        SimulationConfig config = SimulationConfig.builder()
            .numberOfRounds(100)
            .betAmount(10.0)
            .collectDetailedStats(true)
            .build();
        
        SimulationResult result = simEngine.runSimulation(config);
        
        assertNotNull(result);
        assertEquals(100, result.getTotalRounds());
        assertEquals(1000.0, result.getTotalBets(), 0.01);
        assertTrue(result.getRtpBeforeGamble() >= 0);
        assertTrue(result.getRtpBeforeGamble() <= 200); // Reasonable range
        assertNotNull(result.getStatistics());
    }
    
    @Test
    void testMultipleRoundsWithDifferentSeeds() {
        GameFactory factory = new GameFactory(null);
        GameService service = new GameService(factory.getSymbolWeightConfig());
        
        // Play multiple rounds with different seeds
        for (int i = 0; i < 10; i++) {
            String clientSeed = "client_" + i;
            String serverSeed = SeedManager.generateServerSeed();
            
            GameResponse response = service.playRound(clientSeed, serverSeed, 10.0);
            
            assertNotNull(response);
            assertEquals(clientSeed, response.getSeedInfo().getClientSeed());
            assertEquals(serverSeed, response.getSeedInfo().getServerSeed());
        }
    }
    
    @Test
    void testLargerSimulation() {
        GameFactory factory = new GameFactory(999L);
        SimulationEngine simEngine = factory.createSimulationEngine();
        
        SimulationConfig config = SimulationConfig.builder()
            .numberOfRounds(1000)
            .betAmount(10.0)
            .collectDetailedStats(false) // Faster without detailed stats
            .build();
        
        long startTime = System.currentTimeMillis();
        SimulationResult result = simEngine.runSimulation(config);
        long duration = System.currentTimeMillis() - startTime;
        
        assertNotNull(result);
        assertEquals(1000, result.getTotalRounds());
        assertTrue(duration < 10000); // Should complete in under 10 seconds
    }
}

