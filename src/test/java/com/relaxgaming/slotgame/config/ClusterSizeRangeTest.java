package com.relaxgaming.slotgame.config;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for ClusterSizeRange enum.
 */
class ClusterSizeRangeTest {
    
    @Test
    void testRange5_8_Contains() {
        ClusterSizeRange range = ClusterSizeRange.RANGE_5_8;
        
        assertTrue(range.contains(5));
        assertTrue(range.contains(6));
        assertTrue(range.contains(7));
        assertTrue(range.contains(8));
        
        assertFalse(range.contains(4));
        assertFalse(range.contains(9));
    }
    
    @Test
    void testRange9_12_Contains() {
        ClusterSizeRange range = ClusterSizeRange.RANGE_9_12;
        
        assertTrue(range.contains(9));
        assertTrue(range.contains(10));
        assertTrue(range.contains(11));
        assertTrue(range.contains(12));
        
        assertFalse(range.contains(8));
        assertFalse(range.contains(13));
    }
    
    @Test
    void testRange13_16_Contains() {
        ClusterSizeRange range = ClusterSizeRange.RANGE_13_16;
        
        assertTrue(range.contains(13));
        assertTrue(range.contains(14));
        assertTrue(range.contains(15));
        assertTrue(range.contains(16));
        
        assertFalse(range.contains(12));
        assertFalse(range.contains(17));
    }
    
    @Test
    void testRange17_20_Contains() {
        ClusterSizeRange range = ClusterSizeRange.RANGE_17_20;
        
        assertTrue(range.contains(17));
        assertTrue(range.contains(18));
        assertTrue(range.contains(19));
        assertTrue(range.contains(20));
        
        assertFalse(range.contains(16));
        assertFalse(range.contains(21));
    }
    
    @Test
    void testRange21Plus_Contains() {
        ClusterSizeRange range = ClusterSizeRange.RANGE_21_PLUS;
        
        assertTrue(range.contains(21));
        assertTrue(range.contains(22));
        assertTrue(range.contains(50));
        assertTrue(range.contains(100));
        assertTrue(range.contains(1000));
        
        assertFalse(range.contains(20));
    }
    
    @Test
    void testFromSize_AllRanges() {
        // Test boundaries of each range
        assertEquals(ClusterSizeRange.RANGE_5_8, ClusterSizeRange.fromSize(5));
        assertEquals(ClusterSizeRange.RANGE_5_8, ClusterSizeRange.fromSize(6));
        assertEquals(ClusterSizeRange.RANGE_5_8, ClusterSizeRange.fromSize(7));
        assertEquals(ClusterSizeRange.RANGE_5_8, ClusterSizeRange.fromSize(8));
        
        assertEquals(ClusterSizeRange.RANGE_9_12, ClusterSizeRange.fromSize(9));
        assertEquals(ClusterSizeRange.RANGE_9_12, ClusterSizeRange.fromSize(10));
        assertEquals(ClusterSizeRange.RANGE_9_12, ClusterSizeRange.fromSize(11));
        assertEquals(ClusterSizeRange.RANGE_9_12, ClusterSizeRange.fromSize(12));
        
        assertEquals(ClusterSizeRange.RANGE_13_16, ClusterSizeRange.fromSize(13));
        assertEquals(ClusterSizeRange.RANGE_13_16, ClusterSizeRange.fromSize(14));
        assertEquals(ClusterSizeRange.RANGE_13_16, ClusterSizeRange.fromSize(15));
        assertEquals(ClusterSizeRange.RANGE_13_16, ClusterSizeRange.fromSize(16));
        
        assertEquals(ClusterSizeRange.RANGE_17_20, ClusterSizeRange.fromSize(17));
        assertEquals(ClusterSizeRange.RANGE_17_20, ClusterSizeRange.fromSize(18));
        assertEquals(ClusterSizeRange.RANGE_17_20, ClusterSizeRange.fromSize(19));
        assertEquals(ClusterSizeRange.RANGE_17_20, ClusterSizeRange.fromSize(20));
        
        assertEquals(ClusterSizeRange.RANGE_21_PLUS, ClusterSizeRange.fromSize(21));
        assertEquals(ClusterSizeRange.RANGE_21_PLUS, ClusterSizeRange.fromSize(25));
        assertEquals(ClusterSizeRange.RANGE_21_PLUS, ClusterSizeRange.fromSize(50));
        assertEquals(ClusterSizeRange.RANGE_21_PLUS, ClusterSizeRange.fromSize(100));
    }
    
    @Test
    void testFromSize_ThrowsExceptionForTooSmall() {
        assertThrows(IllegalArgumentException.class, () -> {
            ClusterSizeRange.fromSize(4);
        });
        
        assertThrows(IllegalArgumentException.class, () -> {
            ClusterSizeRange.fromSize(0);
        });
        
        assertThrows(IllegalArgumentException.class, () -> {
            ClusterSizeRange.fromSize(-1);
        });
    }
    
    @Test
    void testGetMinMax() {
        assertEquals(5, ClusterSizeRange.RANGE_5_8.getMin());
        assertEquals(8, ClusterSizeRange.RANGE_5_8.getMax());
        
        assertEquals(9, ClusterSizeRange.RANGE_9_12.getMin());
        assertEquals(12, ClusterSizeRange.RANGE_9_12.getMax());
        
        assertEquals(13, ClusterSizeRange.RANGE_13_16.getMin());
        assertEquals(16, ClusterSizeRange.RANGE_13_16.getMax());
        
        assertEquals(17, ClusterSizeRange.RANGE_17_20.getMin());
        assertEquals(20, ClusterSizeRange.RANGE_17_20.getMax());
        
        assertEquals(21, ClusterSizeRange.RANGE_21_PLUS.getMin());
        assertEquals(Integer.MAX_VALUE, ClusterSizeRange.RANGE_21_PLUS.getMax());
    }
    
    @Test
    void testToString() {
        assertEquals("5-8", ClusterSizeRange.RANGE_5_8.toString());
        assertEquals("9-12", ClusterSizeRange.RANGE_9_12.toString());
        assertEquals("13-16", ClusterSizeRange.RANGE_13_16.toString());
        assertEquals("17-20", ClusterSizeRange.RANGE_17_20.toString());
        assertEquals("21+", ClusterSizeRange.RANGE_21_PLUS.toString());
    }
    
    @Test
    void testAllRangesExist() {
        ClusterSizeRange[] ranges = ClusterSizeRange.values();
        assertEquals(5, ranges.length);
    }
}

