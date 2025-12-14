package com.relaxgaming.slotgame.generator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for SeedManager class.
 */
class SeedManagerTest {
    
    @Test
    void testGenerateServerSeed_ReturnsNonNull() {
        String serverSeed = SeedManager.generateServerSeed();
        assertNotNull(serverSeed);
        assertFalse(serverSeed.isEmpty());
    }
    
    @Test
    void testGenerateServerSeed_GeneratesDifferentSeeds() {
        String seed1 = SeedManager.generateServerSeed();
        String seed2 = SeedManager.generateServerSeed();
        
        // Should generate different seeds each time
        assertNotEquals(seed1, seed2);
    }
    
    @Test
    void testHashServerSeed_Deterministic() {
        String serverSeed = "mySecretSeed123";
        
        String hash1 = SeedManager.hashServerSeed(serverSeed);
        String hash2 = SeedManager.hashServerSeed(serverSeed);
        
        // Same seed should produce same hash
        assertEquals(hash1, hash2);
    }
    
    @Test
    void testHashServerSeed_Length() {
        String serverSeed = "test";
        String hash = SeedManager.hashServerSeed(serverSeed);
        
        // SHA-256 produces 64 hex characters
        assertEquals(64, hash.length());
    }
    
    @Test
    void testHashServerSeed_DifferentSeedsProduceDifferentHashes() {
        String hash1 = SeedManager.hashServerSeed("seed1");
        String hash2 = SeedManager.hashServerSeed("seed2");
        
        assertNotEquals(hash1, hash2);
    }
    
    @Test
    void testHashServerSeed_SmallChangeLargeHashDifference() {
        String hash1 = SeedManager.hashServerSeed("test");
        String hash2 = SeedManager.hashServerSeed("Test"); // Capital T
        
        // Even small change should produce completely different hash
        assertNotEquals(hash1, hash2);
    }
    
    @Test
    void testCombineSeedsToLong_Deterministic() {
        String clientSeed = "player123";
        String serverSeed = "server456";
        
        long combined1 = SeedManager.combineSeedsToLong(clientSeed, serverSeed);
        long combined2 = SeedManager.combineSeedsToLong(clientSeed, serverSeed);
        
        // Same seeds should produce same combined seed
        assertEquals(combined1, combined2);
    }
    
    @Test
    void testCombineSeedsToLong_DifferentClientSeeds() {
        String serverSeed = "server456";
        
        long combined1 = SeedManager.combineSeedsToLong("client1", serverSeed);
        long combined2 = SeedManager.combineSeedsToLong("client2", serverSeed);
        
        // Different client seeds should produce different combined seeds
        assertNotEquals(combined1, combined2);
    }
    
    @Test
    void testCombineSeedsToLong_DifferentServerSeeds() {
        String clientSeed = "player123";
        
        long combined1 = SeedManager.combineSeedsToLong(clientSeed, "server1");
        long combined2 = SeedManager.combineSeedsToLong(clientSeed, "server2");
        
        // Different server seeds should produce different combined seeds
        assertNotEquals(combined1, combined2);
    }
    
    @Test
    void testCombineSeedsToLong_SmallChange() {
        String clientSeed1 = "player123";
        String clientSeed2 = "player124"; // Just one character different
        String serverSeed = "server456";
        
        long combined1 = SeedManager.combineSeedsToLong(clientSeed1, serverSeed);
        long combined2 = SeedManager.combineSeedsToLong(clientSeed2, serverSeed);
        
        // Should produce very different values
        assertNotEquals(combined1, combined2);
    }
    
    @Test
    void testCombineSeedsToLong_NonZero() {
        long combined = SeedManager.combineSeedsToLong("test", "test");
        
        // Combined seed should not be zero (extremely unlikely)
        assertNotEquals(0L, combined);
    }
    
    @Test
    void testCombineSeedsToLong_OrderMatters() {
        long combined1 = SeedManager.combineSeedsToLong("A", "B");
        long combined2 = SeedManager.combineSeedsToLong("B", "A");
        
        // Order should matter (AB != BA)
        assertNotEquals(combined1, combined2);
    }
    
    @Test
    void testCannotInstantiate() {
        // Verify that attempting to instantiate throws exception
        try {
            var constructor = SeedManager.class.getDeclaredConstructor();
            constructor.setAccessible(true);
            constructor.newInstance();
            fail("Expected an exception to be thrown");
        } catch (Exception e) {
            // Reflection wraps the exception in InvocationTargetException
            assertTrue(e.getCause() instanceof UnsupportedOperationException);
        }
    }
}

