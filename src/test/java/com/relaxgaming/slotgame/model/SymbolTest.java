package com.relaxgaming.slotgame.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Symbol enum.
 */
class SymbolTest {
    
    @Test
    void testIsPayingSymbol_HighPayingSymbols() {
        assertTrue(Symbol.H1.isPayingSymbol());
        assertTrue(Symbol.H2.isPayingSymbol());
        assertTrue(Symbol.H3.isPayingSymbol());
        assertTrue(Symbol.H4.isPayingSymbol());
    }
    
    @Test
    void testIsPayingSymbol_LowPayingSymbols() {
        assertTrue(Symbol.L5.isPayingSymbol());
        assertTrue(Symbol.L6.isPayingSymbol());
        assertTrue(Symbol.L7.isPayingSymbol());
        assertTrue(Symbol.L8.isPayingSymbol());
    }
    
    @Test
    void testIsPayingSymbol_SpecialSymbols() {
        assertFalse(Symbol.WR.isPayingSymbol());
        assertFalse(Symbol.BLOCKER.isPayingSymbol());
        assertFalse(Symbol.EMPTY.isPayingSymbol());
    }
    
    @Test
    void testIsWild() {
        assertTrue(Symbol.WR.isWild());
        
        // All others should not be wild
        assertFalse(Symbol.H1.isWild());
        assertFalse(Symbol.H2.isWild());
        assertFalse(Symbol.H3.isWild());
        assertFalse(Symbol.H4.isWild());
        assertFalse(Symbol.L5.isWild());
        assertFalse(Symbol.L6.isWild());
        assertFalse(Symbol.L7.isWild());
        assertFalse(Symbol.L8.isWild());
        assertFalse(Symbol.BLOCKER.isWild());
        assertFalse(Symbol.EMPTY.isWild());
    }
    
    @Test
    void testIsBlocker() {
        assertTrue(Symbol.BLOCKER.isBlocker());
        
        // All others should not be blocker
        assertFalse(Symbol.H1.isBlocker());
        assertFalse(Symbol.H2.isBlocker());
        assertFalse(Symbol.H3.isBlocker());
        assertFalse(Symbol.H4.isBlocker());
        assertFalse(Symbol.L5.isBlocker());
        assertFalse(Symbol.L6.isBlocker());
        assertFalse(Symbol.L7.isBlocker());
        assertFalse(Symbol.L8.isBlocker());
        assertFalse(Symbol.WR.isBlocker());
        assertFalse(Symbol.EMPTY.isBlocker());
    }
    
    @Test
    void testIsEmpty() {
        assertTrue(Symbol.EMPTY.isEmpty());
        
        // All others should not be empty
        assertFalse(Symbol.H1.isEmpty());
        assertFalse(Symbol.H2.isEmpty());
        assertFalse(Symbol.H3.isEmpty());
        assertFalse(Symbol.H4.isEmpty());
        assertFalse(Symbol.L5.isEmpty());
        assertFalse(Symbol.L6.isEmpty());
        assertFalse(Symbol.L7.isEmpty());
        assertFalse(Symbol.L8.isEmpty());
        assertFalse(Symbol.WR.isEmpty());
        assertFalse(Symbol.BLOCKER.isEmpty());
    }
    
    @Test
    void testIsSpecial() {
        assertTrue(Symbol.WR.isSpecial());
        assertTrue(Symbol.BLOCKER.isSpecial());
        
        // Paying symbols and EMPTY should not be special
        assertFalse(Symbol.H1.isSpecial());
        assertFalse(Symbol.H2.isSpecial());
        assertFalse(Symbol.H3.isSpecial());
        assertFalse(Symbol.H4.isSpecial());
        assertFalse(Symbol.L5.isSpecial());
        assertFalse(Symbol.L6.isSpecial());
        assertFalse(Symbol.L7.isSpecial());
        assertFalse(Symbol.L8.isSpecial());
        assertFalse(Symbol.EMPTY.isSpecial());
    }
    
    @Test
    void testAllSymbolsExist() {
        // Ensure all expected symbols exist
        Symbol[] symbols = Symbol.values();
        assertEquals(11, symbols.length, "Should have 11 symbol types");
    }
}

