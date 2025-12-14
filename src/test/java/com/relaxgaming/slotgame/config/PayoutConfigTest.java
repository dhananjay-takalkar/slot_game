package com.relaxgaming.slotgame.config;

import com.relaxgaming.slotgame.model.Symbol;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for PayoutConfig class.
 */
class PayoutConfigTest {
    
    private PayoutConfig payoutConfig;
    
    @BeforeEach
    void setUp() {
        payoutConfig = ConfigurationFactory.createPayoutConfig();
    }
    
    // Test H1 payouts
    @Test
    void testH1_Range5_8() {
        assertEquals(5.0, payoutConfig.getMultiplier(Symbol.H1, 5), 0.001);
        assertEquals(5.0, payoutConfig.getMultiplier(Symbol.H1, 6), 0.001);
        assertEquals(5.0, payoutConfig.getMultiplier(Symbol.H1, 7), 0.001);
        assertEquals(5.0, payoutConfig.getMultiplier(Symbol.H1, 8), 0.001);
    }
    
    @Test
    void testH1_Range9_12() {
        assertEquals(6.0, payoutConfig.getMultiplier(Symbol.H1, 9), 0.001);
        assertEquals(6.0, payoutConfig.getMultiplier(Symbol.H1, 12), 0.001);
    }
    
    @Test
    void testH1_Range13_16() {
        assertEquals(7.0, payoutConfig.getMultiplier(Symbol.H1, 13), 0.001);
        assertEquals(7.0, payoutConfig.getMultiplier(Symbol.H1, 16), 0.001);
    }
    
    @Test
    void testH1_Range17_20() {
        assertEquals(8.0, payoutConfig.getMultiplier(Symbol.H1, 17), 0.001);
        assertEquals(8.0, payoutConfig.getMultiplier(Symbol.H1, 20), 0.001);
    }
    
    @Test
    void testH1_Range21Plus() {
        assertEquals(10.0, payoutConfig.getMultiplier(Symbol.H1, 21), 0.001);
        assertEquals(10.0, payoutConfig.getMultiplier(Symbol.H1, 50), 0.001);
    }
    
    // Test H2 payouts
    @Test
    void testH2_AllRanges() {
        assertEquals(4.0, payoutConfig.getMultiplier(Symbol.H2, 7), 0.001);
        assertEquals(5.0, payoutConfig.getMultiplier(Symbol.H2, 10), 0.001);
        assertEquals(6.0, payoutConfig.getMultiplier(Symbol.H2, 15), 0.001);
        assertEquals(7.0, payoutConfig.getMultiplier(Symbol.H2, 19), 0.001);
        assertEquals(9.0, payoutConfig.getMultiplier(Symbol.H2, 25), 0.001);
    }
    
    // Test H3 payouts
    @Test
    void testH3_AllRanges() {
        assertEquals(4.0, payoutConfig.getMultiplier(Symbol.H3, 5), 0.001);
        assertEquals(5.0, payoutConfig.getMultiplier(Symbol.H3, 9), 0.001);
        assertEquals(6.0, payoutConfig.getMultiplier(Symbol.H3, 13), 0.001);
        assertEquals(7.0, payoutConfig.getMultiplier(Symbol.H3, 17), 0.001);
        assertEquals(9.0, payoutConfig.getMultiplier(Symbol.H3, 21), 0.001);
    }
    
    // Test H4 payouts
    @Test
    void testH4_AllRanges() {
        assertEquals(3.0, payoutConfig.getMultiplier(Symbol.H4, 8), 0.001);
        assertEquals(4.0, payoutConfig.getMultiplier(Symbol.H4, 12), 0.001);
        assertEquals(5.0, payoutConfig.getMultiplier(Symbol.H4, 16), 0.001);
        assertEquals(6.0, payoutConfig.getMultiplier(Symbol.H4, 20), 0.001);
        assertEquals(7.0, payoutConfig.getMultiplier(Symbol.H4, 30), 0.001);
    }
    
    // Test L5 payouts
    @Test
    void testL5_AllRanges() {
        assertEquals(1.0, payoutConfig.getMultiplier(Symbol.L5, 5), 0.001);
        assertEquals(2.0, payoutConfig.getMultiplier(Symbol.L5, 9), 0.001);
        assertEquals(3.0, payoutConfig.getMultiplier(Symbol.L5, 13), 0.001);
        assertEquals(4.0, payoutConfig.getMultiplier(Symbol.L5, 17), 0.001);
        assertEquals(5.0, payoutConfig.getMultiplier(Symbol.L5, 21), 0.001);
    }
    
    // Test L6 payouts
    @Test
    void testL6_AllRanges() {
        assertEquals(1.0, payoutConfig.getMultiplier(Symbol.L6, 6), 0.001);
        assertEquals(2.0, payoutConfig.getMultiplier(Symbol.L6, 10), 0.001);
        assertEquals(3.0, payoutConfig.getMultiplier(Symbol.L6, 14), 0.001);
        assertEquals(4.0, payoutConfig.getMultiplier(Symbol.L6, 18), 0.001);
        assertEquals(5.0, payoutConfig.getMultiplier(Symbol.L6, 22), 0.001);
    }
    
    // Test L7 payouts
    @Test
    void testL7_AllRanges() {
        assertEquals(1.0, payoutConfig.getMultiplier(Symbol.L7, 7), 0.001);
        assertEquals(2.0, payoutConfig.getMultiplier(Symbol.L7, 11), 0.001);
        assertEquals(3.0, payoutConfig.getMultiplier(Symbol.L7, 15), 0.001);
        assertEquals(4.0, payoutConfig.getMultiplier(Symbol.L7, 19), 0.001);
        assertEquals(5.0, payoutConfig.getMultiplier(Symbol.L7, 23), 0.001);
    }
    
    // Test L8 payouts
    @Test
    void testL8_AllRanges() {
        assertEquals(1.0, payoutConfig.getMultiplier(Symbol.L8, 8), 0.001);
        assertEquals(2.0, payoutConfig.getMultiplier(Symbol.L8, 12), 0.001);
        assertEquals(3.0, payoutConfig.getMultiplier(Symbol.L8, 16), 0.001);
        assertEquals(4.0, payoutConfig.getMultiplier(Symbol.L8, 20), 0.001);
        assertEquals(5.0, payoutConfig.getMultiplier(Symbol.L8, 24), 0.001);
    }
    
    @Test
    void testGetMultiplier_ThrowsExceptionForWild() {
        assertThrows(IllegalArgumentException.class, () -> {
            payoutConfig.getMultiplier(Symbol.WR, 7);
        });
    }
    
    @Test
    void testGetMultiplier_ThrowsExceptionForBlocker() {
        assertThrows(IllegalArgumentException.class, () -> {
            payoutConfig.getMultiplier(Symbol.BLOCKER, 7);
        });
    }
    
    @Test
    void testGetMultiplier_ThrowsExceptionForEmpty() {
        assertThrows(IllegalArgumentException.class, () -> {
            payoutConfig.getMultiplier(Symbol.EMPTY, 7);
        });
    }
    
    @Test
    void testGetMultiplier_ThrowsExceptionForInvalidSize() {
        assertThrows(IllegalArgumentException.class, () -> {
            payoutConfig.getMultiplier(Symbol.H1, 4);
        });
        
        assertThrows(IllegalArgumentException.class, () -> {
            payoutConfig.getMultiplier(Symbol.H1, 0);
        });
        
        assertThrows(IllegalArgumentException.class, () -> {
            payoutConfig.getMultiplier(Symbol.H1, -1);
        });
    }
    
    @Test
    void testGetRange() {
        assertEquals(ClusterSizeRange.RANGE_5_8, payoutConfig.getRange(5));
        assertEquals(ClusterSizeRange.RANGE_5_8, payoutConfig.getRange(8));
        assertEquals(ClusterSizeRange.RANGE_9_12, payoutConfig.getRange(9));
        assertEquals(ClusterSizeRange.RANGE_9_12, payoutConfig.getRange(12));
        assertEquals(ClusterSizeRange.RANGE_13_16, payoutConfig.getRange(13));
        assertEquals(ClusterSizeRange.RANGE_13_16, payoutConfig.getRange(16));
        assertEquals(ClusterSizeRange.RANGE_17_20, payoutConfig.getRange(17));
        assertEquals(ClusterSizeRange.RANGE_17_20, payoutConfig.getRange(20));
        assertEquals(ClusterSizeRange.RANGE_21_PLUS, payoutConfig.getRange(21));
        assertEquals(ClusterSizeRange.RANGE_21_PLUS, payoutConfig.getRange(50));
    }
    
    @Test
    void testGetPayoutTable_IsUnmodifiable() {
        var table = payoutConfig.getPayoutTable();
        
        assertThrows(UnsupportedOperationException.class, () -> {
            table.put(Symbol.H1, null);
        });
    }
    
    @Test
    void testBoundaryValues() {
        // Test exact boundary values between ranges
        assertEquals(5.0, payoutConfig.getMultiplier(Symbol.H1, 8), 0.001);
        assertEquals(6.0, payoutConfig.getMultiplier(Symbol.H1, 9), 0.001);
        
        assertEquals(6.0, payoutConfig.getMultiplier(Symbol.H1, 12), 0.001);
        assertEquals(7.0, payoutConfig.getMultiplier(Symbol.H1, 13), 0.001);
        
        assertEquals(7.0, payoutConfig.getMultiplier(Symbol.H1, 16), 0.001);
        assertEquals(8.0, payoutConfig.getMultiplier(Symbol.H1, 17), 0.001);
        
        assertEquals(8.0, payoutConfig.getMultiplier(Symbol.H1, 20), 0.001);
        assertEquals(10.0, payoutConfig.getMultiplier(Symbol.H1, 21), 0.001);
    }
}

