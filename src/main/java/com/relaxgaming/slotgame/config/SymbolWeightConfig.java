package com.relaxgaming.slotgame.config;

import com.relaxgaming.slotgame.model.Symbol;
import java.util.*;

/**
 * Configuration for symbol generation weights.
 * Weights determine the probability of each symbol being generated.
 * This class is immutable and thread-safe.
 */
public class SymbolWeightConfig {
    private final Map<Symbol, Integer> initialWeights;
    private final Map<Symbol, Integer> avalancheWeights;
    
    /**
     * Creates a new symbol weight configuration.
     * 
     * @param initialWeights weights for initial grid generation
     * @param avalancheWeights weights for avalanche refill
     */
    public SymbolWeightConfig(Map<Symbol, Integer> initialWeights, Map<Symbol, Integer> avalancheWeights) {
        this.initialWeights = new EnumMap<>(initialWeights);
        this.avalancheWeights = new EnumMap<>(avalancheWeights);
    }
    
    /**
     * Gets the weights for initial grid generation.
     * 
     * @return unmodifiable map of symbol weights
     */
    public Map<Symbol, Integer> getInitialWeights() {
        return Collections.unmodifiableMap(initialWeights);
    }
    
    /**
     * Gets the weights for avalanche refill.
     * 
     * @return unmodifiable map of symbol weights
     */
    public Map<Symbol, Integer> getAvalancheWeights() {
        return Collections.unmodifiableMap(avalancheWeights);
    }
    
    /**
     * Calculates the total weight from a weight map.
     * 
     * @param weights the weight map
     * @return the sum of all weights
     */
    public int getTotalWeight(Map<Symbol, Integer> weights) {
        return weights.values().stream()
            .mapToInt(Integer::intValue)
            .sum();
    }
    
    /**
     * Creates a list of symbols for weighted random selection.
     * Each symbol appears in the list a number of times equal to its weight.
     * This list can be used for efficient weighted random selection.
     * 
     * @param weights the weight map
     * @return list of symbols for random selection
     */
    public List<Symbol> getWeightedSymbolList(Map<Symbol, Integer> weights) {
        List<Symbol> symbolList = new ArrayList<>();
        
        for (Map.Entry<Symbol, Integer> entry : weights.entrySet()) {
            Symbol symbol = entry.getKey();
            int weight = entry.getValue();
            
            for (int i = 0; i < weight; i++) {
                symbolList.add(symbol);
            }
        }
        
        return symbolList;
    }
}

