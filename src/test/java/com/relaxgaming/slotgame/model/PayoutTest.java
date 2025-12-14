package com.relaxgaming.slotgame.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Payout class.
 */
class PayoutTest {
    
    @Test
    void testConstructor() {
        Payout payout = new Payout(Symbol.H1, 7, 5.0, 5.0);
        
        assertEquals(Symbol.H1, payout.getSymbol());
        assertEquals(7, payout.getClusterSize());
        assertEquals(5.0, payout.getMultiplier(), 0.001);
        assertEquals(5.0, payout.getAmount(), 0.001);
    }
    
    @Test
    void testGetters() {
        Payout payout = new Payout(Symbol.L5, 10, 2.0, 2.0);
        
        assertEquals(Symbol.L5, payout.getSymbol());
        assertEquals(10, payout.getClusterSize());
        assertEquals(2.0, payout.getMultiplier(), 0.001);
        assertEquals(2.0, payout.getAmount(), 0.001);
    }
    
    @Test
    void testPayout_HighPayingSymbol() {
        // H1 with cluster size 7 (range 5-8), multiplier 5, bet 10
        // Payout = (5 / 10) * 10 = 5.0
        Payout payout = new Payout(Symbol.H1, 7, 5.0, 5.0);
        
        assertEquals(Symbol.H1, payout.getSymbol());
        assertEquals(7, payout.getClusterSize());
        assertEquals(5.0, payout.getMultiplier(), 0.001);
        assertEquals(5.0, payout.getAmount(), 0.001);
    }
    
    @Test
    void testPayout_LowPayingSymbol() {
        // L5 with cluster size 10 (range 9-12), multiplier 2, bet 10
        // Payout = (2 / 10) * 10 = 2.0
        Payout payout = new Payout(Symbol.L5, 10, 2.0, 2.0);
        
        assertEquals(Symbol.L5, payout.getSymbol());
        assertEquals(10, payout.getClusterSize());
        assertEquals(2.0, payout.getMultiplier(), 0.001);
        assertEquals(2.0, payout.getAmount(), 0.001);
    }
    
    @Test
    void testPayout_DifferentBetAmount() {
        // H1 with cluster size 7, multiplier 5, bet 20
        // Payout = (5 / 10) * 20 = 10.0
        Payout payout = new Payout(Symbol.H1, 7, 5.0, 10.0);
        
        assertEquals(Symbol.H1, payout.getSymbol());
        assertEquals(7, payout.getClusterSize());
        assertEquals(5.0, payout.getMultiplier(), 0.001);
        assertEquals(10.0, payout.getAmount(), 0.001);
    }
    
    @Test
    void testPayout_LargeCluster() {
        // H1 with cluster size 25 (range 21+), multiplier 10, bet 10
        // Payout = (10 / 10) * 10 = 10.0
        Payout payout = new Payout(Symbol.H1, 25, 10.0, 10.0);
        
        assertEquals(Symbol.H1, payout.getSymbol());
        assertEquals(25, payout.getClusterSize());
        assertEquals(10.0, payout.getMultiplier(), 0.001);
        assertEquals(10.0, payout.getAmount(), 0.001);
    }
    
    @Test
    void testPayout_MinimumCluster() {
        // L8 with cluster size 5 (range 5-8), multiplier 1, bet 10
        // Payout = (1 / 10) * 10 = 1.0
        Payout payout = new Payout(Symbol.L8, 5, 1.0, 1.0);
        
        assertEquals(Symbol.L8, payout.getSymbol());
        assertEquals(5, payout.getClusterSize());
        assertEquals(1.0, payout.getMultiplier(), 0.001);
        assertEquals(1.0, payout.getAmount(), 0.001);
    }
    
    @Test
    void testPayout_FractionalAmount() {
        // Test with fractional payout amount
        Payout payout = new Payout(Symbol.H2, 12, 5.0, 7.5);
        
        assertEquals(Symbol.H2, payout.getSymbol());
        assertEquals(12, payout.getClusterSize());
        assertEquals(5.0, payout.getMultiplier(), 0.001);
        assertEquals(7.5, payout.getAmount(), 0.001);
    }
    
    @Test
    void testToString_ContainsPayoutInfo() {
        Payout payout = new Payout(Symbol.H1, 7, 5.0, 5.0);
        String str = payout.toString();
        
        assertNotNull(str);
        assertTrue(str.contains("H1"));
        assertTrue(str.contains("7"));
        assertTrue(str.contains("5.0") || str.contains("5"));
    }
    
    @Test
    void testToString_AllValues() {
        Payout payout = new Payout(Symbol.L5, 10, 2.0, 2.0);
        String str = payout.toString();
        
        assertTrue(str.contains("L5"));
        assertTrue(str.contains("10"));
        assertTrue(str.contains("2.0") || str.contains("2"));
    }
    
    @Test
    void testImmutability_AllFieldsAccessible() {
        // Test that all fields are accessible through getters
        Payout payout = new Payout(Symbol.H3, 15, 6.0, 6.0);
        
        // Should be able to read all values
        assertNotNull(payout.getSymbol());
        assertTrue(payout.getClusterSize() > 0);
        assertTrue(payout.getMultiplier() > 0);
        assertTrue(payout.getAmount() > 0);
    }
    
    @Test
    void testMultiplePayouts_Independence() {
        // Create multiple payouts and verify they're independent
        Payout payout1 = new Payout(Symbol.H1, 7, 5.0, 5.0);
        Payout payout2 = new Payout(Symbol.L5, 10, 2.0, 2.0);
        
        assertEquals(Symbol.H1, payout1.getSymbol());
        assertEquals(Symbol.L5, payout2.getSymbol());
        
        assertEquals(7, payout1.getClusterSize());
        assertEquals(10, payout2.getClusterSize());
        
        assertEquals(5.0, payout1.getMultiplier(), 0.001);
        assertEquals(2.0, payout2.getMultiplier(), 0.001);
    }
}

