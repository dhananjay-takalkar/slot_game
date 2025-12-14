package com.relaxgaming.slotgame.generator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for RoundSeeds class.
 */
class RoundSeedsTest {
    
    @Test
    void testConstructor() {
        RoundSeeds seeds = new RoundSeeds("client123", "server456");
        
        assertEquals("client123", seeds.getClientSeed());
        assertEquals("server456", seeds.getServerSeed());
        assertNotNull(seeds.getServerSeedHash());
        assertNotEquals(0L, seeds.getCombinedSeed());
    }
    
    @Test
    void testServerSeedHash_IsHexString() {
        RoundSeeds seeds = new RoundSeeds("client", "server");
        String hash = seeds.getServerSeedHash();
        
        // Should be 64 character hex string (SHA-256)
        assertEquals(64, hash.length());
        assertTrue(hash.matches("[0-9a-f]{64}"));
    }
    
    @Test
    void testSameSeedsProduceSameHash() {
        RoundSeeds seeds1 = new RoundSeeds("client", "server");
        RoundSeeds seeds2 = new RoundSeeds("client", "server");
        
        assertEquals(seeds1.getServerSeedHash(), seeds2.getServerSeedHash());
    }
    
    @Test
    void testSameSeedsProduceSameCombinedSeed() {
        RoundSeeds seeds1 = new RoundSeeds("client", "server");
        RoundSeeds seeds2 = new RoundSeeds("client", "server");
        
        assertEquals(seeds1.getCombinedSeed(), seeds2.getCombinedSeed());
    }
    
    @Test
    void testDifferentClientSeedsProduceDifferentCombinedSeeds() {
        RoundSeeds seeds1 = new RoundSeeds("client1", "server");
        RoundSeeds seeds2 = new RoundSeeds("client2", "server");
        
        assertNotEquals(seeds1.getCombinedSeed(), seeds2.getCombinedSeed());
    }
    
    @Test
    void testDifferentServerSeedsProduceDifferentHashes() {
        RoundSeeds seeds1 = new RoundSeeds("client", "server1");
        RoundSeeds seeds2 = new RoundSeeds("client", "server2");
        
        assertNotEquals(seeds1.getServerSeedHash(), seeds2.getServerSeedHash());
    }
    
    @Test
    void testDifferentServerSeedsProduceDifferentCombinedSeeds() {
        RoundSeeds seeds1 = new RoundSeeds("client", "server1");
        RoundSeeds seeds2 = new RoundSeeds("client", "server2");
        
        assertNotEquals(seeds1.getCombinedSeed(), seeds2.getCombinedSeed());
    }
    
    @Test
    void testImmutability() {
        RoundSeeds seeds = new RoundSeeds("client", "server");
        
        // All getters should return the same values
        String clientSeed1 = seeds.getClientSeed();
        String clientSeed2 = seeds.getClientSeed();
        assertEquals(clientSeed1, clientSeed2);
        
        String serverSeed1 = seeds.getServerSeed();
        String serverSeed2 = seeds.getServerSeed();
        assertEquals(serverSeed1, serverSeed2);
        
        String hash1 = seeds.getServerSeedHash();
        String hash2 = seeds.getServerSeedHash();
        assertEquals(hash1, hash2);
        
        long combined1 = seeds.getCombinedSeed();
        long combined2 = seeds.getCombinedSeed();
        assertEquals(combined1, combined2);
    }
    
    @Test
    void testToString_ContainsInfo() {
        RoundSeeds seeds = new RoundSeeds("client", "server");
        String str = seeds.toString();
        
        assertNotNull(str);
        assertTrue(str.contains("client"));
        assertTrue(str.contains("server"));
    }
    
    @Test
    void testHashMatchesDirectHash() {
        String serverSeed = "testServerSeed";
        RoundSeeds seeds = new RoundSeeds("client", serverSeed);
        
        // Hash in RoundSeeds should match direct hashing
        String directHash = SeedManager.hashServerSeed(serverSeed);
        assertEquals(directHash, seeds.getServerSeedHash());
    }
    
    @Test
    void testCombinedSeedMatchesDirectCombination() {
        String clientSeed = "testClient";
        String serverSeed = "testServer";
        
        RoundSeeds seeds = new RoundSeeds(clientSeed, serverSeed);
        
        // Combined seed should match direct combination
        long directCombined = SeedManager.combineSeedsToLong(clientSeed, serverSeed);
        assertEquals(directCombined, seeds.getCombinedSeed());
    }
}

