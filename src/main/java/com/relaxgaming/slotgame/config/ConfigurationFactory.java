package com.relaxgaming.slotgame.config;

import com.relaxgaming.slotgame.model.Symbol;
import java.util.EnumMap;
import java.util.Map;

/**
 * Factory for creating game configuration objects.
 * Provides centralized configuration initialization.
 */
public class ConfigurationFactory {
    
    /**
     * Private constructor to prevent instantiation.
     */
    private ConfigurationFactory() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    /**
     * Creates the default payout configuration with the complete payout table.
     * 
     * Payout Table:
     * Symbol | 5-8 | 9-12 | 13-16 | 17-20 | 21+
     * H1     | 5   | 6    | 7     | 8     | 10
     * H2     | 4   | 5    | 6     | 7     | 9
     * H3     | 4   | 5    | 6     | 7     | 9
     * H4     | 3   | 4    | 5     | 6     | 7
     * L5     | 1   | 2    | 3     | 4     | 5
     * L6     | 1   | 2    | 3     | 4     | 5
     * L7     | 1   | 2    | 3     | 4     | 5
     * L8     | 1   | 2    | 3     | 4     | 5
     * 
     * @return the payout configuration
     */
    public static PayoutConfig createPayoutConfig() {
        Map<Symbol, Map<ClusterSizeRange, Double>> payoutTable = new EnumMap<>(Symbol.class);
        
        // H1 payouts
        Map<ClusterSizeRange, Double> h1Payouts = new EnumMap<>(ClusterSizeRange.class);
        h1Payouts.put(ClusterSizeRange.RANGE_5_8, 5.0);
        h1Payouts.put(ClusterSizeRange.RANGE_9_12, 6.0);
        h1Payouts.put(ClusterSizeRange.RANGE_13_16, 7.0);
        h1Payouts.put(ClusterSizeRange.RANGE_17_20, 8.0);
        h1Payouts.put(ClusterSizeRange.RANGE_21_PLUS, 10.0);
        payoutTable.put(Symbol.H1, h1Payouts);
        
        // H2 payouts
        Map<ClusterSizeRange, Double> h2Payouts = new EnumMap<>(ClusterSizeRange.class);
        h2Payouts.put(ClusterSizeRange.RANGE_5_8, 4.0);
        h2Payouts.put(ClusterSizeRange.RANGE_9_12, 5.0);
        h2Payouts.put(ClusterSizeRange.RANGE_13_16, 6.0);
        h2Payouts.put(ClusterSizeRange.RANGE_17_20, 7.0);
        h2Payouts.put(ClusterSizeRange.RANGE_21_PLUS, 9.0);
        payoutTable.put(Symbol.H2, h2Payouts);
        
        // H3 payouts
        Map<ClusterSizeRange, Double> h3Payouts = new EnumMap<>(ClusterSizeRange.class);
        h3Payouts.put(ClusterSizeRange.RANGE_5_8, 4.0);
        h3Payouts.put(ClusterSizeRange.RANGE_9_12, 5.0);
        h3Payouts.put(ClusterSizeRange.RANGE_13_16, 6.0);
        h3Payouts.put(ClusterSizeRange.RANGE_17_20, 7.0);
        h3Payouts.put(ClusterSizeRange.RANGE_21_PLUS, 9.0);
        payoutTable.put(Symbol.H3, h3Payouts);
        
        // H4 payouts
        Map<ClusterSizeRange, Double> h4Payouts = new EnumMap<>(ClusterSizeRange.class);
        h4Payouts.put(ClusterSizeRange.RANGE_5_8, 3.0);
        h4Payouts.put(ClusterSizeRange.RANGE_9_12, 4.0);
        h4Payouts.put(ClusterSizeRange.RANGE_13_16, 5.0);
        h4Payouts.put(ClusterSizeRange.RANGE_17_20, 6.0);
        h4Payouts.put(ClusterSizeRange.RANGE_21_PLUS, 7.0);
        payoutTable.put(Symbol.H4, h4Payouts);
        
        // L5 payouts
        Map<ClusterSizeRange, Double> l5Payouts = new EnumMap<>(ClusterSizeRange.class);
        l5Payouts.put(ClusterSizeRange.RANGE_5_8, 1.0);
        l5Payouts.put(ClusterSizeRange.RANGE_9_12, 2.0);
        l5Payouts.put(ClusterSizeRange.RANGE_13_16, 3.0);
        l5Payouts.put(ClusterSizeRange.RANGE_17_20, 4.0);
        l5Payouts.put(ClusterSizeRange.RANGE_21_PLUS, 5.0);
        payoutTable.put(Symbol.L5, l5Payouts);
        
        // L6 payouts
        Map<ClusterSizeRange, Double> l6Payouts = new EnumMap<>(ClusterSizeRange.class);
        l6Payouts.put(ClusterSizeRange.RANGE_5_8, 1.0);
        l6Payouts.put(ClusterSizeRange.RANGE_9_12, 2.0);
        l6Payouts.put(ClusterSizeRange.RANGE_13_16, 3.0);
        l6Payouts.put(ClusterSizeRange.RANGE_17_20, 4.0);
        l6Payouts.put(ClusterSizeRange.RANGE_21_PLUS, 5.0);
        payoutTable.put(Symbol.L6, l6Payouts);
        
        // L7 payouts
        Map<ClusterSizeRange, Double> l7Payouts = new EnumMap<>(ClusterSizeRange.class);
        l7Payouts.put(ClusterSizeRange.RANGE_5_8, 1.0);
        l7Payouts.put(ClusterSizeRange.RANGE_9_12, 2.0);
        l7Payouts.put(ClusterSizeRange.RANGE_13_16, 3.0);
        l7Payouts.put(ClusterSizeRange.RANGE_17_20, 4.0);
        l7Payouts.put(ClusterSizeRange.RANGE_21_PLUS, 5.0);
        payoutTable.put(Symbol.L7, l7Payouts);
        
        // L8 payouts
        Map<ClusterSizeRange, Double> l8Payouts = new EnumMap<>(ClusterSizeRange.class);
        l8Payouts.put(ClusterSizeRange.RANGE_5_8, 1.0);
        l8Payouts.put(ClusterSizeRange.RANGE_9_12, 2.0);
        l8Payouts.put(ClusterSizeRange.RANGE_13_16, 3.0);
        l8Payouts.put(ClusterSizeRange.RANGE_17_20, 4.0);
        l8Payouts.put(ClusterSizeRange.RANGE_21_PLUS, 5.0);
        payoutTable.put(Symbol.L8, l8Payouts);
        
        return new PayoutConfig(payoutTable);
    }
    
    /**
     * Creates the default symbol weight configuration.
     * 
     * All paying symbols (H1-H4, L5-L8) and WR have weight 100.
     * BLOCKER is not included (never generated).
     * Initial and avalanche weights are the same.
     * 
     * @return the symbol weight configuration
     */
    public static SymbolWeightConfig createSymbolWeightConfig() {
        Map<Symbol, Integer> weights = new EnumMap<>(Symbol.class);
        
        // High paying symbols
        weights.put(Symbol.H1, 100);
        weights.put(Symbol.H2, 100);
        weights.put(Symbol.H3, 100);
        weights.put(Symbol.H4, 100);
        
        // Low paying symbols
        weights.put(Symbol.L5, 100);
        weights.put(Symbol.L6, 100);
        weights.put(Symbol.L7, 100);
        weights.put(Symbol.L8, 100);
        
        // Wild symbol
        weights.put(Symbol.WR, 100);
        
        // Note: BLOCKER and EMPTY are not included in generation weights
        
        // Initial and avalanche weights are the same
        return new SymbolWeightConfig(weights, weights);
    }
}

