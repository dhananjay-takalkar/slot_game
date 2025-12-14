package com.relaxgaming.slotgame.destroyer;

import com.relaxgaming.slotgame.model.Position;
import org.junit.jupiter.api.Test;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for DestructionResult DTO.
 */
class DestructionResultTest {
    
    @Test
    void testConstructorAndGetters() {
        Set<Position> clusterPositions = new HashSet<>();
        clusterPositions.add(new Position(0, 0));
        clusterPositions.add(new Position(0, 1));
        
        Set<Position> blockerPositions = new HashSet<>();
        blockerPositions.add(new Position(1, 0));
        
        Set<Position> allPositions = new HashSet<>();
        allPositions.addAll(clusterPositions);
        allPositions.addAll(blockerPositions);
        
        DestructionResult result = new DestructionResult(clusterPositions, blockerPositions, allPositions);
        
        assertEquals(2, result.getClusterPositionCount());
        assertEquals(1, result.getBlockerPositionCount());
        assertEquals(3, result.getTotalDestroyedCount());
    }
    
    @Test
    void testClusterPositionsImmutable() {
        Set<Position> clusterPositions = new HashSet<>();
        clusterPositions.add(new Position(0, 0));
        
        DestructionResult result = new DestructionResult(
            clusterPositions, 
            new HashSet<>(), 
            new HashSet<>(clusterPositions)
        );
        
        assertThrows(UnsupportedOperationException.class, () -> {
            result.getClusterPositions().add(new Position(1, 1));
        });
    }
    
    @Test
    void testBlockerPositionsImmutable() {
        Set<Position> blockerPositions = new HashSet<>();
        blockerPositions.add(new Position(0, 0));
        
        DestructionResult result = new DestructionResult(
            new HashSet<>(), 
            blockerPositions, 
            new HashSet<>(blockerPositions)
        );
        
        assertThrows(UnsupportedOperationException.class, () -> {
            result.getBlockerPositions().add(new Position(1, 1));
        });
    }
    
    @Test
    void testAllDestroyedPositionsImmutable() {
        Set<Position> allPositions = new HashSet<>();
        allPositions.add(new Position(0, 0));
        
        DestructionResult result = new DestructionResult(
            new HashSet<>(), 
            new HashSet<>(), 
            allPositions
        );
        
        assertThrows(UnsupportedOperationException.class, () -> {
            result.getAllDestroyedPositions().add(new Position(1, 1));
        });
    }
    
    @Test
    void testEmptyDestruction() {
        DestructionResult result = new DestructionResult(
            new HashSet<>(), 
            new HashSet<>(), 
            new HashSet<>()
        );
        
        assertEquals(0, result.getClusterPositionCount());
        assertEquals(0, result.getBlockerPositionCount());
        assertEquals(0, result.getTotalDestroyedCount());
    }
    
    @Test
    void testOnlyClustersNoBlockers() {
        Set<Position> clusterPositions = new HashSet<>();
        for (int i = 0; i < 5; i++) {
            clusterPositions.add(new Position(0, i));
        }
        
        DestructionResult result = new DestructionResult(
            clusterPositions, 
            new HashSet<>(), 
            new HashSet<>(clusterPositions)
        );
        
        assertEquals(5, result.getClusterPositionCount());
        assertEquals(0, result.getBlockerPositionCount());
        assertEquals(5, result.getTotalDestroyedCount());
    }
    
    @Test
    void testOnlyBlockersNoClusters() {
        Set<Position> blockerPositions = new HashSet<>();
        blockerPositions.add(new Position(0, 0));
        blockerPositions.add(new Position(1, 0));
        
        DestructionResult result = new DestructionResult(
            new HashSet<>(), 
            blockerPositions, 
            new HashSet<>(blockerPositions)
        );
        
        assertEquals(0, result.getClusterPositionCount());
        assertEquals(2, result.getBlockerPositionCount());
        assertEquals(2, result.getTotalDestroyedCount());
    }
    
    @Test
    void testMultipleClustersAndBlockers() {
        Set<Position> clusterPositions = new HashSet<>();
        clusterPositions.add(new Position(0, 0));
        clusterPositions.add(new Position(0, 1));
        clusterPositions.add(new Position(0, 2));
        
        Set<Position> blockerPositions = new HashSet<>();
        blockerPositions.add(new Position(1, 0));
        blockerPositions.add(new Position(1, 2));
        
        Set<Position> allPositions = new HashSet<>();
        allPositions.addAll(clusterPositions);
        allPositions.addAll(blockerPositions);
        
        DestructionResult result = new DestructionResult(clusterPositions, blockerPositions, allPositions);
        
        assertEquals(3, result.getClusterPositionCount());
        assertEquals(2, result.getBlockerPositionCount());
        assertEquals(5, result.getTotalDestroyedCount());
    }
    
    @Test
    void testToString() {
        Set<Position> clusterPositions = new HashSet<>();
        clusterPositions.add(new Position(0, 0));
        
        Set<Position> blockerPositions = new HashSet<>();
        blockerPositions.add(new Position(1, 0));
        
        Set<Position> allPositions = new HashSet<>();
        allPositions.addAll(clusterPositions);
        allPositions.addAll(blockerPositions);
        
        DestructionResult result = new DestructionResult(clusterPositions, blockerPositions, allPositions);
        
        String toString = result.toString();
        assertTrue(toString.contains("DestructionResult"));
        assertTrue(toString.contains("1")); // cluster count
        assertTrue(toString.contains("2")); // total count
    }
}

