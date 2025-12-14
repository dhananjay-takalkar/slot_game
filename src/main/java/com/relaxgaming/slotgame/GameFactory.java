package com.relaxgaming.slotgame;

import com.relaxgaming.slotgame.avalanche.AvalancheProcessor;
import com.relaxgaming.slotgame.calculator.PayoutCalculator;
import com.relaxgaming.slotgame.config.ConfigurationFactory;
import com.relaxgaming.slotgame.config.GameConstants;
import com.relaxgaming.slotgame.config.PayoutConfig;
import com.relaxgaming.slotgame.config.SymbolWeightConfig;
import com.relaxgaming.slotgame.destroyer.SymbolDestroyer;
import com.relaxgaming.slotgame.detector.ClusterDetector;
import com.relaxgaming.slotgame.engine.GameRoundEngine;
import com.relaxgaming.slotgame.generator.GridGenerator;
import com.relaxgaming.slotgame.generator.SymbolGenerator;
import com.relaxgaming.slotgame.simulation.SimulationEngine;

import java.util.Random;

// Factory for creating game components
public class GameFactory {
    private final Random random;
    private final PayoutConfig payoutConfig;
    private final SymbolWeightConfig symbolWeightConfig;
    
    public GameFactory(Long seed) {
        this.random = seed != null ? new Random(seed) : new Random();
        this.payoutConfig = ConfigurationFactory.createPayoutConfig();
        this.symbolWeightConfig = ConfigurationFactory.createSymbolWeightConfig();
    }
    
    // Creates game engine with all dependencies
    public GameRoundEngine createGameEngine() {
        SymbolGenerator symbolGenerator = new SymbolGenerator(symbolWeightConfig, random.nextLong());
        GridGenerator gridGenerator = new GridGenerator(symbolGenerator, GameConstants.GRID_SIZE);
        
        ClusterDetector clusterDetector = new ClusterDetector(
            GameConstants.GRID_SIZE,
            GameConstants.MIN_CLUSTER_SIZE
        );
        
        PayoutCalculator payoutCalculator = new PayoutCalculator(payoutConfig);
        
        SymbolDestroyer symbolDestroyer = new SymbolDestroyer(GameConstants.GRID_SIZE);
        
        AvalancheProcessor avalancheProcessor = new AvalancheProcessor(
            gridGenerator,
            GameConstants.GRID_SIZE
        );
        
        return new GameRoundEngine(
            gridGenerator,
            clusterDetector,
            payoutCalculator,
            symbolDestroyer,
            avalancheProcessor
        );
    }
    
    public SimulationEngine createSimulationEngine() {
        return new SimulationEngine(createGameEngine());
    }
    
    public SymbolWeightConfig getSymbolWeightConfig() {
        return symbolWeightConfig;
    }
    
    public PayoutConfig getPayoutConfig() {
        return payoutConfig;
    }
}

