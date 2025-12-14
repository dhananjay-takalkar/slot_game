package com.relaxgaming.slotgame.avalanche;

import com.relaxgaming.slotgame.config.GameConstants;
import com.relaxgaming.slotgame.model.Grid;
import com.relaxgaming.slotgame.model.Position;
import com.relaxgaming.slotgame.model.Symbol;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for GravityApplier utility.
 */
class GravityApplierTest {
    private Grid grid;
    
    @BeforeEach
    void setUp() {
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
    
    @Test
    void testCannotInstantiate() {
        assertThrows(InvocationTargetException.class, () -> {
            Constructor<GravityApplier> constructor = GravityApplier.class.getDeclaredConstructor();
            constructor.setAccessible(true);
            constructor.newInstance();
        });
        
        InvocationTargetException e = assertThrows(InvocationTargetException.class, () -> {
            Constructor<GravityApplier> constructor = GravityApplier.class.getDeclaredConstructor();
            constructor.setAccessible(true);
            constructor.newInstance();
        });
        assertTrue(e.getCause() instanceof UnsupportedOperationException);
    }
    
    @Test
    void testSimpleGravityOneColumn() {
        // Column 0: H1, EMPTY, L5, EMPTY, EMPTY, H2, L6, EMPTY
        grid.setSymbol(new Position(0, 0), Symbol.H1);
        grid.setSymbol(new Position(1, 0), Symbol.EMPTY);
        grid.setSymbol(new Position(2, 0), Symbol.L5);
        grid.setSymbol(new Position(3, 0), Symbol.EMPTY);
        grid.setSymbol(new Position(4, 0), Symbol.EMPTY);
        grid.setSymbol(new Position(5, 0), Symbol.H2);
        grid.setSymbol(new Position(6, 0), Symbol.L6);
        grid.setSymbol(new Position(7, 0), Symbol.EMPTY);
        
        List<SymbolMove> moves = GravityApplier.applyGravity(grid);
        
        // After gravity: EMPTY, EMPTY, EMPTY, EMPTY, H1, L5, H2, L6
        assertEquals(Symbol.EMPTY, grid.getSymbol(new Position(0, 0)));
        assertEquals(Symbol.EMPTY, grid.getSymbol(new Position(1, 0)));
        assertEquals(Symbol.EMPTY, grid.getSymbol(new Position(2, 0)));
        assertEquals(Symbol.EMPTY, grid.getSymbol(new Position(3, 0)));
        assertEquals(Symbol.H1, grid.getSymbol(new Position(4, 0)));
        assertEquals(Symbol.L5, grid.getSymbol(new Position(5, 0)));
        assertEquals(Symbol.H2, grid.getSymbol(new Position(6, 0)));
        assertEquals(Symbol.L6, grid.getSymbol(new Position(7, 0)));
        
        // Should have moves for symbols that changed position
        assertTrue(moves.size() > 0);
    }
    
    @Test
    void testNoGravityNeeded() {
        // Fill grid with no EMPTY in middle (all at top)
        for (int col = 0; col < 8; col++) {
            for (int row = 3; row < 8; row++) {
                grid.setSymbol(new Position(row, col), Symbol.H1);
            }
        }
        
        GravityApplier.applyGravity(grid);
        
        // No moves needed (grid unchanged)
        
        // Grid should be unchanged
        for (int col = 0; col < 8; col++) {
            for (int row = 3; row < 8; row++) {
                assertEquals(Symbol.H1, grid.getSymbol(new Position(row, col)));
            }
        }
    }
    
    @Test
    void testFullColumnEmpty() {
        // Column 0 is all EMPTY
        // (already set by setUp)
        
        List<SymbolMove> moves = GravityApplier.applyGravity(grid);
        
        // No moves (no symbols to move)
        assertEquals(0, moves.size());
        
        // Column should still be EMPTY
        for (int row = 0; row < 8; row++) {
            assertEquals(Symbol.EMPTY, grid.getSymbol(new Position(row, 0)));
        }
    }
    
    @Test
    void testGravityMultipleColumns() {
        // Column 0: H1, EMPTY, L5
        grid.setSymbol(new Position(0, 0), Symbol.H1);
        grid.setSymbol(new Position(2, 0), Symbol.L5);
        
        // Column 1: EMPTY, H2, EMPTY, L6
        grid.setSymbol(new Position(1, 1), Symbol.H2);
        grid.setSymbol(new Position(3, 1), Symbol.L6);
        
        List<SymbolMove> moves = GravityApplier.applyGravity(grid);
        
        // Column 0 after: EMPTY, EMPTY, EMPTY, EMPTY, EMPTY, EMPTY, H1, L5
        assertEquals(Symbol.H1, grid.getSymbol(new Position(6, 0)));
        assertEquals(Symbol.L5, grid.getSymbol(new Position(7, 0)));
        
        // Column 1 after: EMPTY, EMPTY, EMPTY, EMPTY, EMPTY, EMPTY, H2, L6
        assertEquals(Symbol.H2, grid.getSymbol(new Position(6, 1)));
        assertEquals(Symbol.L6, grid.getSymbol(new Position(7, 1)));
        
        // Should have moves from both columns
        assertTrue(moves.size() > 0);
    }
    
    @Test
    void testGravityBottomRowFull() {
        // Bottom row already full, gaps above
        for (int col = 0; col < 8; col++) {
            grid.setSymbol(new Position(7, col), Symbol.H1);
            grid.setSymbol(new Position(5, col), Symbol.H2);
        }
        
        GravityApplier.applyGravity(grid);
        
        // After gravity, bottom 2 rows should be full
        for (int col = 0; col < 8; col++) {
            assertEquals(Symbol.H2, grid.getSymbol(new Position(6, col)));
            assertEquals(Symbol.H1, grid.getSymbol(new Position(7, col)));
        }
    }
    
    @Test
    void testSingleSymbolAtTop() {
        // Single symbol at top of column
        grid.setSymbol(new Position(0, 0), Symbol.H1);
        
        List<SymbolMove> moves = GravityApplier.applyGravity(grid);
        
        // Should move to bottom
        assertEquals(Symbol.EMPTY, grid.getSymbol(new Position(0, 0)));
        assertEquals(Symbol.H1, grid.getSymbol(new Position(7, 0)));
        
        // Should have one move
        assertEquals(1, moves.size());
        assertEquals(Symbol.H1, moves.get(0).getSymbol());
        assertEquals(new Position(0, 0), moves.get(0).getFrom());
        assertEquals(new Position(7, 0), moves.get(0).getTo());
    }
    
    @Test
    void testNoEmptyPositions() {
        // Fill entire grid with symbols
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                grid.setSymbol(new Position(row, col), Symbol.H1);
            }
        }
        
        GravityApplier.applyGravity(grid);
        
        // No moves needed (grid unchanged)
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                assertEquals(Symbol.H1, grid.getSymbol(new Position(row, col)));
            }
        }
    }
    
    @Test
    void testEmptyGapInMiddle() {
        // Column with gap in middle
        // Row 0: H1
        // Row 1: H2
        // Row 2: EMPTY
        // Row 3: EMPTY
        // Row 4: L5
        // Row 5-7: EMPTY
        
        grid.setSymbol(new Position(0, 0), Symbol.H1);
        grid.setSymbol(new Position(1, 0), Symbol.H2);
        grid.setSymbol(new Position(4, 0), Symbol.L5);
        
        GravityApplier.applyGravity(grid);
        
        // After gravity: EMPTY, EMPTY, EMPTY, EMPTY, EMPTY, H1, H2, L5
        assertEquals(Symbol.H1, grid.getSymbol(new Position(5, 0)));
        assertEquals(Symbol.H2, grid.getSymbol(new Position(6, 0)));
        assertEquals(Symbol.L5, grid.getSymbol(new Position(7, 0)));
        
        // Top should be empty
        for (int row = 0; row < 5; row++) {
            assertEquals(Symbol.EMPTY, grid.getSymbol(new Position(row, 0)));
        }
    }
    
    @Test
    void testMixedSymbolTypes() {
        // Test with different symbol types
        grid.setSymbol(new Position(0, 0), Symbol.H1);
        grid.setSymbol(new Position(2, 0), Symbol.WR);
        grid.setSymbol(new Position(4, 0), Symbol.L5);
        grid.setSymbol(new Position(6, 0), Symbol.BLOCKER);
        
        GravityApplier.applyGravity(grid);
        
        // After gravity: bottom 4 rows filled, top 4 empty
        assertEquals(Symbol.H1, grid.getSymbol(new Position(4, 0)));
        assertEquals(Symbol.WR, grid.getSymbol(new Position(5, 0)));
        assertEquals(Symbol.L5, grid.getSymbol(new Position(6, 0)));
        assertEquals(Symbol.BLOCKER, grid.getSymbol(new Position(7, 0)));
    }
    
    @Test
    void testComplexPattern() {
        // More complex pattern across multiple columns
        // Column 0: H1, EMPTY, EMPTY, L5
        // Column 1: EMPTY, H2, EMPTY, EMPTY
        // Column 2: L6, EMPTY, H3, EMPTY
        
        grid.setSymbol(new Position(0, 0), Symbol.H1);
        grid.setSymbol(new Position(3, 0), Symbol.L5);
        
        grid.setSymbol(new Position(1, 1), Symbol.H2);
        
        grid.setSymbol(new Position(0, 2), Symbol.L6);
        grid.setSymbol(new Position(2, 2), Symbol.H3);
        
        List<SymbolMove> moves = GravityApplier.applyGravity(grid);
        
        // Verify column 0
        assertEquals(Symbol.H1, grid.getSymbol(new Position(6, 0)));
        assertEquals(Symbol.L5, grid.getSymbol(new Position(7, 0)));
        
        // Verify column 1
        assertEquals(Symbol.H2, grid.getSymbol(new Position(7, 1)));
        
        // Verify column 2
        assertEquals(Symbol.L6, grid.getSymbol(new Position(6, 2)));
        assertEquals(Symbol.H3, grid.getSymbol(new Position(7, 2)));
        
        assertTrue(moves.size() > 0);
    }
    
    @Test
    void testAllColumnsIndependent() {
        // Each column has different pattern
        for (int col = 0; col < 8; col++) {
            // Put symbols at different positions in each column
            grid.setSymbol(new Position(col, col), Symbol.H1);
        }
        
        List<SymbolMove> moves = GravityApplier.applyGravity(grid);
        
        // Each column should have symbol at bottom
        for (int col = 0; col < 8; col++) {
            assertEquals(Symbol.H1, grid.getSymbol(new Position(7, col)));
        }
        
        // Should have 7 moves (column 7 already at bottom)
        assertEquals(7, moves.size());
    }
}

