package com.relaxgaming.slotgame.model;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Position class.
 */
class PositionTest {
    
    @Test
    void testConstructorAndGetters() {
        Position pos = new Position(3, 5);
        assertEquals(3, pos.getRow());
        assertEquals(5, pos.getColumn());
    }
    
    @Test
    void testGetAdjacentPositions_MiddleOfGrid() {
        Position pos = new Position(4, 4);
        List<Position> adjacent = pos.getAdjacentPositions(8);
        
        assertEquals(4, adjacent.size());
        assertTrue(adjacent.contains(new Position(3, 4))); // Up
        assertTrue(adjacent.contains(new Position(5, 4))); // Down
        assertTrue(adjacent.contains(new Position(4, 3))); // Left
        assertTrue(adjacent.contains(new Position(4, 5))); // Right
    }
    
    @Test
    void testGetAdjacentPositions_TopLeftCorner() {
        Position pos = new Position(0, 0);
        List<Position> adjacent = pos.getAdjacentPositions(8);
        
        assertEquals(2, adjacent.size());
        assertTrue(adjacent.contains(new Position(1, 0))); // Down
        assertTrue(adjacent.contains(new Position(0, 1))); // Right
    }
    
    @Test
    void testGetAdjacentPositions_TopRightCorner() {
        Position pos = new Position(0, 7);
        List<Position> adjacent = pos.getAdjacentPositions(8);
        
        assertEquals(2, adjacent.size());
        assertTrue(adjacent.contains(new Position(1, 7))); // Down
        assertTrue(adjacent.contains(new Position(0, 6))); // Left
    }
    
    @Test
    void testGetAdjacentPositions_BottomLeftCorner() {
        Position pos = new Position(7, 0);
        List<Position> adjacent = pos.getAdjacentPositions(8);
        
        assertEquals(2, adjacent.size());
        assertTrue(adjacent.contains(new Position(6, 0))); // Up
        assertTrue(adjacent.contains(new Position(7, 1))); // Right
    }
    
    @Test
    void testGetAdjacentPositions_BottomRightCorner() {
        Position pos = new Position(7, 7);
        List<Position> adjacent = pos.getAdjacentPositions(8);
        
        assertEquals(2, adjacent.size());
        assertTrue(adjacent.contains(new Position(6, 7))); // Up
        assertTrue(adjacent.contains(new Position(7, 6))); // Left
    }
    
    @Test
    void testGetAdjacentPositions_TopEdge() {
        Position pos = new Position(0, 4);
        List<Position> adjacent = pos.getAdjacentPositions(8);
        
        assertEquals(3, adjacent.size());
        assertTrue(adjacent.contains(new Position(1, 4))); // Down
        assertTrue(adjacent.contains(new Position(0, 3))); // Left
        assertTrue(adjacent.contains(new Position(0, 5))); // Right
    }
    
    @Test
    void testGetAdjacentPositions_LeftEdge() {
        Position pos = new Position(4, 0);
        List<Position> adjacent = pos.getAdjacentPositions(8);
        
        assertEquals(3, adjacent.size());
        assertTrue(adjacent.contains(new Position(3, 0))); // Up
        assertTrue(adjacent.contains(new Position(5, 0))); // Down
        assertTrue(adjacent.contains(new Position(4, 1))); // Right
    }
    
    @Test
    void testGetAdjacentPositions_NoDiagonals() {
        Position pos = new Position(4, 4);
        List<Position> adjacent = pos.getAdjacentPositions(8);
        
        // Verify no diagonal positions
        assertFalse(adjacent.contains(new Position(3, 3))); // Top-left diagonal
        assertFalse(adjacent.contains(new Position(3, 5))); // Top-right diagonal
        assertFalse(adjacent.contains(new Position(5, 3))); // Bottom-left diagonal
        assertFalse(adjacent.contains(new Position(5, 5))); // Bottom-right diagonal
    }
    
    @Test
    void testIsValid_ValidPositions() {
        assertTrue(new Position(0, 0).isValid(8));
        assertTrue(new Position(7, 7).isValid(8));
        assertTrue(new Position(4, 4).isValid(8));
        assertTrue(new Position(0, 7).isValid(8));
        assertTrue(new Position(7, 0).isValid(8));
    }
    
    @Test
    void testIsValid_InvalidPositions() {
        assertFalse(new Position(-1, 0).isValid(8));
        assertFalse(new Position(0, -1).isValid(8));
        assertFalse(new Position(8, 0).isValid(8));
        assertFalse(new Position(0, 8).isValid(8));
        assertFalse(new Position(8, 8).isValid(8));
        assertFalse(new Position(-1, -1).isValid(8));
    }
    
    @Test
    void testEquals_SamePosition() {
        Position pos1 = new Position(3, 5);
        Position pos2 = new Position(3, 5);
        
        assertEquals(pos1, pos2);
        assertEquals(pos1, pos1); // Self-equality
    }
    
    @Test
    void testEquals_DifferentPositions() {
        Position pos1 = new Position(3, 5);
        Position pos2 = new Position(3, 6);
        Position pos3 = new Position(4, 5);
        
        assertNotEquals(pos1, pos2);
        assertNotEquals(pos1, pos3);
        assertNotEquals(pos2, pos3);
    }
    
    @Test
    void testEquals_WithNull() {
        Position pos = new Position(3, 5);
        assertNotEquals(pos, null);
    }
    
    @Test
    void testEquals_WithDifferentType() {
        Position pos = new Position(3, 5);
        assertNotEquals(pos, "not a position");
    }
    
    @Test
    void testHashCode_ConsistentWithEquals() {
        Position pos1 = new Position(3, 5);
        Position pos2 = new Position(3, 5);
        Position pos3 = new Position(4, 5);
        
        // Same positions should have same hash code
        assertEquals(pos1.hashCode(), pos2.hashCode());
        
        // Different positions might have different hash codes (not guaranteed but likely)
        // This is just for documentation - hash codes can collide
        assertNotEquals(pos1.hashCode(), pos3.hashCode());
    }
    
    @Test
    void testToString() {
        Position pos = new Position(3, 5);
        String str = pos.toString();
        
        assertTrue(str.contains("3"));
        assertTrue(str.contains("5"));
    }
}

