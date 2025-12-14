package com.relaxgaming.slotgame.model;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Grid class.
 */
class GridTest {
    
    @Test
    void testConstructor_InitializesEmptyGrid() {
        Grid grid = new Grid(8);
        
        assertEquals(8, grid.getSize());
        
        // All cells should be EMPTY initially
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                Position pos = new Position(row, col);
                assertEquals(Symbol.EMPTY, grid.getSymbol(pos));
            }
        }
    }
    
    @Test
    void testConstructor_DifferentSize() {
        Grid grid = new Grid(5);
        assertEquals(5, grid.getSize());
    }
    
    @Test
    void testGetSetSymbol() {
        Grid grid = new Grid(8);
        Position pos = new Position(3, 5);
        
        grid.setSymbol(pos, Symbol.H1);
        assertEquals(Symbol.H1, grid.getSymbol(pos));
        
        grid.setSymbol(pos, Symbol.L7);
        assertEquals(Symbol.L7, grid.getSymbol(pos));
    }
    
    @Test
    void testGetSymbol_ThrowsExceptionForInvalidPosition() {
        Grid grid = new Grid(8);
        
        assertThrows(IndexOutOfBoundsException.class, () -> {
            grid.getSymbol(new Position(-1, 0));
        });
        
        assertThrows(IndexOutOfBoundsException.class, () -> {
            grid.getSymbol(new Position(0, -1));
        });
        
        assertThrows(IndexOutOfBoundsException.class, () -> {
            grid.getSymbol(new Position(8, 0));
        });
        
        assertThrows(IndexOutOfBoundsException.class, () -> {
            grid.getSymbol(new Position(0, 8));
        });
    }
    
    @Test
    void testSetSymbol_ThrowsExceptionForInvalidPosition() {
        Grid grid = new Grid(8);
        
        assertThrows(IndexOutOfBoundsException.class, () -> {
            grid.setSymbol(new Position(-1, 0), Symbol.H1);
        });
        
        assertThrows(IndexOutOfBoundsException.class, () -> {
            grid.setSymbol(new Position(8, 8), Symbol.H1);
        });
    }
    
    @Test
    void testGetCell() {
        Grid grid = new Grid(8);
        Position pos = new Position(2, 4);
        
        Cell cell = grid.getCell(pos);
        assertNotNull(cell);
        assertEquals(Symbol.EMPTY, cell.getSymbol());
        
        // Modify cell and verify it's the same cell
        cell.setSymbol(Symbol.H1);
        assertEquals(Symbol.H1, grid.getSymbol(pos));
    }
    
    @Test
    void testGetCell_ThrowsExceptionForInvalidPosition() {
        Grid grid = new Grid(8);
        
        assertThrows(IndexOutOfBoundsException.class, () -> {
            grid.getCell(new Position(10, 10));
        });
    }
    
    @Test
    void testDeepCopy_CreatesIndependentCopy() {
        Grid original = new Grid(8);
        
        // Set some symbols in original
        original.setSymbol(new Position(0, 0), Symbol.H1);
        original.setSymbol(new Position(1, 1), Symbol.L5);
        original.setSymbol(new Position(2, 2), Symbol.WR);
        
        Grid copy = original.deepCopy();
        
        // Verify copy has same symbols
        assertEquals(Symbol.H1, copy.getSymbol(new Position(0, 0)));
        assertEquals(Symbol.L5, copy.getSymbol(new Position(1, 1)));
        assertEquals(Symbol.WR, copy.getSymbol(new Position(2, 2)));
        
        // Modify original
        original.setSymbol(new Position(0, 0), Symbol.BLOCKER);
        
        // Verify copy is unchanged
        assertEquals(Symbol.H1, copy.getSymbol(new Position(0, 0)));
    }
    
    @Test
    void testDeepCopy_CopiesMarkedForDestruction() {
        Grid original = new Grid(8);
        Position pos = new Position(3, 3);
        
        original.setSymbol(pos, Symbol.H1);
        original.getCell(pos).setMarkedForDestruction(true);
        
        Grid copy = original.deepCopy();
        
        assertTrue(copy.getCell(pos).isMarkedForDestruction());
        assertEquals(Symbol.H1, copy.getSymbol(pos));
    }
    
    @Test
    void testDeepCopy_IndependentCells() {
        Grid original = new Grid(8);
        Position pos = new Position(4, 4);
        
        original.setSymbol(pos, Symbol.H1);
        
        Grid copy = original.deepCopy();
        
        // Modify original cell's destruction flag
        original.getCell(pos).setMarkedForDestruction(true);
        
        // Copy should not be affected
        assertFalse(copy.getCell(pos).isMarkedForDestruction());
    }
    
    @Test
    void testGetAllPositions() {
        Grid grid = new Grid(8);
        List<Position> positions = grid.getAllPositions();
        
        assertEquals(64, positions.size()); // 8x8 = 64
        
        // Verify all positions are included
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                Position expected = new Position(row, col);
                assertTrue(positions.contains(expected), 
                    "Position " + expected + " should be in list");
            }
        }
    }
    
    @Test
    void testGetAllPositions_DifferentSize() {
        Grid grid = new Grid(5);
        List<Position> positions = grid.getAllPositions();
        
        assertEquals(25, positions.size()); // 5x5 = 25
    }
    
    @Test
    void testToString_ContainsGridInfo() {
        Grid grid = new Grid(8);
        String str = grid.toString();
        
        assertNotNull(str);
        assertTrue(str.contains("Grid"));
        assertTrue(str.contains("8"));
    }
    
    @Test
    void testToString_ShowsSymbols() {
        Grid grid = new Grid(8);
        grid.setSymbol(new Position(0, 0), Symbol.H1);
        grid.setSymbol(new Position(0, 1), Symbol.L5);
        
        String str = grid.toString();
        
        assertTrue(str.contains("H1"));
        assertTrue(str.contains("L5"));
    }
    
    @Test
    void testMultipleSymbolsInGrid() {
        Grid grid = new Grid(8);
        
        // Set different symbols at different positions
        grid.setSymbol(new Position(0, 0), Symbol.H1);
        grid.setSymbol(new Position(1, 0), Symbol.H2);
        grid.setSymbol(new Position(2, 0), Symbol.H3);
        grid.setSymbol(new Position(3, 0), Symbol.H4);
        grid.setSymbol(new Position(4, 0), Symbol.L5);
        grid.setSymbol(new Position(5, 0), Symbol.L6);
        grid.setSymbol(new Position(6, 0), Symbol.L7);
        grid.setSymbol(new Position(7, 0), Symbol.L8);
        
        // Verify all were set correctly
        assertEquals(Symbol.H1, grid.getSymbol(new Position(0, 0)));
        assertEquals(Symbol.H2, grid.getSymbol(new Position(1, 0)));
        assertEquals(Symbol.H3, grid.getSymbol(new Position(2, 0)));
        assertEquals(Symbol.H4, grid.getSymbol(new Position(3, 0)));
        assertEquals(Symbol.L5, grid.getSymbol(new Position(4, 0)));
        assertEquals(Symbol.L6, grid.getSymbol(new Position(5, 0)));
        assertEquals(Symbol.L7, grid.getSymbol(new Position(6, 0)));
        assertEquals(Symbol.L8, grid.getSymbol(new Position(7, 0)));
    }
}

