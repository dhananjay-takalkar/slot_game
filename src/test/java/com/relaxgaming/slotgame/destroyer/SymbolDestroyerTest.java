package com.relaxgaming.slotgame.destroyer;

import com.relaxgaming.slotgame.config.GameConstants;
import com.relaxgaming.slotgame.model.Cluster;
import com.relaxgaming.slotgame.model.Grid;
import com.relaxgaming.slotgame.model.Position;
import com.relaxgaming.slotgame.model.Symbol;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for SymbolDestroyer.
 */
class SymbolDestroyerTest {
    private SymbolDestroyer destroyer;
    private Grid grid;
    
    @BeforeEach
    void setUp() {
        destroyer = new SymbolDestroyer(GameConstants.GRID_SIZE);
        grid = new Grid(GameConstants.GRID_SIZE);
        fillGrid(Symbol.EMPTY);
    }
    
    private void fillGrid(Symbol symbol) {
        for (int row = 0; row < GameConstants.GRID_SIZE; row++) {
            for (int col = 0; col < GameConstants.GRID_SIZE; col++) {
                grid.setSymbol(new Position(row, col), symbol);
            }
        }
    }
    
    private Cluster createCluster(Symbol symbol, Position... positions) {
        Set<Position> posSet = new HashSet<>(Arrays.asList(positions));
        return new Cluster(symbol, posSet);
    }
    
    // === 1. BASIC DESTRUCTION ===
    
    @Test
    void testDestroyWinningCluster() {
        // Grid with 5 x H1 cluster
        for (int col = 0; col < 5; col++) {
            grid.setSymbol(new Position(0, col), Symbol.H1);
        }
        
        Cluster cluster = createCluster(Symbol.H1, 
            new Position(0, 0), new Position(0, 1), new Position(0, 2),
            new Position(0, 3), new Position(0, 4)
        );
        
        DestructionResult result = destroyer.destroy(grid, Arrays.asList(cluster));
        
        // Verify all cluster positions are EMPTY
        for (int col = 0; col < 5; col++) {
            assertEquals(Symbol.EMPTY, grid.getSymbol(new Position(0, col)));
        }
        
        assertEquals(5, result.getClusterPositionCount());
        assertEquals(0, result.getBlockerPositionCount());
        assertEquals(5, result.getTotalDestroyedCount());
    }
    
    @Test
    void testNoBlockersNoExtraDestruction() {
        // Grid with winning cluster, no blockers nearby
        for (int col = 0; col < 5; col++) {
            grid.setSymbol(new Position(0, col), Symbol.H1);
        }
        grid.setSymbol(new Position(2, 0), Symbol.L5); // Far from cluster
        
        Cluster cluster = createCluster(Symbol.H1,
            new Position(0, 0), new Position(0, 1), new Position(0, 2),
            new Position(0, 3), new Position(0, 4)
        );
        
        DestructionResult result = destroyer.destroy(grid, Arrays.asList(cluster));
        
        // Only cluster positions destroyed
        assertEquals(5, result.getTotalDestroyedCount());
        assertEquals(0, result.getBlockerPositionCount());
        
        // L5 should still be there
        assertEquals(Symbol.L5, grid.getSymbol(new Position(2, 0)));
    }
    
    // === 2. BLOCKER DESTRUCTION ===
    
    @Test
    void testBlockerAdjacentToWin() {
        // H1 H1 H1 H1 H1
        // BL . . . .
        
        for (int col = 0; col < 5; col++) {
            grid.setSymbol(new Position(0, col), Symbol.H1);
        }
        grid.setSymbol(new Position(1, 0), Symbol.BLOCKER);
        
        Cluster cluster = createCluster(Symbol.H1,
            new Position(0, 0), new Position(0, 1), new Position(0, 2),
            new Position(0, 3), new Position(0, 4)
        );
        
        DestructionResult result = destroyer.destroy(grid, Arrays.asList(cluster));
        
        assertEquals(5, result.getClusterPositionCount());
        assertEquals(1, result.getBlockerPositionCount());
        assertEquals(6, result.getTotalDestroyedCount());
        
        // Blocker should be destroyed
        assertEquals(Symbol.EMPTY, grid.getSymbol(new Position(1, 0)));
    }
    
    @Test
    void testBlockerNotAdjacentToWin() {
        // H1 H1 H1 H1 H1 . . .
        // . . . . . . . BL
        
        for (int col = 0; col < 5; col++) {
            grid.setSymbol(new Position(0, col), Symbol.H1);
        }
        grid.setSymbol(new Position(1, 7), Symbol.BLOCKER);
        
        Cluster cluster = createCluster(Symbol.H1,
            new Position(0, 0), new Position(0, 1), new Position(0, 2),
            new Position(0, 3), new Position(0, 4)
        );
        
        DestructionResult result = destroyer.destroy(grid, Arrays.asList(cluster));
        
        assertEquals(5, result.getClusterPositionCount());
        assertEquals(0, result.getBlockerPositionCount());
        
        // Blocker should still be there
        assertEquals(Symbol.BLOCKER, grid.getSymbol(new Position(1, 7)));
    }
    
    @Test
    void testBlockerDiagonalNotDestroyed() {
        // H1 H1 H1
        // . . .
        // . . BL
        
        for (int col = 0; col < 3; col++) {
            grid.setSymbol(new Position(0, col), Symbol.H1);
        }
        grid.setSymbol(new Position(2, 2), Symbol.BLOCKER);
        
        Cluster cluster = createCluster(Symbol.H1,
            new Position(0, 0), new Position(0, 1), new Position(0, 2)
        );
        
        DestructionResult result = destroyer.destroy(grid, Arrays.asList(cluster));
        
        assertEquals(3, result.getClusterPositionCount());
        assertEquals(0, result.getBlockerPositionCount());
        
        // Diagonal blocker should still be there
        assertEquals(Symbol.BLOCKER, grid.getSymbol(new Position(2, 2)));
    }
    
    @Test
    void testMultipleBlockersDestroyed() {
        // BL H1 BL
        //    H1
        //    H1
        //    H1
        //    H1
        //    BL
        
        for (int row = 0; row < 5; row++) {
            grid.setSymbol(new Position(row, 1), Symbol.H1);
        }
        grid.setSymbol(new Position(0, 0), Symbol.BLOCKER);
        grid.setSymbol(new Position(0, 2), Symbol.BLOCKER);
        grid.setSymbol(new Position(5, 1), Symbol.BLOCKER);
        
        Cluster cluster = createCluster(Symbol.H1,
            new Position(0, 1), new Position(1, 1), new Position(2, 1),
            new Position(3, 1), new Position(4, 1)
        );
        
        DestructionResult result = destroyer.destroy(grid, Arrays.asList(cluster));
        
        assertEquals(5, result.getClusterPositionCount());
        assertEquals(3, result.getBlockerPositionCount());
        assertEquals(8, result.getTotalDestroyedCount());
        
        // All blockers should be destroyed
        assertEquals(Symbol.EMPTY, grid.getSymbol(new Position(0, 0)));
        assertEquals(Symbol.EMPTY, grid.getSymbol(new Position(0, 2)));
        assertEquals(Symbol.EMPTY, grid.getSymbol(new Position(5, 1)));
    }
    
    // === 3. MULTIPLE CLUSTERS ===
    
    @Test
    void testMultipleClustersDestroySharedBlocker() {
        // H1 H1 BL H2 H2
        // H1       H2
        
        grid.setSymbol(new Position(0, 0), Symbol.H1);
        grid.setSymbol(new Position(0, 1), Symbol.H1);
        grid.setSymbol(new Position(1, 0), Symbol.H1);
        
        grid.setSymbol(new Position(0, 2), Symbol.BLOCKER);
        
        grid.setSymbol(new Position(0, 3), Symbol.H2);
        grid.setSymbol(new Position(0, 4), Symbol.H2);
        grid.setSymbol(new Position(1, 4), Symbol.H2);
        
        Cluster cluster1 = createCluster(Symbol.H1,
            new Position(0, 0), new Position(0, 1), new Position(1, 0)
        );
        
        Cluster cluster2 = createCluster(Symbol.H2,
            new Position(0, 3), new Position(0, 4), new Position(1, 4)
        );
        
        DestructionResult result = destroyer.destroy(grid, Arrays.asList(cluster1, cluster2));
        
        assertEquals(6, result.getClusterPositionCount());
        assertEquals(1, result.getBlockerPositionCount());
        assertEquals(7, result.getTotalDestroyedCount());
        
        // Shared blocker should be destroyed (counted once)
        assertEquals(Symbol.EMPTY, grid.getSymbol(new Position(0, 2)));
    }
    
    @Test
    void testMultipleClustersMultipleBlockers() {
        // BL H1 H1 .  BL L5 L5
        //    H1 H1        L5 L5
        //    H1 H1        L5 L5
        
        // H1 cluster with blocker
        for (int row = 0; row < 3; row++) {
            for (int col = 1; col < 3; col++) {
                grid.setSymbol(new Position(row, col), Symbol.H1);
            }
        }
        grid.setSymbol(new Position(0, 0), Symbol.BLOCKER);
        
        // L5 cluster with blocker
        for (int row = 0; row < 3; row++) {
            for (int col = 5; col < 7; col++) {
                grid.setSymbol(new Position(row, col), Symbol.L5);
            }
        }
        grid.setSymbol(new Position(0, 4), Symbol.BLOCKER);
        
        Set<Position> h1Positions = new HashSet<>();
        Set<Position> l5Positions = new HashSet<>();
        for (int row = 0; row < 3; row++) {
            for (int col = 1; col < 3; col++) {
                h1Positions.add(new Position(row, col));
            }
            for (int col = 5; col < 7; col++) {
                l5Positions.add(new Position(row, col));
            }
        }
        
        Cluster cluster1 = new Cluster(Symbol.H1, h1Positions);
        Cluster cluster2 = new Cluster(Symbol.L5, l5Positions);
        
        DestructionResult result = destroyer.destroy(grid, Arrays.asList(cluster1, cluster2));
        
        assertEquals(12, result.getClusterPositionCount()); // 6 H1 + 6 L5
        assertEquals(2, result.getBlockerPositionCount());
        assertEquals(14, result.getTotalDestroyedCount());
    }
    
    // === 4. EDGE CASES ===
    
    @Test
    void testEdgePositionBlocker() {
        // H1 at [0,0], BL at [0,1] (edge)
        grid.setSymbol(new Position(0, 0), Symbol.H1);
        grid.setSymbol(new Position(0, 1), Symbol.BLOCKER);
        
        Cluster cluster = createCluster(Symbol.H1, new Position(0, 0));
        
        // Note: Cluster requires minimum 5 symbols, but for testing destruction logic
        // we'll test with positions directly
        Set<Position> positions = destroyer.getPositionsToDestroy(grid, Arrays.asList(cluster));
        
        assertTrue(positions.contains(new Position(0, 0)));
        assertTrue(positions.contains(new Position(0, 1)));
    }
    
    @Test
    void testCornerPositionBlocker() {
        // BL at [0,0] (corner), H1 at [0,1]
        grid.setSymbol(new Position(0, 0), Symbol.BLOCKER);
        grid.setSymbol(new Position(0, 1), Symbol.H1);
        
        Cluster cluster = createCluster(Symbol.H1, new Position(0, 1));
        
        Set<Position> positions = destroyer.getPositionsToDestroy(grid, Arrays.asList(cluster));
        
        assertTrue(positions.contains(new Position(0, 0)));
        assertTrue(positions.contains(new Position(0, 1)));
    }
    
    @Test
    void testEmptyClusterList() {
        grid.setSymbol(new Position(0, 0), Symbol.H1);
        grid.setSymbol(new Position(1, 0), Symbol.BLOCKER);
        
        DestructionResult result = destroyer.destroy(grid, Arrays.asList());
        
        assertEquals(0, result.getTotalDestroyedCount());
        
        // Grid should be unchanged
        assertEquals(Symbol.H1, grid.getSymbol(new Position(0, 0)));
        assertEquals(Symbol.BLOCKER, grid.getSymbol(new Position(1, 0)));
    }
    
    // === 5. GRID STATE VALIDATION ===
    
    @Test
    void testGridStateAfterDestruction() {
        // H1 H1 H1 H1 H1
        // BL L5 L6 L7 L8
        
        for (int col = 0; col < 5; col++) {
            grid.setSymbol(new Position(0, col), Symbol.H1);
        }
        grid.setSymbol(new Position(1, 0), Symbol.BLOCKER);
        grid.setSymbol(new Position(1, 1), Symbol.L5);
        grid.setSymbol(new Position(1, 2), Symbol.L6);
        grid.setSymbol(new Position(1, 3), Symbol.L7);
        grid.setSymbol(new Position(1, 4), Symbol.L8);
        
        Cluster cluster = createCluster(Symbol.H1,
            new Position(0, 0), new Position(0, 1), new Position(0, 2),
            new Position(0, 3), new Position(0, 4)
        );
        
        destroyer.destroy(grid, Arrays.asList(cluster));
        
        // H1 positions should be EMPTY
        for (int col = 0; col < 5; col++) {
            assertEquals(Symbol.EMPTY, grid.getSymbol(new Position(0, col)));
        }
        
        // Blocker should be EMPTY
        assertEquals(Symbol.EMPTY, grid.getSymbol(new Position(1, 0)));
        
        // Other symbols should be unchanged
        assertEquals(Symbol.L5, grid.getSymbol(new Position(1, 1)));
        assertEquals(Symbol.L6, grid.getSymbol(new Position(1, 2)));
        assertEquals(Symbol.L7, grid.getSymbol(new Position(1, 3)));
        assertEquals(Symbol.L8, grid.getSymbol(new Position(1, 4)));
    }
    
    @Test
    void testDestroyPositionsDirectly() {
        grid.setSymbol(new Position(0, 0), Symbol.H1);
        grid.setSymbol(new Position(0, 1), Symbol.H2);
        grid.setSymbol(new Position(0, 2), Symbol.H3);
        
        Set<Position> positions = new HashSet<>();
        positions.add(new Position(0, 0));
        positions.add(new Position(0, 2));
        
        destroyer.destroyPositions(grid, positions);
        
        assertEquals(Symbol.EMPTY, grid.getSymbol(new Position(0, 0)));
        assertEquals(Symbol.H2, grid.getSymbol(new Position(0, 1))); // Not destroyed
        assertEquals(Symbol.EMPTY, grid.getSymbol(new Position(0, 2)));
    }
    
    @Test
    void testGetPositionsToDestroy() {
        // H1 H1 H1 H1 H1
        // BL . . . .
        
        for (int col = 0; col < 5; col++) {
            grid.setSymbol(new Position(0, col), Symbol.H1);
        }
        grid.setSymbol(new Position(1, 0), Symbol.BLOCKER);
        
        Cluster cluster = createCluster(Symbol.H1,
            new Position(0, 0), new Position(0, 1), new Position(0, 2),
            new Position(0, 3), new Position(0, 4)
        );
        
        Set<Position> positions = destroyer.getPositionsToDestroy(grid, Arrays.asList(cluster));
        
        assertEquals(6, positions.size()); // 5 H1 + 1 blocker
        assertTrue(positions.contains(new Position(1, 0))); // Blocker
    }
    
    @Test
    void testComplexScenario() {
        // Create a complex grid with L-shaped cluster and multiple blockers
        //    H1
        // BL H1 BL
        //    H1
        //    H1
        //    H1
        
        grid.setSymbol(new Position(0, 1), Symbol.H1);
        grid.setSymbol(new Position(1, 1), Symbol.H1);
        grid.setSymbol(new Position(2, 1), Symbol.H1);
        grid.setSymbol(new Position(3, 1), Symbol.H1);
        grid.setSymbol(new Position(4, 1), Symbol.H1);
        
        grid.setSymbol(new Position(1, 0), Symbol.BLOCKER);
        grid.setSymbol(new Position(1, 2), Symbol.BLOCKER);
        
        Cluster cluster = createCluster(Symbol.H1,
            new Position(0, 1), new Position(1, 1), new Position(2, 1),
            new Position(3, 1), new Position(4, 1)
        );
        
        DestructionResult result = destroyer.destroy(grid, Arrays.asList(cluster));
        
        assertEquals(5, result.getClusterPositionCount());
        assertEquals(2, result.getBlockerPositionCount());
        assertEquals(7, result.getTotalDestroyedCount());
        
        // Verify all destroyed
        for (int row = 0; row < 5; row++) {
            assertEquals(Symbol.EMPTY, grid.getSymbol(new Position(row, 1)));
        }
        assertEquals(Symbol.EMPTY, grid.getSymbol(new Position(1, 0)));
        assertEquals(Symbol.EMPTY, grid.getSymbol(new Position(1, 2)));
    }
}

