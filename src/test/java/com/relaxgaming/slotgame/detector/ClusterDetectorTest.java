package com.relaxgaming.slotgame.detector;

import com.relaxgaming.slotgame.config.GameConstants;
import com.relaxgaming.slotgame.model.Cluster;
import com.relaxgaming.slotgame.model.Grid;
import com.relaxgaming.slotgame.model.Position;
import com.relaxgaming.slotgame.model.Symbol;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for ClusterDetector.
 */
class ClusterDetectorTest {
    private ClusterDetector detector;
    private Grid grid;
    
    @BeforeEach
    void setUp() {
        detector = new ClusterDetector(GameConstants.GRID_SIZE, GameConstants.MIN_CLUSTER_SIZE);
        grid = new Grid(GameConstants.GRID_SIZE);
        // Fill with EMPTY by default
        fillGrid(Symbol.EMPTY);
    }
    
    // === HELPER METHODS ===
    
    private void fillGrid(Symbol symbol) {
        for (int row = 0; row < GameConstants.GRID_SIZE; row++) {
            for (int col = 0; col < GameConstants.GRID_SIZE; col++) {
                grid.setSymbol(new Position(row, col), symbol);
            }
        }
    }
    
    // === 1. BASIC CLUSTER DETECTION ===
    
    @Test
    void testSimpleHorizontalCluster() {
        // Place 5 H1 symbols in a row
        for (int col = 0; col < 5; col++) {
            grid.setSymbol(new Position(0, col), Symbol.H1);
        }
        
        List<Cluster> clusters = detector.detectClusters(grid);
        
        assertEquals(1, clusters.size());
        assertEquals(Symbol.H1, clusters.get(0).getSymbol());
        assertEquals(5, clusters.get(0).getSize());
    }
    
    @Test
    void testSimpleVerticalCluster() {
        // Place 5 H2 symbols in a column
        for (int row = 0; row < 5; row++) {
            grid.setSymbol(new Position(row, 0), Symbol.H2);
        }
        
        List<Cluster> clusters = detector.detectClusters(grid);
        
        assertEquals(1, clusters.size());
        assertEquals(Symbol.H2, clusters.get(0).getSymbol());
        assertEquals(5, clusters.get(0).getSize());
    }
    
    @Test
    void testLShapedCluster() {
        // Create L-shape with H3
        // H3 H3 H3
        // H3
        // H3
        grid.setSymbol(new Position(0, 0), Symbol.H3);
        grid.setSymbol(new Position(0, 1), Symbol.H3);
        grid.setSymbol(new Position(0, 2), Symbol.H3);
        grid.setSymbol(new Position(1, 0), Symbol.H3);
        grid.setSymbol(new Position(2, 0), Symbol.H3);
        
        List<Cluster> clusters = detector.detectClusters(grid);
        
        assertEquals(1, clusters.size());
        assertEquals(Symbol.H3, clusters.get(0).getSymbol());
        assertEquals(5, clusters.get(0).getSize());
    }
    
    @Test
    void testClusterTooSmall() {
        // Place only 4 H1 symbols
        for (int col = 0; col < 4; col++) {
            grid.setSymbol(new Position(0, col), Symbol.H1);
        }
        
        List<Cluster> clusters = detector.detectClusters(grid);
        
        assertEquals(0, clusters.size(), "Cluster of 4 should not win");
    }
    
    @Test
    void testMultipleSeparateClusters() {
        // First cluster: 5 H1 at top
        for (int col = 0; col < 5; col++) {
            grid.setSymbol(new Position(0, col), Symbol.H1);
        }
        
        // Second cluster: 6 L5 at bottom
        for (int col = 0; col < 6; col++) {
            grid.setSymbol(new Position(7, col), Symbol.L5);
        }
        
        List<Cluster> clusters = detector.detectClusters(grid);
        
        assertEquals(2, clusters.size());
        
        // Check both clusters exist (order might vary)
        boolean hasH1 = clusters.stream().anyMatch(c -> c.getSymbol() == Symbol.H1 && c.getSize() == 5);
        boolean hasL5 = clusters.stream().anyMatch(c -> c.getSymbol() == Symbol.L5 && c.getSize() == 6);
        
        assertTrue(hasH1, "Should have H1 cluster");
        assertTrue(hasL5, "Should have L5 cluster");
    }
    
    @Test
    void testLargerCluster() {
        // Create a 3x3 grid of H1 (9 symbols)
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                grid.setSymbol(new Position(row, col), Symbol.H1);
            }
        }
        
        List<Cluster> clusters = detector.detectClusters(grid);
        
        assertEquals(1, clusters.size());
        assertEquals(Symbol.H1, clusters.get(0).getSymbol());
        assertEquals(9, clusters.get(0).getSize());
    }
    
    // === 2. WILD SYMBOL TESTS ===
    
    @Test
    void testWildInCluster() {
        // H1 H1 WR H1 H1
        grid.setSymbol(new Position(0, 0), Symbol.H1);
        grid.setSymbol(new Position(0, 1), Symbol.H1);
        grid.setSymbol(new Position(0, 2), Symbol.WR);
        grid.setSymbol(new Position(0, 3), Symbol.H1);
        grid.setSymbol(new Position(0, 4), Symbol.H1);
        
        List<Cluster> clusters = detector.detectClusters(grid);
        
        assertEquals(1, clusters.size());
        assertEquals(Symbol.H1, clusters.get(0).getSymbol());
        assertEquals(5, clusters.get(0).getSize());
        assertTrue(clusters.get(0).getPositions().contains(new Position(0, 2)), 
                  "Cluster should include WR position");
    }
    
    @Test
    void testWildOnlyNoCluster() {
        // Fill grid with only WR
        fillGrid(Symbol.WR);
        
        List<Cluster> clusters = detector.detectClusters(grid);
        
        assertEquals(0, clusters.size(), "WR-only grid should have no clusters");
    }
    
    @Test
    void testWildSharedBetweenClusters() {
        // Create two separate clusters that share a WR
        // H1 H1 H1
        // H1 WR L5
        // H1 L5 L5
        //    L5 L5
        
        // H1 cluster (top-left)
        grid.setSymbol(new Position(0, 0), Symbol.H1);
        grid.setSymbol(new Position(0, 1), Symbol.H1);
        grid.setSymbol(new Position(0, 2), Symbol.H1);
        grid.setSymbol(new Position(1, 0), Symbol.H1);
        grid.setSymbol(new Position(2, 0), Symbol.H1);
        
        // WR in middle
        grid.setSymbol(new Position(1, 1), Symbol.WR);
        
        // L5 cluster (right and bottom)
        grid.setSymbol(new Position(1, 2), Symbol.L5);
        grid.setSymbol(new Position(2, 1), Symbol.L5);
        grid.setSymbol(new Position(2, 2), Symbol.L5);
        grid.setSymbol(new Position(3, 1), Symbol.L5);
        grid.setSymbol(new Position(3, 2), Symbol.L5);
        
        List<Cluster> clusters = detector.detectClusters(grid);
        
        assertEquals(2, clusters.size());
        
        // Find each cluster
        Cluster h1Cluster = clusters.stream()
                .filter(c -> c.getSymbol() == Symbol.H1)
                .findFirst()
                .orElseThrow();
        
        Cluster l5Cluster = clusters.stream()
                .filter(c -> c.getSymbol() == Symbol.L5)
                .findFirst()
                .orElseThrow();
        
        // Both should have size 6 (5 paying symbols + 1 WR)
        assertEquals(6, h1Cluster.getSize());
        assertEquals(6, l5Cluster.getSize());
        
        // Both should include the WR position
        assertTrue(h1Cluster.getPositions().contains(new Position(1, 1)));
        assertTrue(l5Cluster.getPositions().contains(new Position(1, 1)));
    }
    
    @Test
    void testClusterStartingFromWild() {
        // Grid with WR at [0,0] and H1 symbols around it
        // WR H1 H1
        // H1 H1
        
        grid.setSymbol(new Position(0, 0), Symbol.WR);
        grid.setSymbol(new Position(0, 1), Symbol.H1);
        grid.setSymbol(new Position(0, 2), Symbol.H1);
        grid.setSymbol(new Position(1, 0), Symbol.H1);
        grid.setSymbol(new Position(1, 1), Symbol.H1);
        
        List<Cluster> clusters = detector.detectClusters(grid);
        
        assertEquals(1, clusters.size());
        assertEquals(Symbol.H1, clusters.get(0).getSymbol());
        assertEquals(5, clusters.get(0).getSize());
        assertTrue(clusters.get(0).getPositions().contains(new Position(0, 0)), 
                  "Should include WR in cluster even though it wasn't starting point");
    }
    
    @Test
    void testMultipleWildsInCluster() {
        // H1 WR WR H1
        // WR H1
        
        grid.setSymbol(new Position(0, 0), Symbol.H1);
        grid.setSymbol(new Position(0, 1), Symbol.WR);
        grid.setSymbol(new Position(0, 2), Symbol.WR);
        grid.setSymbol(new Position(0, 3), Symbol.H1);
        grid.setSymbol(new Position(1, 0), Symbol.WR);
        grid.setSymbol(new Position(1, 1), Symbol.H1);
        
        List<Cluster> clusters = detector.detectClusters(grid);
        
        assertEquals(1, clusters.size());
        assertEquals(Symbol.H1, clusters.get(0).getSymbol());
        assertEquals(6, clusters.get(0).getSize());
    }
    
    // === 3. EDGE CASES ===
    
    @Test
    void testBlockerDoesNotFormCluster() {
        // 10 connected BLOCKER symbols
        for (int col = 0; col < 10; col++) {
            grid.setSymbol(new Position(0, col % GameConstants.GRID_SIZE), Symbol.BLOCKER);
        }
        
        List<Cluster> clusters = detector.detectClusters(grid);
        
        assertEquals(0, clusters.size(), "BLOCKER should not form clusters");
    }
    
    @Test
    void testDiagonalNotCounted() {
        // Place 5 H1 symbols diagonally
        // H1 .  .  .
        // .  H1 .  .
        // .  .  H1 .
        // .  .  .  H1
        // .  .  .  . H1
        
        for (int i = 0; i < 5; i++) {
            grid.setSymbol(new Position(i, i), Symbol.H1);
        }
        
        List<Cluster> clusters = detector.detectClusters(grid);
        
        assertEquals(0, clusters.size(), "Diagonal connections should not form cluster");
    }
    
    @Test
    void testFullGridOneSymbol() {
        // All 64 cells are H1
        fillGrid(Symbol.H1);
        
        List<Cluster> clusters = detector.detectClusters(grid);
        
        assertEquals(1, clusters.size());
        assertEquals(Symbol.H1, clusters.get(0).getSymbol());
        assertEquals(64, clusters.get(0).getSize());
    }
    
    @Test
    void testEmptyGrid() {
        // Grid filled with EMPTY symbols
        fillGrid(Symbol.EMPTY);
        
        List<Cluster> clusters = detector.detectClusters(grid);
        
        assertEquals(0, clusters.size(), "Empty grid should have no clusters");
    }
    
    @Test
    void testSingleSymbol() {
        // Only one H1 symbol
        grid.setSymbol(new Position(0, 0), Symbol.H1);
        
        List<Cluster> clusters = detector.detectClusters(grid);
        
        assertEquals(0, clusters.size(), "Single symbol should not form cluster");
    }
    
    // === 4. COMPLEX SCENARIOS ===
    
    @Test
    void testComplexGridMultipleTypes() {
        // Create a realistic game grid with multiple symbol types
        // H1 H1 H1 H1 H1 | L5 L5 L5
        // H2 H2 WR H2 H2 | L5 L5 WR
        
        // First cluster: 5 H1 horizontal
        for (int col = 0; col < 5; col++) {
            grid.setSymbol(new Position(0, col), Symbol.H1);
        }
        
        // Second cluster: 5 H2 with wild
        grid.setSymbol(new Position(1, 0), Symbol.H2);
        grid.setSymbol(new Position(1, 1), Symbol.H2);
        grid.setSymbol(new Position(1, 2), Symbol.WR);
        grid.setSymbol(new Position(1, 3), Symbol.H2);
        grid.setSymbol(new Position(1, 4), Symbol.H2);
        
        // Third cluster: L5 (too small, only 5 total)
        grid.setSymbol(new Position(0, 5), Symbol.L5);
        grid.setSymbol(new Position(0, 6), Symbol.L5);
        grid.setSymbol(new Position(0, 7), Symbol.L5);
        grid.setSymbol(new Position(1, 5), Symbol.L5);
        grid.setSymbol(new Position(1, 6), Symbol.L5);
        
        List<Cluster> clusters = detector.detectClusters(grid);
        
        assertEquals(3, clusters.size());
    }
    
    @Test
    void testMixedWithBlockers() {
        // H1 H1 BLOCKER H1 H1
        // Should not form a cluster because BLOCKER breaks connection
        
        grid.setSymbol(new Position(0, 0), Symbol.H1);
        grid.setSymbol(new Position(0, 1), Symbol.H1);
        grid.setSymbol(new Position(0, 2), Symbol.BLOCKER);
        grid.setSymbol(new Position(0, 3), Symbol.H1);
        grid.setSymbol(new Position(0, 4), Symbol.H1);
        
        List<Cluster> clusters = detector.detectClusters(grid);
        
        assertEquals(0, clusters.size(), "BLOCKER should break connection");
    }
    
    @Test
    void testExactlyMinClusterSize() {
        // Test with exactly 5 symbols (minimum)
        for (int col = 0; col < GameConstants.MIN_CLUSTER_SIZE; col++) {
            grid.setSymbol(new Position(0, col), Symbol.H1);
        }
        
        List<Cluster> clusters = detector.detectClusters(grid);
        
        assertEquals(1, clusters.size());
        assertEquals(GameConstants.MIN_CLUSTER_SIZE, clusters.get(0).getSize());
    }
    
    @Test
    void testAllPayingSymbolsFormClusters() {
        // Test that all paying symbols can form clusters
        Symbol[] payingSymbols = {Symbol.H1, Symbol.H2, Symbol.H3, Symbol.H4,
                                  Symbol.L5, Symbol.L6, Symbol.L7, Symbol.L8};
        
        for (int i = 0; i < payingSymbols.length; i++) {
            Grid testGrid = new Grid(GameConstants.GRID_SIZE);
            
            // Fill with EMPTY
            for (int row = 0; row < GameConstants.GRID_SIZE; row++) {
                for (int col = 0; col < GameConstants.GRID_SIZE; col++) {
                    testGrid.setSymbol(new Position(row, col), Symbol.EMPTY);
                }
            }
            
            // Create a cluster of 5 for this symbol
            for (int col = 0; col < 5; col++) {
                testGrid.setSymbol(new Position(0, col), payingSymbols[i]);
            }
            
            List<Cluster> clusters = detector.detectClusters(testGrid);
            
            assertEquals(1, clusters.size(), "Symbol " + payingSymbols[i] + " should form cluster");
            assertEquals(payingSymbols[i], clusters.get(0).getSymbol());
        }
    }
    
    @Test
    void testIrregularShape() {
        // Create an irregular connected shape
        //     H1
        // H1 H1 H1
        //     H1
        
        grid.setSymbol(new Position(0, 1), Symbol.H1);
        grid.setSymbol(new Position(1, 0), Symbol.H1);
        grid.setSymbol(new Position(1, 1), Symbol.H1);
        grid.setSymbol(new Position(1, 2), Symbol.H1);
        grid.setSymbol(new Position(2, 1), Symbol.H1);
        
        List<Cluster> clusters = detector.detectClusters(grid);
        
        assertEquals(1, clusters.size());
        assertEquals(Symbol.H1, clusters.get(0).getSymbol());
        assertEquals(5, clusters.get(0).getSize());
    }
    
    @Test
    void testLongSnakePattern() {
        // Create a snake pattern (should all be connected)
        // H1 H1 H1
        //       H1
        //       H1 H1
        
        grid.setSymbol(new Position(0, 0), Symbol.H1);
        grid.setSymbol(new Position(0, 1), Symbol.H1);
        grid.setSymbol(new Position(0, 2), Symbol.H1);
        grid.setSymbol(new Position(1, 2), Symbol.H1);
        grid.setSymbol(new Position(2, 2), Symbol.H1);
        grid.setSymbol(new Position(2, 3), Symbol.H1);
        
        List<Cluster> clusters = detector.detectClusters(grid);
        
        assertEquals(1, clusters.size());
        assertEquals(6, clusters.get(0).getSize());
    }
    
    // === 5. CONSTRUCTION TESTS ===
    
    @Test
    void testConstructorWithCustomValues() {
        ClusterDetector customDetector = new ClusterDetector(10, 3);
        assertNotNull(customDetector);
    }
    
    @Test
    void testDetectorWithDifferentMinSize() {
        // Create detector with min size 3
        ClusterDetector customDetector = new ClusterDetector(GameConstants.GRID_SIZE, 3);
        
        // Place only 3 H1 symbols
        for (int col = 0; col < 3; col++) {
            grid.setSymbol(new Position(0, col), Symbol.H1);
        }
        
        List<Cluster> clusters = customDetector.detectClusters(grid);
        
        assertEquals(1, clusters.size(), "With min size 3, cluster of 3 should win");
    }
}

