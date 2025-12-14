package com.relaxgaming.slotgame;

import com.relaxgaming.slotgame.dto.GameResponse;
import com.relaxgaming.slotgame.generator.SeedManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for GameService.
 */
class GameServiceTest {
    private GameService gameService;
    
    @BeforeEach
    void setUp() {
        GameFactory factory = new GameFactory(12345L);
        gameService = new GameService(factory.getSymbolWeightConfig());
    }
    
    @Test
    void testPlayRound() {
        String clientSeed = "test_client";
        String serverSeed = "test_server";
        
        GameResponse response = gameService.playRound(clientSeed, serverSeed, 10.0);
        
        assertNotNull(response);
        assertNotNull(response.getRoundId());
        assertNotNull(response.getSeedInfo());
        assertNotNull(response.getInitialGrid());
        assertNotNull(response.getSpins());
        assertFalse(response.getSpins().isEmpty());
        assertEquals(10.0, response.getBetAmount());
    }
    
    @Test
    void testPlayRoundWithSeeds() {
        String clientSeed = "player123";
        String serverSeed = "server456";
        
        GameResponse response = gameService.playRound(clientSeed, serverSeed, 10.0);
        
        assertEquals(clientSeed, response.getSeedInfo().getClientSeed());
        assertEquals(serverSeed, response.getSeedInfo().getServerSeed());
        assertNotNull(response.getSeedInfo().getServerSeedHash());
        
        // Verify hash
        String expectedHash = SeedManager.hashServerSeed(serverSeed);
        assertEquals(expectedHash, response.getSeedInfo().getServerSeedHash());
    }
    
    @Test
    void testDeterministicRound() {
        String clientSeed = "deterministic_client";
        String serverSeed = "deterministic_server";
        
        // Play same round twice
        GameResponse response1 = gameService.playRound(clientSeed, serverSeed, 10.0);
        GameResponse response2 = gameService.playRound(clientSeed, serverSeed, 10.0);
        
        // Should have identical results
        assertEquals(response1.getTotalWin(), response2.getTotalWin());
        assertEquals(response1.getSpins().size(), response2.getSpins().size());
        
        // Grid should be identical
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                assertEquals(
                    response1.getInitialGrid().getSymbols()[row][col],
                    response2.getInitialGrid().getSymbols()[row][col]
                );
            }
        }
    }
    
}

