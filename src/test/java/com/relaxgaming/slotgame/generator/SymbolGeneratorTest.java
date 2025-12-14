package com.relaxgaming.slotgame.generator;

import com.relaxgaming.slotgame.config.ConfigurationFactory;
import com.relaxgaming.slotgame.config.SymbolWeightConfig;
import com.relaxgaming.slotgame.model.Symbol;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for SymbolGenerator class.
 */
class SymbolGeneratorTest {
    
    private SymbolWeightConfig weightConfig;
    
    @BeforeEach
    void setUp() {
        weightConfig = ConfigurationFactory.createSymbolWeightConfig();
    }
    
    @Test
    void testGenerateSymbol_ReturnsNonNull() {
        SymbolGenerator generator = new SymbolGenerator(weightConfig, 12345L);
        Symbol symbol = generator.generateSymbol(false);
        
        assertNotNull(symbol);
    }
    
    @Test
    void testGenerateSymbol_NeverReturnsBlocker() {
        SymbolGenerator generator = new SymbolGenerator(weightConfig, 12345L);
        
        // Generate many symbols
        for (int i = 0; i < 1000; i++) {
            Symbol symbol = generator.generateSymbol(false);
            assertNotEquals(Symbol.BLOCKER, symbol);
        }
    }
    
    @Test
    void testGenerateSymbol_NeverReturnsEmpty() {
        SymbolGenerator generator = new SymbolGenerator(weightConfig, 12345L);
        
        // Generate many symbols
        for (int i = 0; i < 1000; i++) {
            Symbol symbol = generator.generateSymbol(false);
            assertNotEquals(Symbol.EMPTY, symbol);
        }
    }
    
    @Test
    void testGenerateSymbol_AllPayingSymbolsCanBeGenerated() {
        SymbolGenerator generator = new SymbolGenerator(weightConfig, 12345L);
        
        Set<Symbol> generatedSymbols = new HashSet<>();
        
        // Generate many symbols
        for (int i = 0; i < 10000; i++) {
            Symbol symbol = generator.generateSymbol(false);
            generatedSymbols.add(symbol);
        }
        
        // Should have generated all paying symbols and WR
        assertTrue(generatedSymbols.contains(Symbol.H1));
        assertTrue(generatedSymbols.contains(Symbol.H2));
        assertTrue(generatedSymbols.contains(Symbol.H3));
        assertTrue(generatedSymbols.contains(Symbol.H4));
        assertTrue(generatedSymbols.contains(Symbol.L5));
        assertTrue(generatedSymbols.contains(Symbol.L6));
        assertTrue(generatedSymbols.contains(Symbol.L7));
        assertTrue(generatedSymbols.contains(Symbol.L8));
        assertTrue(generatedSymbols.contains(Symbol.WR));
        
        // Should not have generated BLOCKER or EMPTY
        assertFalse(generatedSymbols.contains(Symbol.BLOCKER));
        assertFalse(generatedSymbols.contains(Symbol.EMPTY));
    }
    
    @Test
    void testGenerateSymbol_Deterministic() {
        long seed = 98765L;
        
        SymbolGenerator gen1 = new SymbolGenerator(weightConfig, seed);
        SymbolGenerator gen2 = new SymbolGenerator(weightConfig, seed);
        
        // Same seed should produce same sequence
        for (int i = 0; i < 100; i++) {
            Symbol symbol1 = gen1.generateSymbol(false);
            Symbol symbol2 = gen2.generateSymbol(false);
            assertEquals(symbol1, symbol2, "Symbol mismatch at position " + i);
        }
    }
    
    @Test
    void testGenerateSymbol_DifferentSeedsDifferentResults() {
        SymbolGenerator gen1 = new SymbolGenerator(weightConfig, 111L);
        SymbolGenerator gen2 = new SymbolGenerator(weightConfig, 222L);
        
        Symbol symbol1 = gen1.generateSymbol(false);
        Symbol symbol2 = gen2.generateSymbol(false);
        
        // Likely different (not guaranteed but very probable)
        // Generate a few more to be sure
        boolean foundDifference = !symbol1.equals(symbol2);
        
        for (int i = 0; i < 10 && !foundDifference; i++) {
            symbol1 = gen1.generateSymbol(false);
            symbol2 = gen2.generateSymbol(false);
            if (!symbol1.equals(symbol2)) {
                foundDifference = true;
            }
        }
        
        assertTrue(foundDifference, "Different seeds should produce different sequences");
    }
    
    @Test
    void testGenerateSymbol_InitialVsAvalanche() {
        SymbolGenerator generator = new SymbolGenerator(weightConfig, 12345L);
        
        // Both should work (weights are the same in current config)
        Symbol initialSymbol = generator.generateSymbol(false);
        Symbol avalancheSymbol = generator.generateSymbol(true);
        
        assertNotNull(initialSymbol);
        assertNotNull(avalancheSymbol);
    }
    
    @Test
    void testWeightedDistribution_ApproximatelyEqual() {
        SymbolGenerator generator = new SymbolGenerator(weightConfig, 99999L);
        
        Map<Symbol, Integer> counts = new EnumMap<>(Symbol.class);
        int totalSymbols = 9000; // 9 symbols * 100 weight * 10 iterations
        
        // Generate many symbols
        for (int i = 0; i < totalSymbols; i++) {
            Symbol symbol = generator.generateSymbol(false);
            counts.put(symbol, counts.getOrDefault(symbol, 0) + 1);
        }
        
        // Each symbol should appear approximately 1000 times (9000 / 9)
        // Allow 20% variance due to randomness
        int expectedCount = totalSymbols / 9;
        int tolerance = (int) (expectedCount * 0.20); // 20% tolerance
        
        for (Symbol symbol : Arrays.asList(Symbol.H1, Symbol.H2, Symbol.H3, Symbol.H4,
                                            Symbol.L5, Symbol.L6, Symbol.L7, Symbol.L8, Symbol.WR)) {
            int count = counts.getOrDefault(symbol, 0);
            assertTrue(count >= expectedCount - tolerance && count <= expectedCount + tolerance,
                "Symbol " + symbol + " count " + count + " outside expected range " +
                (expectedCount - tolerance) + " to " + (expectedCount + tolerance));
        }
    }
}

