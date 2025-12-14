package com.relaxgaming.slotgame.avalanche;

import com.relaxgaming.slotgame.model.Position;
import com.relaxgaming.slotgame.model.Symbol;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for SymbolMove DTO.
 */
class SymbolMoveTest {
    
    @Test
    void testConstructorAndGetters() {
        Position from = new Position(0, 0);
        Position to = new Position(3, 0);
        Symbol symbol = Symbol.H1;
        
        SymbolMove move = new SymbolMove(from, to, symbol);
        
        assertEquals(from, move.getFrom());
        assertEquals(to, move.getTo());
        assertEquals(symbol, move.getSymbol());
    }
    
    @Test
    void testGetDistance() {
        SymbolMove move = new SymbolMove(
            new Position(0, 0),
            new Position(5, 0),
            Symbol.H1
        );
        
        assertEquals(5, move.getDistance());
    }
    
    @Test
    void testGetDistanceNoMove() {
        SymbolMove move = new SymbolMove(
            new Position(5, 0),
            new Position(5, 0),
            Symbol.H1
        );
        
        assertEquals(0, move.getDistance());
    }
    
    @Test
    void testGetDistanceNegative() {
        // This shouldn't happen in practice, but test it
        SymbolMove move = new SymbolMove(
            new Position(5, 0),
            new Position(2, 0),
            Symbol.H1
        );
        
        assertEquals(-3, move.getDistance());
    }
    
    @Test
    void testToString() {
        SymbolMove move = new SymbolMove(
            new Position(0, 0),
            new Position(3, 0),
            Symbol.H1
        );
        
        String toString = move.toString();
        assertTrue(toString.contains("SymbolMove"));
        assertTrue(toString.contains("H1"));
        assertTrue(toString.contains("distance=3"));
    }
    
    @Test
    void testEquals() {
        SymbolMove move1 = new SymbolMove(new Position(0, 0), new Position(3, 0), Symbol.H1);
        SymbolMove move2 = new SymbolMove(new Position(0, 0), new Position(3, 0), Symbol.H1);
        SymbolMove move3 = new SymbolMove(new Position(0, 0), new Position(4, 0), Symbol.H1);
        
        assertEquals(move1, move2);
        assertNotEquals(move1, move3);
        assertEquals(move1, move1);
        assertNotEquals(move1, null);
        assertNotEquals(move1, "not a move");
    }
    
    @Test
    void testHashCode() {
        SymbolMove move1 = new SymbolMove(new Position(0, 0), new Position(3, 0), Symbol.H1);
        SymbolMove move2 = new SymbolMove(new Position(0, 0), new Position(3, 0), Symbol.H1);
        
        assertEquals(move1.hashCode(), move2.hashCode());
    }
}

