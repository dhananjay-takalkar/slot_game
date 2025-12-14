package com.relaxgaming.slotgame.avalanche;

import com.relaxgaming.slotgame.model.Position;
import com.relaxgaming.slotgame.model.Symbol;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for SymbolPlacement DTO.
 */
class SymbolPlacementTest {
    
    @Test
    void testConstructorAndGetters() {
        Position position = new Position(0, 0);
        Symbol symbol = Symbol.H1;
        
        SymbolPlacement placement = new SymbolPlacement(position, symbol);
        
        assertEquals(position, placement.getPosition());
        assertEquals(symbol, placement.getSymbol());
    }
    
    @Test
    void testToString() {
        SymbolPlacement placement = new SymbolPlacement(new Position(0, 0), Symbol.H1);
        
        String toString = placement.toString();
        assertTrue(toString.contains("SymbolPlacement"));
        assertTrue(toString.contains("H1"));
    }
    
    @Test
    void testEquals() {
        SymbolPlacement placement1 = new SymbolPlacement(new Position(0, 0), Symbol.H1);
        SymbolPlacement placement2 = new SymbolPlacement(new Position(0, 0), Symbol.H1);
        SymbolPlacement placement3 = new SymbolPlacement(new Position(0, 1), Symbol.H1);
        SymbolPlacement placement4 = new SymbolPlacement(new Position(0, 0), Symbol.H2);
        
        assertEquals(placement1, placement2);
        assertNotEquals(placement1, placement3);
        assertNotEquals(placement1, placement4);
        assertEquals(placement1, placement1);
        assertNotEquals(placement1, null);
        assertNotEquals(placement1, "not a placement");
    }
    
    @Test
    void testHashCode() {
        SymbolPlacement placement1 = new SymbolPlacement(new Position(0, 0), Symbol.H1);
        SymbolPlacement placement2 = new SymbolPlacement(new Position(0, 0), Symbol.H1);
        
        assertEquals(placement1.hashCode(), placement2.hashCode());
    }
    
    @Test
    void testDifferentSymbols() {
        SymbolPlacement placement1 = new SymbolPlacement(new Position(0, 0), Symbol.H1);
        SymbolPlacement placement2 = new SymbolPlacement(new Position(0, 0), Symbol.L5);
        SymbolPlacement placement3 = new SymbolPlacement(new Position(0, 0), Symbol.WR);
        
        assertNotEquals(placement1, placement2);
        assertNotEquals(placement1, placement3);
        assertNotEquals(placement2, placement3);
    }
}

