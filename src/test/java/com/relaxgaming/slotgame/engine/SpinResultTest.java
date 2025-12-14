package com.relaxgaming.slotgame.engine;

import com.relaxgaming.slotgame.config.GameConstants;
import com.relaxgaming.slotgame.model.Cluster;
import com.relaxgaming.slotgame.model.Grid;
import com.relaxgaming.slotgame.model.Payout;
import com.relaxgaming.slotgame.model.Position;
import com.relaxgaming.slotgame.model.Symbol;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for SpinResult DTO.
 */
class SpinResultTest {
    
    @Test
    void testConstructorAndGetters() {
        Grid grid = new Grid(GameConstants.GRID_SIZE);
        Set<Position> positions = new HashSet<>();
        positions.add(new Position(0, 0));
        Cluster cluster = new Cluster(Symbol.H1, positions);
        Payout payout = new Payout(Symbol.H1, 5, 5.0, 5.0);
        
        SpinResult result = new SpinResult(
            grid,
            Arrays.asList(cluster),
            Arrays.asList(payout),
            5.0,
            null,
            null,
            true
        );
        
        assertNotNull(result.getGrid());
        assertEquals(1, result.getClusters().size());
        assertEquals(1, result.getPayouts().size());
        assertEquals(5.0, result.getTotalPayout());
        assertTrue(result.hasWin());
        assertEquals(1, result.getClusterCount());
    }
    
    @Test
    void testNoWinSpin() {
        Grid grid = new Grid(GameConstants.GRID_SIZE);
        
        SpinResult result = new SpinResult(
            grid,
            Collections.emptyList(),
            Collections.emptyList(),
            0.0,
            null,
            null,
            false
        );
        
        assertFalse(result.hasWin());
        assertEquals(0, result.getClusterCount());
        assertEquals(0.0, result.getTotalPayout());
    }
    
    @Test
    void testClustersImmutable() {
        Grid grid = new Grid(GameConstants.GRID_SIZE);
        Set<Position> positions = new HashSet<>();
        positions.add(new Position(0, 0));
        
        SpinResult result = new SpinResult(
            grid,
            Arrays.asList(new Cluster(Symbol.H1, positions)),
            Collections.emptyList(),
            0.0,
            null,
            null,
            true
        );
        
        assertThrows(UnsupportedOperationException.class, () -> {
            result.getClusters().add(new Cluster(Symbol.H2, positions));
        });
    }
    
    @Test
    void testPayoutsImmutable() {
        Grid grid = new Grid(GameConstants.GRID_SIZE);
        
        SpinResult result = new SpinResult(
            grid,
            Collections.emptyList(),
            Arrays.asList(new Payout(Symbol.H1, 5, 5.0, 5.0)),
            5.0,
            null,
            null,
            true
        );
        
        assertThrows(UnsupportedOperationException.class, () -> {
            result.getPayouts().add(new Payout(Symbol.H2, 6, 6.0, 6.0));
        });
    }
    
    @Test
    void testToString() {
        Grid grid = new Grid(GameConstants.GRID_SIZE);
        
        SpinResult result = new SpinResult(
            grid,
            Collections.emptyList(),
            Collections.emptyList(),
            0.0,
            null,
            null,
            false
        );
        
        String toString = result.toString();
        assertTrue(toString.contains("SpinResult"));
        assertTrue(toString.contains("hasWin=false"));
    }
}

