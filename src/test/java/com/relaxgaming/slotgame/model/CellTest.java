package com.relaxgaming.slotgame.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Cell class.
 */
class CellTest {
    
    @Test
    void testConstructor() {
        Cell cell = new Cell(Symbol.H1);
        assertEquals(Symbol.H1, cell.getSymbol());
        assertFalse(cell.isMarkedForDestruction());
    }
    
    @Test
    void testSetSymbol() {
        Cell cell = new Cell(Symbol.H1);
        cell.setSymbol(Symbol.L5);
        assertEquals(Symbol.L5, cell.getSymbol());
    }
    
    @Test
    void testMarkedForDestruction() {
        Cell cell = new Cell(Symbol.H1);
        
        assertFalse(cell.isMarkedForDestruction());
        
        cell.setMarkedForDestruction(true);
        assertTrue(cell.isMarkedForDestruction());
        
        cell.setMarkedForDestruction(false);
        assertFalse(cell.isMarkedForDestruction());
    }
    
    @Test
    void testDestroy() {
        Cell cell = new Cell(Symbol.H1);
        cell.setMarkedForDestruction(true);
        
        cell.destroy();
        
        assertEquals(Symbol.EMPTY, cell.getSymbol());
        assertFalse(cell.isMarkedForDestruction());
    }
    
    @Test
    void testDestroy_ResetsFlag() {
        Cell cell = new Cell(Symbol.L7);
        cell.setMarkedForDestruction(true);
        
        cell.destroy();
        
        assertFalse(cell.isMarkedForDestruction());
    }
    
    @Test
    void testIsEmpty_WhenEmpty() {
        Cell cell = new Cell(Symbol.EMPTY);
        assertTrue(cell.isEmpty());
    }
    
    @Test
    void testIsEmpty_WhenNotEmpty() {
        Cell cell = new Cell(Symbol.H1);
        assertFalse(cell.isEmpty());
        
        cell.setSymbol(Symbol.L5);
        assertFalse(cell.isEmpty());
        
        cell.setSymbol(Symbol.WR);
        assertFalse(cell.isEmpty());
    }
    
    @Test
    void testIsEmpty_AfterDestroy() {
        Cell cell = new Cell(Symbol.H1);
        assertFalse(cell.isEmpty());
        
        cell.destroy();
        assertTrue(cell.isEmpty());
    }
    
    @Test
    void testMutability() {
        // Test that Cell is mutable (can change state)
        Cell cell = new Cell(Symbol.H1);
        
        // Change symbol multiple times
        cell.setSymbol(Symbol.L5);
        assertEquals(Symbol.L5, cell.getSymbol());
        
        cell.setSymbol(Symbol.WR);
        assertEquals(Symbol.WR, cell.getSymbol());
        
        // Mark and unmark
        cell.setMarkedForDestruction(true);
        assertTrue(cell.isMarkedForDestruction());
        
        cell.setMarkedForDestruction(false);
        assertFalse(cell.isMarkedForDestruction());
    }
    
    @Test
    void testToString_NotMarked() {
        Cell cell = new Cell(Symbol.H1);
        String str = cell.toString();
        assertTrue(str.contains("H1"));
        assertFalse(str.contains("*"));
    }
    
    @Test
    void testToString_Marked() {
        Cell cell = new Cell(Symbol.H1);
        cell.setMarkedForDestruction(true);
        String str = cell.toString();
        assertTrue(str.contains("H1"));
        assertTrue(str.contains("*"));
    }
}

