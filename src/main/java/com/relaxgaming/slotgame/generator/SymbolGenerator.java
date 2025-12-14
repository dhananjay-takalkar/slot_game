package com.relaxgaming.slotgame.generator;

import com.relaxgaming.slotgame.config.SymbolWeightConfig;
import com.relaxgaming.slotgame.model.Symbol;
import java.util.Map;
import java.util.Random;

/**
 * Generates symbols using weighted random selection.
 * Uses a seeded Random for deterministic, provably fair results.
 */
public class SymbolGenerator {
    private final Random random;
    private final SymbolWeightConfig weightConfig;
    
    /**
     * Creates a new symbol generator with a specific seed.
     * The same seed will always produce the same sequence of symbols.
     * 
     * @param weightConfig the symbol weight configuration
     * @param seed the seed for the random number generator
     */
    public SymbolGenerator(SymbolWeightConfig weightConfig, long seed) {
        this.weightConfig = weightConfig;
        this.random = new Random(seed);
    }
    
    /**
     * Generates a random symbol based on weighted probabilities.
     * 
     * @param isAvalanche true to use avalanche weights, false for initial weights
     * @return a randomly selected symbol
     */
    public Symbol generateSymbol(boolean isAvalanche) {
        Map<Symbol, Integer> weights = isAvalanche 
            ? weightConfig.getAvalancheWeights() 
            : weightConfig.getInitialWeights();
        
        int totalWeight = weightConfig.getTotalWeight(weights);
        
        // Generate random number in range [0, totalWeight)
        int randomValue = random.nextInt(totalWeight);
        
        // Find the symbol corresponding to this random value
        int currentWeight = 0;
        for (Map.Entry<Symbol, Integer> entry : weights.entrySet()) {
            currentWeight += entry.getValue();
            if (randomValue < currentWeight) {
                return entry.getKey();
            }
        }
        
        // Should never reach here if weights are properly configured
        throw new IllegalStateException("Failed to generate symbol. This should never happen.");
    }
}

