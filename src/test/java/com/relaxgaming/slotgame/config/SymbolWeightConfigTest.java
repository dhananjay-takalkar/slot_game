package com.relaxgaming.slotgame.config;

import com.relaxgaming.slotgame.model.Symbol;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for SymbolWeightConfig class.
 */
class SymbolWeightConfigTest {
    
    private SymbolWeightConfig weightConfig;
    
    @BeforeEach
    void setUp() {
        weightConfig = ConfigurationFactory.createSymbolWeightConfig();
    }
    
    @Test
    void testInitialWeights_ContainsAllPayingSymbols() {
        Map<Symbol, Integer> weights = weightConfig.getInitialWeights();
        
        // High paying symbols
        assertTrue(weights.containsKey(Symbol.H1));
        assertTrue(weights.containsKey(Symbol.H2));
        assertTrue(weights.containsKey(Symbol.H3));
        assertTrue(weights.containsKey(Symbol.H4));
        
        // Low paying symbols
        assertTrue(weights.containsKey(Symbol.L5));
        assertTrue(weights.containsKey(Symbol.L6));
        assertTrue(weights.containsKey(Symbol.L7));
        assertTrue(weights.containsKey(Symbol.L8));
        
        // Wild symbol
        assertTrue(weights.containsKey(Symbol.WR));
    }
    
    @Test
    void testInitialWeights_AllWeightsAre100() {
        Map<Symbol, Integer> weights = weightConfig.getInitialWeights();
        
        assertEquals(100, weights.get(Symbol.H1));
        assertEquals(100, weights.get(Symbol.H2));
        assertEquals(100, weights.get(Symbol.H3));
        assertEquals(100, weights.get(Symbol.H4));
        assertEquals(100, weights.get(Symbol.L5));
        assertEquals(100, weights.get(Symbol.L6));
        assertEquals(100, weights.get(Symbol.L7));
        assertEquals(100, weights.get(Symbol.L8));
        assertEquals(100, weights.get(Symbol.WR));
    }
    
    @Test
    void testInitialWeights_NoBlocker() {
        Map<Symbol, Integer> weights = weightConfig.getInitialWeights();
        
        assertFalse(weights.containsKey(Symbol.BLOCKER));
    }
    
    @Test
    void testInitialWeights_NoEmpty() {
        Map<Symbol, Integer> weights = weightConfig.getInitialWeights();
        
        assertFalse(weights.containsKey(Symbol.EMPTY));
    }
    
    @Test
    void testInitialWeights_CountIs9() {
        Map<Symbol, Integer> weights = weightConfig.getInitialWeights();
        
        // Should have exactly 9 symbols: H1-H4 (4), L5-L8 (4), WR (1)
        assertEquals(9, weights.size());
    }
    
    @Test
    void testAvalancheWeights_MatchInitialWeights() {
        Map<Symbol, Integer> initialWeights = weightConfig.getInitialWeights();
        Map<Symbol, Integer> avalancheWeights = weightConfig.getAvalancheWeights();
        
        // Should be the same
        assertEquals(initialWeights.size(), avalancheWeights.size());
        
        for (Symbol symbol : initialWeights.keySet()) {
            assertEquals(initialWeights.get(symbol), avalancheWeights.get(symbol));
        }
    }
    
    @Test
    void testGetTotalWeight_InitialWeights() {
        Map<Symbol, Integer> weights = weightConfig.getInitialWeights();
        int totalWeight = weightConfig.getTotalWeight(weights);
        
        // 9 symbols * 100 weight each = 900
        assertEquals(900, totalWeight);
    }
    
    @Test
    void testGetTotalWeight_AvalancheWeights() {
        Map<Symbol, Integer> weights = weightConfig.getAvalancheWeights();
        int totalWeight = weightConfig.getTotalWeight(weights);
        
        // Should also be 900
        assertEquals(900, totalWeight);
    }
    
    @Test
    void testGetWeightedSymbolList_InitialWeights() {
        Map<Symbol, Integer> weights = weightConfig.getInitialWeights();
        List<Symbol> symbolList = weightConfig.getWeightedSymbolList(weights);
        
        // Should have 900 total symbols (9 symbols * 100 each)
        assertEquals(900, symbolList.size());
        
        // Count each symbol
        int h1Count = (int) symbolList.stream().filter(s -> s == Symbol.H1).count();
        int h2Count = (int) symbolList.stream().filter(s -> s == Symbol.H2).count();
        int wrCount = (int) symbolList.stream().filter(s -> s == Symbol.WR).count();
        
        // Each should appear 100 times
        assertEquals(100, h1Count);
        assertEquals(100, h2Count);
        assertEquals(100, wrCount);
    }
    
    @Test
    void testGetWeightedSymbolList_NoBlocker() {
        Map<Symbol, Integer> weights = weightConfig.getInitialWeights();
        List<Symbol> symbolList = weightConfig.getWeightedSymbolList(weights);
        
        assertFalse(symbolList.contains(Symbol.BLOCKER));
    }
    
    @Test
    void testGetWeightedSymbolList_NoEmpty() {
        Map<Symbol, Integer> weights = weightConfig.getInitialWeights();
        List<Symbol> symbolList = weightConfig.getWeightedSymbolList(weights);
        
        assertFalse(symbolList.contains(Symbol.EMPTY));
    }
    
    @Test
    void testGetInitialWeights_IsUnmodifiable() {
        Map<Symbol, Integer> weights = weightConfig.getInitialWeights();
        
        assertThrows(UnsupportedOperationException.class, () -> {
            weights.put(Symbol.H1, 200);
        });
    }
    
    @Test
    void testGetAvalancheWeights_IsUnmodifiable() {
        Map<Symbol, Integer> weights = weightConfig.getAvalancheWeights();
        
        assertThrows(UnsupportedOperationException.class, () -> {
            weights.put(Symbol.H1, 200);
        });
    }
    
    @Test
    void testWeightedSymbolList_AllSymbolsPresent() {
        Map<Symbol, Integer> weights = weightConfig.getInitialWeights();
        List<Symbol> symbolList = weightConfig.getWeightedSymbolList(weights);
        
        // Verify all paying symbols are present
        assertTrue(symbolList.contains(Symbol.H1));
        assertTrue(symbolList.contains(Symbol.H2));
        assertTrue(symbolList.contains(Symbol.H3));
        assertTrue(symbolList.contains(Symbol.H4));
        assertTrue(symbolList.contains(Symbol.L5));
        assertTrue(symbolList.contains(Symbol.L6));
        assertTrue(symbolList.contains(Symbol.L7));
        assertTrue(symbolList.contains(Symbol.L8));
        assertTrue(symbolList.contains(Symbol.WR));
    }
}

