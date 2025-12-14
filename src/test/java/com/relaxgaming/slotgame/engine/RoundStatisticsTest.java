package com.relaxgaming.slotgame.engine;

import com.relaxgaming.slotgame.config.GameConstants;
import com.relaxgaming.slotgame.generator.RoundSeeds;
import com.relaxgaming.slotgame.model.Cluster;
import com.relaxgaming.slotgame.model.Grid;
import com.relaxgaming.slotgame.model.Position;
import com.relaxgaming.slotgame.model.Symbol;
import org.junit.jupiter.api.Test;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for RoundStatistics utility.
 */
class RoundStatisticsTest {
    
    @Test
    void testCannotInstantiate() {
        assertThrows(InvocationTargetException.class, () -> {
            Constructor<RoundStatistics> constructor = RoundStatistics.class.getDeclaredConstructor();
            constructor.setAccessible(true);
            constructor.newInstance();
        });
    }
    
    @Test
    void testCountAvalanches() {
        GameRoundResult result = createTestResult(3);
        assertEquals(3, RoundStatistics.countAvalanches(result));
    }
    
    @Test
    void testCountWinningClusters() {
        Grid grid = new Grid(GameConstants.GRID_SIZE);
        Set<Position> pos = new HashSet<>();
        pos.add(new Position(0, 0));
        
        SpinResult spin1 = new SpinResult(grid, 
            Arrays.asList(new Cluster(Symbol.H1, pos), new Cluster(Symbol.H2, pos)),
            Collections.emptyList(), 0.0, null, null, true);
        
        SpinResult spin2 = new SpinResult(grid,
            Arrays.asList(new Cluster(Symbol.H1, pos)),
            Collections.emptyList(), 0.0, null, null, true);
        
        GameRoundResult result = new GameRoundResult(
            new RoundSeeds("c", "s"), 10.0, grid, Arrays.asList(spin1, spin2),
            0.0, 1, System.currentTimeMillis()
        );
        
        Map<Symbol, Integer> counts = RoundStatistics.countWinningClusters(result);
        assertEquals(2, counts.get(Symbol.H1));
        assertEquals(1, counts.get(Symbol.H2));
    }
    
    @Test
    void testAverageClusterSize() {
        Grid grid = new Grid(8);
        Set<Position> pos5 = createPositions(5);
        Set<Position> pos7 = createPositions(7);
        
        SpinResult spin = new SpinResult(grid,
            Arrays.asList(new Cluster(Symbol.H1, pos5), new Cluster(Symbol.H2, pos7)),
            Collections.emptyList(), 0.0, null, null, true);
        
        GameRoundResult result = new GameRoundResult(
            new RoundSeeds("c", "s"), 10.0, grid, Arrays.asList(spin),
            0.0, 0, System.currentTimeMillis()
        );
        
        assertEquals(6.0, RoundStatistics.getAverageClusterSize(result), 0.001);
    }
    
    @Test
    void testLargestClusterSize() {
        Grid grid = new Grid(8);
        Set<Position> pos5 = createPositions(5);
        Set<Position> pos12 = createPositions(12);
        
        SpinResult spin = new SpinResult(grid,
            Arrays.asList(new Cluster(Symbol.H1, pos5), new Cluster(Symbol.H2, pos12)),
            Collections.emptyList(), 0.0, null, null, true);
        
        GameRoundResult result = new GameRoundResult(
            new RoundSeeds("c", "s"), 10.0, grid, Arrays.asList(spin),
            0.0, 0, System.currentTimeMillis()
        );
        
        assertEquals(12, RoundStatistics.getLargestClusterSize(result));
    }
    
    private GameRoundResult createTestResult(int avalanches) {
        Grid grid = new Grid(8);
        return new GameRoundResult(
            new RoundSeeds("client", "server"), 10.0, grid, 
            Collections.emptyList(), 0.0, avalanches, System.currentTimeMillis()
        );
    }
    
    private Set<Position> createPositions(int count) {
        Set<Position> positions = new HashSet<>();
        for (int i = 0; i < count; i++) {
            positions.add(new Position(i, 0));
        }
        return positions;
    }
}

