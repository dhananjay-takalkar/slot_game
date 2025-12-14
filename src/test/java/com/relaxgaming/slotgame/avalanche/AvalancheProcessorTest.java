package com.relaxgaming.slotgame.avalanche;

import com.relaxgaming.slotgame.config.ConfigurationFactory;
import com.relaxgaming.slotgame.config.GameConstants;
import com.relaxgaming.slotgame.config.SymbolWeightConfig;
import com.relaxgaming.slotgame.generator.GridGenerator;
import com.relaxgaming.slotgame.generator.SymbolGenerator;
import com.relaxgaming.slotgame.model.Grid;
import com.relaxgaming.slotgame.model.Position;
import com.relaxgaming.slotgame.model.Symbol;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for AvalancheProcessor - complete avalanche process.
 */
class AvalancheProcessorTest {
    private Grid grid;
    private GridGenerator gridGenerator;
    private AvalancheProcessor processor;
    
    @BeforeEach
    void setUp() {
        grid = new Grid(GameConstants.GRID_SIZE);
        SymbolWeightConfig weightConfig = ConfigurationFactory.createSymbolWeightConfig();
        SymbolGenerator symbolGenerator = new SymbolGenerator(weightConfig, 123456789L);
        gridGenerator = new GridGenerator(symbolGenerator, GameConstants.GRID_SIZE);
        processor = new AvalancheProcessor(gridGenerator, GameConstants.GRID_SIZE);
        fillGrid(Symbol.EMPTY);
    }
    
    private void fillGrid(Symbol symbol) {
        for (int row = 0; row < GameConstants.GRID_SIZE; row++) {
            for (int col = 0; col < GameConstants.GRID_SIZE; col++) {
                grid.setSymbol(new Position(row, col), symbol);
            }
        }
    }
    
    @Test
    void testCompleteAvalancheProcess() {
        // Setup: H1 at top, destroyed positions in middle
        grid.setSymbol(new Position(0, 0), Symbol.H1);
        grid.setSymbol(new Position(0, 1), Symbol.H2);
        grid.setSymbol(new Position(5, 0), Symbol.L5);
        grid.setSymbol(new Position(5, 1), Symbol.L6);
        
        // Destroyed positions (already EMPTY in grid)
        Set<Position> destroyedPositions = new HashSet<>();
        
        AvalancheResult result = processor.processAvalanche(grid, destroyedPositions);
        
        // Verify result has moves and placements
        assertNotNull(result);
        assertNotNull(result.getMoves());
        assertNotNull(result.getPlacements());
        assertNotNull(result.getGridAfterAvalanche());
        
        // Verify grid is fully populated (no EMPTY)
        Grid finalGrid = result.getGridAfterAvalanche();
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                assertNotEquals(Symbol.EMPTY, finalGrid.getSymbol(new Position(row, col)));
            }
        }
    }
    
    @Test
    void testAvalancheNoDestruction() {
        // Fully populated grid
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                grid.setSymbol(new Position(row, col), Symbol.H1);
            }
        }
        
        Set<Position> destroyedPositions = new HashSet<>();
        
        AvalancheResult result = processor.processAvalanche(grid, destroyedPositions);
        
        // No moves or placements needed
        assertEquals(0, result.getMoveCount());
        assertEquals(0, result.getPlacementCount());
    }
    
    @Test
    void testAvalancheFullGridDestroyed() {
        // Entire grid is EMPTY (all destroyed)
        Set<Position> destroyedPositions = new HashSet<>();
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                destroyedPositions.add(new Position(row, col));
            }
        }
        
        AvalancheResult result = processor.processAvalanche(grid, destroyedPositions);
        
        // No moves (no symbols to move), but 64 placements
        assertEquals(0, result.getMoveCount());
        assertEquals(64, result.getPlacementCount());
        
        // Grid should be fully refilled
        Grid finalGrid = result.getGridAfterAvalanche();
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                assertNotEquals(Symbol.EMPTY, finalGrid.getSymbol(new Position(row, col)));
            }
        }
    }
    
    @Test
    void testAvalancheMultipleColumns() {
        // Multiple columns with gaps
        // Column 0: H1, EMPTY, L5
        // Column 1: EMPTY, H2, EMPTY
        // Column 2: L6, EMPTY, EMPTY
        
        grid.setSymbol(new Position(0, 0), Symbol.H1);
        grid.setSymbol(new Position(2, 0), Symbol.L5);
        
        grid.setSymbol(new Position(1, 1), Symbol.H2);
        
        grid.setSymbol(new Position(0, 2), Symbol.L6);
        
        Set<Position> destroyedPositions = new HashSet<>();
        
        AvalancheResult result = processor.processAvalanche(grid, destroyedPositions);
        
        // Should have moves and placements
        assertTrue(result.getMoveCount() > 0);
        assertTrue(result.getPlacementCount() > 0);
        
        // Final grid should be fully populated
        Grid finalGrid = result.getGridAfterAvalanche();
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                assertNotEquals(Symbol.EMPTY, finalGrid.getSymbol(new Position(row, col)));
            }
        }
    }
    
    @Test
    void testGridValidAfterAvalanche() {
        // Random initial state
        grid.setSymbol(new Position(0, 0), Symbol.H1);
        grid.setSymbol(new Position(3, 1), Symbol.H2);
        grid.setSymbol(new Position(2, 2), Symbol.L5);
        grid.setSymbol(new Position(5, 3), Symbol.WR);
        
        Set<Position> destroyedPositions = new HashSet<>();
        
        AvalancheResult result = processor.processAvalanche(grid, destroyedPositions);
        
        // Verify no EMPTY symbols in final grid
        Grid finalGrid = result.getGridAfterAvalanche();
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                Symbol symbol = finalGrid.getSymbol(new Position(row, col));
                assertNotEquals(Symbol.EMPTY, symbol);
                // Should be valid paying symbol or WR (no BLOCKER generated)
                assertTrue(symbol.isPayingSymbol() || symbol == Symbol.WR);
            }
        }
    }
    
    @Test
    void testSingleColumnAvalanche() {
        // Only column 0 has symbols and gaps
        grid.setSymbol(new Position(0, 0), Symbol.H1);
        grid.setSymbol(new Position(2, 0), Symbol.L5);
        grid.setSymbol(new Position(5, 0), Symbol.H2);
        
        Set<Position> destroyedPositions = new HashSet<>();
        
        AvalancheResult result = processor.processAvalanche(grid, destroyedPositions);
        
        // Should have moves in column 0
        assertTrue(result.getMoveCount() > 0);
        
        // Should refill all columns
        assertTrue(result.getPlacementCount() > 0);
        
        // Final grid fully populated
        Grid finalGrid = result.getGridAfterAvalanche();
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                assertNotEquals(Symbol.EMPTY, finalGrid.getSymbol(new Position(row, col)));
            }
        }
    }
    
    @Test
    void testAvalanchePreservesExistingSymbols() {
        // Bottom row filled
        for (int col = 0; col < 8; col++) {
            grid.setSymbol(new Position(7, col), Symbol.H1);
        }
        
        Set<Position> destroyedPositions = new HashSet<>();
        
        AvalancheResult result = processor.processAvalanche(grid, destroyedPositions);
        
        // Bottom row should still be H1
        Grid finalGrid = result.getGridAfterAvalanche();
        for (int col = 0; col < 8; col++) {
            assertEquals(Symbol.H1, finalGrid.getSymbol(new Position(7, col)));
        }
    }
    
    @Test
    void testGetters() {
        assertEquals(gridGenerator, processor.getGridGenerator());
        assertEquals(GameConstants.GRID_SIZE, processor.getGridSize());
    }
    
    @Test
    void testGridDeepCopyInResult() {
        // Setup simple grid
        grid.setSymbol(new Position(0, 0), Symbol.H1);
        
        Set<Position> destroyedPositions = new HashSet<>();
        AvalancheResult result = processor.processAvalanche(grid, destroyedPositions);
        
        // Modify original grid
        grid.setSymbol(new Position(0, 0), Symbol.L5);
        
        // Result grid should be unchanged (deep copy)
        Grid resultGrid = result.getGridAfterAvalanche();
        assertNotEquals(Symbol.L5, resultGrid.getSymbol(new Position(0, 0)));
    }
    
    @Test
    void testEmptyTopRowsAfterGravity() {
        // After gravity, empty should only be at top
        // Setup: symbols at various positions
        grid.setSymbol(new Position(1, 0), Symbol.H1);
        grid.setSymbol(new Position(3, 0), Symbol.H2);
        grid.setSymbol(new Position(6, 0), Symbol.L5);
        
        Set<Position> destroyedPositions = new HashSet<>();
        processor.processAvalanche(grid, destroyedPositions);
        
        // After avalanche, grid should be fully populated
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                assertNotEquals(Symbol.EMPTY, grid.getSymbol(new Position(row, col)));
            }
        }
    }
}

