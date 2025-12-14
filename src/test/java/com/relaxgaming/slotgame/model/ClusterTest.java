package com.relaxgaming.slotgame.model;

import org.junit.jupiter.api.Test;
import java.util.Set;
import java.util.HashSet;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Cluster class.
 */
class ClusterTest {
    
    @Test
    void testConstructor_WithPayingSymbol() {
        Set<Position> positions = new HashSet<>();
        positions.add(new Position(0, 0));
        positions.add(new Position(0, 1));
        positions.add(new Position(0, 2));
        
        Cluster cluster = new Cluster(Symbol.H1, positions);
        
        assertEquals(Symbol.H1, cluster.getSymbol());
        assertEquals(3, cluster.getSize());
    }
    
    @Test
    void testConstructor_ThrowsExceptionForWildSymbol() {
        Set<Position> positions = new HashSet<>();
        positions.add(new Position(0, 0));
        
        assertThrows(IllegalArgumentException.class, () -> {
            new Cluster(Symbol.WR, positions);
        });
    }
    
    @Test
    void testConstructor_ThrowsExceptionForBlockerSymbol() {
        Set<Position> positions = new HashSet<>();
        positions.add(new Position(0, 0));
        
        assertThrows(IllegalArgumentException.class, () -> {
            new Cluster(Symbol.BLOCKER, positions);
        });
    }
    
    @Test
    void testConstructor_ThrowsExceptionForEmptySymbol() {
        Set<Position> positions = new HashSet<>();
        positions.add(new Position(0, 0));
        
        assertThrows(IllegalArgumentException.class, () -> {
            new Cluster(Symbol.EMPTY, positions);
        });
    }
    
    @Test
    void testConstructor_AcceptsAllPayingSymbols() {
        Set<Position> positions = new HashSet<>();
        positions.add(new Position(0, 0));
        
        // High paying symbols
        assertDoesNotThrow(() -> new Cluster(Symbol.H1, positions));
        assertDoesNotThrow(() -> new Cluster(Symbol.H2, positions));
        assertDoesNotThrow(() -> new Cluster(Symbol.H3, positions));
        assertDoesNotThrow(() -> new Cluster(Symbol.H4, positions));
        
        // Low paying symbols
        assertDoesNotThrow(() -> new Cluster(Symbol.L5, positions));
        assertDoesNotThrow(() -> new Cluster(Symbol.L6, positions));
        assertDoesNotThrow(() -> new Cluster(Symbol.L7, positions));
        assertDoesNotThrow(() -> new Cluster(Symbol.L8, positions));
    }
    
    @Test
    void testGetSize() {
        Set<Position> positions = new HashSet<>();
        for (int i = 0; i < 5; i++) {
            positions.add(new Position(i, 0));
        }
        
        Cluster cluster = new Cluster(Symbol.H1, positions);
        
        assertEquals(5, cluster.getSize());
    }
    
    @Test
    void testGetSize_LargeCluster() {
        Set<Position> positions = new HashSet<>();
        for (int i = 0; i < 20; i++) {
            positions.add(new Position(i % 8, i / 8));
        }
        
        Cluster cluster = new Cluster(Symbol.L5, positions);
        
        assertEquals(20, cluster.getSize());
    }
    
    @Test
    void testContains_PositionInCluster() {
        Set<Position> positions = new HashSet<>();
        Position pos1 = new Position(1, 1);
        Position pos2 = new Position(1, 2);
        positions.add(pos1);
        positions.add(pos2);
        
        Cluster cluster = new Cluster(Symbol.H1, positions);
        
        assertTrue(cluster.contains(pos1));
        assertTrue(cluster.contains(pos2));
    }
    
    @Test
    void testContains_PositionNotInCluster() {
        Set<Position> positions = new HashSet<>();
        positions.add(new Position(1, 1));
        positions.add(new Position(1, 2));
        
        Cluster cluster = new Cluster(Symbol.H1, positions);
        
        assertFalse(cluster.contains(new Position(2, 2)));
        assertFalse(cluster.contains(new Position(0, 0)));
    }
    
    @Test
    void testGetPositions_ReturnsUnmodifiableSet() {
        Set<Position> originalPositions = new HashSet<>();
        originalPositions.add(new Position(0, 0));
        originalPositions.add(new Position(0, 1));
        
        Cluster cluster = new Cluster(Symbol.H1, originalPositions);
        Set<Position> returnedPositions = cluster.getPositions();
        
        assertEquals(2, returnedPositions.size());
        assertTrue(returnedPositions.contains(new Position(0, 0)));
        assertTrue(returnedPositions.contains(new Position(0, 1)));
        
        // Verify it's unmodifiable
        assertThrows(UnsupportedOperationException.class, () -> {
            returnedPositions.add(new Position(0, 2));
        });
    }
    
    @Test
    void testImmutability_ModifyingOriginalSetDoesNotAffectCluster() {
        Set<Position> positions = new HashSet<>();
        positions.add(new Position(0, 0));
        positions.add(new Position(0, 1));
        
        Cluster cluster = new Cluster(Symbol.H1, positions);
        
        // Modify original set
        positions.add(new Position(0, 2));
        
        // Cluster should be unchanged
        assertEquals(2, cluster.getSize());
        assertFalse(cluster.contains(new Position(0, 2)));
    }
    
    @Test
    void testToString_ContainsClusterInfo() {
        Set<Position> positions = new HashSet<>();
        positions.add(new Position(0, 0));
        positions.add(new Position(0, 1));
        positions.add(new Position(0, 2));
        
        Cluster cluster = new Cluster(Symbol.H1, positions);
        String str = cluster.toString();
        
        assertNotNull(str);
        assertTrue(str.contains("H1"));
        assertTrue(str.contains("3") || str.contains("size"));
    }
    
    @Test
    void testClusterWithDifferentSymbols() {
        Set<Position> positions = new HashSet<>();
        positions.add(new Position(0, 0));
        positions.add(new Position(0, 1));
        
        Cluster cluster1 = new Cluster(Symbol.H1, positions);
        Cluster cluster2 = new Cluster(Symbol.L5, positions);
        
        assertEquals(Symbol.H1, cluster1.getSymbol());
        assertEquals(Symbol.L5, cluster2.getSymbol());
        assertEquals(2, cluster1.getSize());
        assertEquals(2, cluster2.getSize());
    }
}

