package com.relaxgaming.slotgame.simulation;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for SimulationConfig.
 */
class SimulationConfigTest {
    
    @Test
    void testBuilderDefaults() {
        SimulationConfig config = SimulationConfig.builder().build();
        
        assertEquals(1000, config.getNumberOfRounds());
        assertEquals(10.0, config.getBetAmount());
        assertNull(config.getRandomSeed());
        assertTrue(config.isCollectDetailedStats());
        assertNull(config.getProgressReporter());
    }
    
    @Test
    void testBuilderCustomValues() {
        SimulationConfig config = SimulationConfig.builder()
            .numberOfRounds(5000)
            .betAmount(20.0)
            .randomSeed(12345L)
            .collectDetailedStats(false)
            .build();
        
        assertEquals(5000, config.getNumberOfRounds());
        assertEquals(20.0, config.getBetAmount());
        assertEquals(12345L, config.getRandomSeed());
        assertFalse(config.isCollectDetailedStats());
    }
    
    @Test
    void testBuilderInvalidRounds() {
        assertThrows(IllegalArgumentException.class, () -> {
            SimulationConfig.builder().numberOfRounds(0).build();
        });
        
        assertThrows(IllegalArgumentException.class, () -> {
            SimulationConfig.builder().numberOfRounds(-100).build();
        });
    }
    
    @Test
    void testBuilderInvalidBetAmount() {
        assertThrows(IllegalArgumentException.class, () -> {
            SimulationConfig.builder().betAmount(0).build();
        });
        
        assertThrows(IllegalArgumentException.class, () -> {
            SimulationConfig.builder().betAmount(-10.0).build();
        });
    }
    
    @Test
    void testWithProgressReporter() {
        ProgressReporter reporter = (completed, total) -> {};
        SimulationConfig config = SimulationConfig.builder()
            .progressReporter(reporter)
            .build();
        
        assertNotNull(config.getProgressReporter());
        assertEquals(reporter, config.getProgressReporter());
    }
}

