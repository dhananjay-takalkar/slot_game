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
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for SymbolRefiller.
 */
class SymbolRefillerTest {
    private Grid grid;
    private GridGenerator gridGenerator;
    private SymbolRefiller refiller;
    
    @BeforeEach
    void setUp() {
        grid = new Grid(GameConstants.GRID_SIZE);
        SymbolWeightConfig weightConfig = ConfigurationFactory.createSymbolWeightConfig();
        SymbolGenerator symbolGenerator = new SymbolGenerator(weightConfig, 123456789L);
        gridGenerator = new GridGenerator(symbolGenerator, GameConstants.GRID_SIZE);
        refiller = new SymbolRefiller(gridGenerator);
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
    void testRefillTopPositions() {
        // Simulate after gravity: top 3 rows empty, rest filled
        for (int col = 0; col < 8; col++) {
            for (int row = 3; row < 8; row++) {
                grid.setSymbol(new Position(row, col), Symbol.H1);
            }
        }
        
        List<SymbolPlacement> placements = refiller.fillEmptyPositions(grid);
        
        // Should have 3 placements per column (3 * 8 = 24)
        assertEquals(24, placements.size());
        
        // Verify grid is fully populated
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                assertNotEquals(Symbol.EMPTY, grid.getSymbol(new Position(row, col)));
            }
        }
    }
    
    @Test
    void testNoEmptyPositionsNoRefill() {
        // Fill entire grid
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                grid.setSymbol(new Position(row, col), Symbol.H1);
            }
        }
        
        List<SymbolPlacement> placements = refiller.fillEmptyPositions(grid);
        
        // No placements needed
        assertEquals(0, placements.size());
    }
    
    @Test
    void testRefillSingleColumn() {
        // Column 0: top 5 rows empty
        for (int row = 5; row < 8; row++) {
            grid.setSymbol(new Position(row, 0), Symbol.H1);
        }
        
        // Other columns filled
        for (int col = 1; col < 8; col++) {
            for (int row = 0; row < 8; row++) {
                grid.setSymbol(new Position(row, col), Symbol.L5);
            }
        }
        
        List<SymbolPlacement> placements = refiller.fillEmptyPositions(grid);
        
        // Should have 5 placements (column 0 only)
        assertEquals(5, placements.size());
        
        // Verify column 0 is filled
        for (int row = 0; row < 5; row++) {
            assertNotEquals(Symbol.EMPTY, grid.getSymbol(new Position(row, 0)));
        }
    }
    
    @Test
    void testRefillEntireGrid() {
        // Entire grid is empty
        List<SymbolPlacement> placements = refiller.fillEmptyPositions(grid);
        
        // Should have 64 placements (8 * 8)
        assertEquals(64, placements.size());
        
        // Verify grid is fully populated
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                assertNotEquals(Symbol.EMPTY, grid.getSymbol(new Position(row, col)));
            }
        }
    }
    
    @Test
    void testRefillStopsAtNonEmpty() {
        // Column 0: rows 0-2 empty, row 3 filled, rows 4-7 empty
        grid.setSymbol(new Position(3, 0), Symbol.H1);
        
        List<SymbolPlacement> placements = refiller.fillEmptyPositions(grid);
        
        // Should only fill top 3 rows of column 0 (stops at row 3)
        // Other columns fully filled (8 * 8 = 64)
        // Total = 3 + (7 * 8) = 59
        assertEquals(59, placements.size());
        
        // Verify column 0: rows 0-2 filled, row 3 unchanged, rows 4-7 still empty
        assertNotEquals(Symbol.EMPTY, grid.getSymbol(new Position(0, 0)));
        assertNotEquals(Symbol.EMPTY, grid.getSymbol(new Position(1, 0)));
        assertNotEquals(Symbol.EMPTY, grid.getSymbol(new Position(2, 0)));
        assertEquals(Symbol.H1, grid.getSymbol(new Position(3, 0)));
        assertEquals(Symbol.EMPTY, grid.getSymbol(new Position(4, 0)));
    }
    
    @Test
    void testRefillUsesGenerator() {
        // Fill top row only
        for (int col = 0; col < 8; col++) {
            for (int row = 1; row < 8; row++) {
                grid.setSymbol(new Position(row, col), Symbol.H1);
            }
        }
        
        List<SymbolPlacement> placements = refiller.fillEmptyPositions(grid);
        
        // Should have 8 placements (one per column)
        assertEquals(8, placements.size());
        
        // Verify all placements have paying symbols (no BLOCKER, no EMPTY)
        for (SymbolPlacement placement : placements) {
            assertTrue(placement.getSymbol().isPayingSymbol() || placement.getSymbol() == Symbol.WR);
            assertNotEquals(Symbol.EMPTY, placement.getSymbol());
            assertNotEquals(Symbol.BLOCKER, placement.getSymbol());
        }
    }
    
    @Test
    void testRefillDifferentColumns() {
        // Different empty counts per column
        // Column 0: 2 empty
        // Column 1: 3 empty
        // Column 2: 1 empty
        // Others: 0 empty
        
        for (int row = 2; row < 8; row++) {
            grid.setSymbol(new Position(row, 0), Symbol.H1);
        }
        
        for (int row = 3; row < 8; row++) {
            grid.setSymbol(new Position(row, 1), Symbol.H1);
        }
        
        for (int row = 1; row < 8; row++) {
            grid.setSymbol(new Position(row, 2), Symbol.H1);
        }
        
        for (int col = 3; col < 8; col++) {
            for (int row = 0; row < 8; row++) {
                grid.setSymbol(new Position(row, col), Symbol.H1);
            }
        }
        
        List<SymbolPlacement> placements = refiller.fillEmptyPositions(grid);
        
        // Should have 2 + 3 + 1 = 6 placements
        assertEquals(6, placements.size());
    }
    
    @Test
    void testPlacementsHaveCorrectPositions() {
        // Top 2 rows of column 0 empty
        for (int row = 2; row < 8; row++) {
            grid.setSymbol(new Position(row, 0), Symbol.H1);
        }
        
        // Other columns filled
        for (int col = 1; col < 8; col++) {
            for (int row = 0; row < 8; row++) {
                grid.setSymbol(new Position(row, col), Symbol.L5);
            }
        }
        
        List<SymbolPlacement> placements = refiller.fillEmptyPositions(grid);
        
        // Should have 2 placements at [0,0] and [1,0]
        assertEquals(2, placements.size());
        assertEquals(new Position(0, 0), placements.get(0).getPosition());
        assertEquals(new Position(1, 0), placements.get(1).getPosition());
    }
}

