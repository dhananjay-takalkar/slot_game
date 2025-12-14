package com.relaxgaming.slotgame.engine;

import com.relaxgaming.slotgame.config.GameConstants;
import com.relaxgaming.slotgame.generator.RoundSeeds;
import com.relaxgaming.slotgame.model.Grid;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for GameRoundResult DTO.
 */
class GameRoundResultTest {
    
    @Test
    void testConstructorAndGetters() {
        RoundSeeds seeds = new RoundSeeds("client", "server");
        Grid grid = new Grid(GameConstants.GRID_SIZE);
        List<SpinResult> spins = new ArrayList<>();
        spins.add(new SpinResult(grid, Collections.emptyList(), 
            Collections.emptyList(), 0.0, null, null, false));
        
        GameRoundResult result = new GameRoundResult(
            seeds, 10.0, grid, spins, 0.0, 0, System.currentTimeMillis()
        );
        
        assertNotNull(result.getRoundId());
        assertEquals(seeds, result.getRoundSeeds());
        assertEquals(10.0, result.getBetAmount());
        assertEquals(0.0, result.getTotalWinAmount());
        assertEquals(0, result.getNumberOfAvalanches());
        assertFalse(result.hasWin());
    }
    
    @Test
    void testSpinsImmutable() {
        RoundSeeds seeds = new RoundSeeds("client", "server");
        Grid grid = new Grid(8);
        List<SpinResult> spins = new ArrayList<>();
        spins.add(new SpinResult(grid, Collections.emptyList(), 
            Collections.emptyList(), 0.0, null, null, false));
        
        GameRoundResult result = new GameRoundResult(
            seeds, 10.0, grid, spins, 0.0, 0, System.currentTimeMillis()
        );
        
        assertThrows(UnsupportedOperationException.class, () -> {
            result.getSpins().add(new SpinResult(grid, Collections.emptyList(), 
                Collections.emptyList(), 0.0, null, null, false));
        });
    }
    
    @Test
    void testMultiplier() {
        RoundSeeds seeds = new RoundSeeds("client", "server");
        Grid grid = new Grid(8);
        
        GameRoundResult result = new GameRoundResult(
            seeds, 10.0, grid, Collections.emptyList(), 20.0, 0, System.currentTimeMillis()
        );
        
        assertEquals(2.0, result.getMultiplier(), 0.001);
        assertTrue(result.hasWin());
    }
}

