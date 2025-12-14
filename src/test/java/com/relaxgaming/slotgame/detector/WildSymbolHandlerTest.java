package com.relaxgaming.slotgame.detector;

import com.relaxgaming.slotgame.model.Symbol;
import org.junit.jupiter.api.Test;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for WildSymbolHandler utility.
 */
class WildSymbolHandlerTest {
    
    @Test
    void testCannotInstantiate() {
        assertThrows(InvocationTargetException.class, () -> {
            Constructor<WildSymbolHandler> constructor = WildSymbolHandler.class.getDeclaredConstructor();
            constructor.setAccessible(true);
            constructor.newInstance();
        }, "Attempting to instantiate WildSymbolHandler should throw InvocationTargetException");
        
        // Verify the cause is UnsupportedOperationException
        InvocationTargetException e = assertThrows(InvocationTargetException.class, () -> {
            Constructor<WildSymbolHandler> constructor = WildSymbolHandler.class.getDeclaredConstructor();
            constructor.setAccessible(true);
            constructor.newInstance();
        });
        assertTrue(e.getCause() instanceof UnsupportedOperationException);
        assertEquals("This is a utility class and cannot be instantiated", e.getCause().getMessage());
    }
    
    @Test
    void testMatchesSameSymbol() {
        // Same symbols should match
        assertTrue(WildSymbolHandler.matches(Symbol.H1, Symbol.H1));
        assertTrue(WildSymbolHandler.matches(Symbol.H2, Symbol.H2));
        assertTrue(WildSymbolHandler.matches(Symbol.L5, Symbol.L5));
        assertTrue(WildSymbolHandler.matches(Symbol.WR, Symbol.WR));
        assertTrue(WildSymbolHandler.matches(Symbol.BLOCKER, Symbol.BLOCKER));
        assertTrue(WildSymbolHandler.matches(Symbol.EMPTY, Symbol.EMPTY));
    }
    
    @Test
    void testMatchesDifferentSymbols() {
        // Different symbols should not match
        assertFalse(WildSymbolHandler.matches(Symbol.H1, Symbol.H2));
        assertFalse(WildSymbolHandler.matches(Symbol.H1, Symbol.L5));
        assertFalse(WildSymbolHandler.matches(Symbol.L5, Symbol.L6));
        assertFalse(WildSymbolHandler.matches(Symbol.BLOCKER, Symbol.H1));
    }
    
    @Test
    void testMatchesWildWithPayingSymbol() {
        // Wild should match any paying symbol
        assertTrue(WildSymbolHandler.matches(Symbol.WR, Symbol.H1));
        assertTrue(WildSymbolHandler.matches(Symbol.WR, Symbol.H2));
        assertTrue(WildSymbolHandler.matches(Symbol.WR, Symbol.H3));
        assertTrue(WildSymbolHandler.matches(Symbol.WR, Symbol.H4));
        assertTrue(WildSymbolHandler.matches(Symbol.WR, Symbol.L5));
        assertTrue(WildSymbolHandler.matches(Symbol.WR, Symbol.L6));
        assertTrue(WildSymbolHandler.matches(Symbol.WR, Symbol.L7));
        assertTrue(WildSymbolHandler.matches(Symbol.WR, Symbol.L8));
    }
    
    @Test
    void testMatchesWildWithNonPayingSymbol() {
        // Wild should match blocker and empty (since matches only checks symbol equality)
        assertTrue(WildSymbolHandler.matches(Symbol.WR, Symbol.BLOCKER));
        assertTrue(WildSymbolHandler.matches(Symbol.WR, Symbol.EMPTY));
    }
    
    @Test
    void testCanFormClusterPayingSymbols() {
        // All paying symbols should be able to form clusters
        assertTrue(WildSymbolHandler.canFormCluster(Symbol.H1));
        assertTrue(WildSymbolHandler.canFormCluster(Symbol.H2));
        assertTrue(WildSymbolHandler.canFormCluster(Symbol.H3));
        assertTrue(WildSymbolHandler.canFormCluster(Symbol.H4));
        assertTrue(WildSymbolHandler.canFormCluster(Symbol.L5));
        assertTrue(WildSymbolHandler.canFormCluster(Symbol.L6));
        assertTrue(WildSymbolHandler.canFormCluster(Symbol.L7));
        assertTrue(WildSymbolHandler.canFormCluster(Symbol.L8));
    }
    
    @Test
    void testCanFormClusterNonPayingSymbols() {
        // WR, BLOCKER, and EMPTY should not form clusters
        assertFalse(WildSymbolHandler.canFormCluster(Symbol.WR));
        assertFalse(WildSymbolHandler.canFormCluster(Symbol.BLOCKER));
        assertFalse(WildSymbolHandler.canFormCluster(Symbol.EMPTY));
    }
    
    @Test
    void testCanFormClusterAllSymbols() {
        // Verify coverage for all symbols
        int payingCount = 0;
        int nonPayingCount = 0;
        
        for (Symbol symbol : Symbol.values()) {
            if (WildSymbolHandler.canFormCluster(symbol)) {
                payingCount++;
            } else {
                nonPayingCount++;
            }
        }
        
        assertEquals(8, payingCount, "Should have 8 paying symbols");
        assertEquals(3, nonPayingCount, "Should have 3 non-paying symbols");
    }
}

