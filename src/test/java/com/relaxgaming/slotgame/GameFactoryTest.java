package com.relaxgaming.slotgame;

import com.relaxgaming.slotgame.engine.GameRoundEngine;
import com.relaxgaming.slotgame.simulation.SimulationEngine;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for GameFactory.
 */
class GameFactoryTest {
    
    @Test
    void testCreateGameEngine() {
        GameFactory factory = new GameFactory(12345L);
        GameRoundEngine engine = factory.createGameEngine();
        
        assertNotNull(engine);
    }
    
    @Test
    void testCreateSimulationEngine() {
        GameFactory factory = new GameFactory(12345L);
        SimulationEngine simEngine = factory.createSimulationEngine();
        
        assertNotNull(simEngine);
    }
    
    @Test
    void testFactoryWithNullSeed() {
        GameFactory factory = new GameFactory(null);
        
        assertNotNull(factory.createGameEngine());
        assertNotNull(factory.createSimulationEngine());
    }
    
    @Test
    void testGetConfigurations() {
        GameFactory factory = new GameFactory(12345L);
        
        assertNotNull(factory.getSymbolWeightConfig());
        assertNotNull(factory.getPayoutConfig());
    }
}

