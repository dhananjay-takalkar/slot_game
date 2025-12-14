package com.relaxgaming.slotgame.config;

import com.relaxgaming.slotgame.model.Symbol;
import org.junit.jupiter.api.Test;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for ConfigurationFactory class.
 */
class ConfigurationFactoryTest {
    
    @Test
    void testCreatePayoutConfig_ReturnsNonNull() {
        PayoutConfig config = ConfigurationFactory.createPayoutConfig();
        assertNotNull(config);
    }
    
    @Test
    void testCreatePayoutConfig_HasAllPayingSymbols() {
        PayoutConfig config = ConfigurationFactory.createPayoutConfig();
        
        // Verify all paying symbols have payouts
        assertDoesNotThrow(() -> config.getMultiplier(Symbol.H1, 7));
        assertDoesNotThrow(() -> config.getMultiplier(Symbol.H2, 7));
        assertDoesNotThrow(() -> config.getMultiplier(Symbol.H3, 7));
        assertDoesNotThrow(() -> config.getMultiplier(Symbol.H4, 7));
        assertDoesNotThrow(() -> config.getMultiplier(Symbol.L5, 7));
        assertDoesNotThrow(() -> config.getMultiplier(Symbol.L6, 7));
        assertDoesNotThrow(() -> config.getMultiplier(Symbol.L7, 7));
        assertDoesNotThrow(() -> config.getMultiplier(Symbol.L8, 7));
    }
    
    @Test
    void testCreatePayoutConfig_ThrowsForNonPayingSymbols() {
        PayoutConfig config = ConfigurationFactory.createPayoutConfig();
        
        assertThrows(IllegalArgumentException.class, () -> {
            config.getMultiplier(Symbol.WR, 7);
        });
        
        assertThrows(IllegalArgumentException.class, () -> {
            config.getMultiplier(Symbol.BLOCKER, 7);
        });
        
        assertThrows(IllegalArgumentException.class, () -> {
            config.getMultiplier(Symbol.EMPTY, 7);
        });
    }
    
    @Test
    void testCreatePayoutConfig_AllRangesCovered() {
        PayoutConfig config = ConfigurationFactory.createPayoutConfig();
        
        // Test that all ranges work for at least one symbol
        assertDoesNotThrow(() -> config.getMultiplier(Symbol.H1, 5));  // 5-8
        assertDoesNotThrow(() -> config.getMultiplier(Symbol.H1, 9));  // 9-12
        assertDoesNotThrow(() -> config.getMultiplier(Symbol.H1, 13)); // 13-16
        assertDoesNotThrow(() -> config.getMultiplier(Symbol.H1, 17)); // 17-20
        assertDoesNotThrow(() -> config.getMultiplier(Symbol.H1, 21)); // 21+
    }
    
    @Test
    void testCreatePayoutConfig_IsImmutable() {
        PayoutConfig config = ConfigurationFactory.createPayoutConfig();
        
        // Attempting to modify the returned table should fail
        assertThrows(UnsupportedOperationException.class, () -> {
            config.getPayoutTable().put(Symbol.H1, null);
        });
    }
    
    @Test
    void testCreateSymbolWeightConfig_ReturnsNonNull() {
        SymbolWeightConfig config = ConfigurationFactory.createSymbolWeightConfig();
        assertNotNull(config);
    }
    
    @Test
    void testCreateSymbolWeightConfig_Has9Symbols() {
        SymbolWeightConfig config = ConfigurationFactory.createSymbolWeightConfig();
        Map<Symbol, Integer> weights = config.getInitialWeights();
        
        assertEquals(9, weights.size());
    }
    
    @Test
    void testCreateSymbolWeightConfig_NoBlocker() {
        SymbolWeightConfig config = ConfigurationFactory.createSymbolWeightConfig();
        Map<Symbol, Integer> weights = config.getInitialWeights();
        
        assertFalse(weights.containsKey(Symbol.BLOCKER));
    }
    
    @Test
    void testCreateSymbolWeightConfig_NoEmpty() {
        SymbolWeightConfig config = ConfigurationFactory.createSymbolWeightConfig();
        Map<Symbol, Integer> weights = config.getInitialWeights();
        
        assertFalse(weights.containsKey(Symbol.EMPTY));
    }
    
    @Test
    void testCreateSymbolWeightConfig_TotalWeight900() {
        SymbolWeightConfig config = ConfigurationFactory.createSymbolWeightConfig();
        Map<Symbol, Integer> weights = config.getInitialWeights();
        int totalWeight = config.getTotalWeight(weights);
        
        assertEquals(900, totalWeight);
    }
    
    @Test
    void testCreateSymbolWeightConfig_IsImmutable() {
        SymbolWeightConfig config = ConfigurationFactory.createSymbolWeightConfig();
        
        // Attempting to modify the returned weights should fail
        assertThrows(UnsupportedOperationException.class, () -> {
            config.getInitialWeights().put(Symbol.H1, 200);
        });
        
        assertThrows(UnsupportedOperationException.class, () -> {
            config.getAvalancheWeights().put(Symbol.H1, 200);
        });
    }
    
    @Test
    void testCannotInstantiate() {
        // Verify that attempting to instantiate throws exception
        try {
            var constructor = ConfigurationFactory.class.getDeclaredConstructor();
            constructor.setAccessible(true);
            constructor.newInstance();
            fail("Expected an exception to be thrown");
        } catch (Exception e) {
            // Reflection wraps the exception in InvocationTargetException
            assertTrue(e.getCause() instanceof UnsupportedOperationException);
        }
    }
    
    @Test
    void testMultipleCallsReturnIndependentConfigs() {
        PayoutConfig config1 = ConfigurationFactory.createPayoutConfig();
        PayoutConfig config2 = ConfigurationFactory.createPayoutConfig();
        
        // Should be different instances
        assertNotSame(config1, config2);
        
        // But have same values
        assertEquals(config1.getMultiplier(Symbol.H1, 7), 
                     config2.getMultiplier(Symbol.H1, 7), 0.001);
    }
    
    @Test
    void testPayoutConfigValues_MatchSpecification() {
        PayoutConfig config = ConfigurationFactory.createPayoutConfig();
        
        // Spot check some values from the specification
        assertEquals(5.0, config.getMultiplier(Symbol.H1, 7), 0.001);
        assertEquals(10.0, config.getMultiplier(Symbol.H1, 21), 0.001);
        assertEquals(1.0, config.getMultiplier(Symbol.L5, 5), 0.001);
        assertEquals(5.0, config.getMultiplier(Symbol.L8, 25), 0.001);
    }
}

