package com.relaxgaming.slotgame.config;

import com.relaxgaming.slotgame.model.Symbol;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

/**
 * Configuration for payout multipliers based on symbol and cluster size.
 * This class is immutable and thread-safe.
 */
public class PayoutConfig {
    private final Map<Symbol, Map<ClusterSizeRange, Double>> payoutTable;
    
    /**
     * Creates a new payout configuration with the given payout table.
     * 
     * @param payoutTable the payout table mapping symbols and ranges to multipliers
     */
    public PayoutConfig(Map<Symbol, Map<ClusterSizeRange, Double>> payoutTable) {
        // Create defensive copy
        this.payoutTable = new EnumMap<>(Symbol.class);
        for (Map.Entry<Symbol, Map<ClusterSizeRange, Double>> entry : payoutTable.entrySet()) {
            this.payoutTable.put(entry.getKey(), 
                new EnumMap<>(entry.getValue()));
        }
    }
    
    /**
     * Gets the payout multiplier for the given symbol and cluster size.
     * 
     * @param symbol the symbol
     * @param clusterSize the cluster size
     * @return the payout multiplier
     * @throws IllegalArgumentException if symbol is WR, BLOCKER, or EMPTY, or if cluster size is invalid
     */
    public double getMultiplier(Symbol symbol, int clusterSize) {
        if (!symbol.isPayingSymbol()) {
            throw new IllegalArgumentException(
                "Cannot get payout for non-paying symbol: " + symbol
            );
        }
        
        ClusterSizeRange range = ClusterSizeRange.fromSize(clusterSize);
        
        Map<ClusterSizeRange, Double> symbolPayouts = payoutTable.get(symbol);
        if (symbolPayouts == null) {
            throw new IllegalStateException("No payout configuration found for symbol: " + symbol);
        }
        
        Double multiplier = symbolPayouts.get(range);
        if (multiplier == null) {
            throw new IllegalStateException(
                "No multiplier found for symbol " + symbol + " and range " + range
            );
        }
        
        return multiplier;
    }
    
    /**
     * Gets the cluster size range for the given cluster size.
     * 
     * @param clusterSize the cluster size
     * @return the matching ClusterSizeRange
     * @throws IllegalArgumentException if cluster size is invalid
     */
    public ClusterSizeRange getRange(int clusterSize) {
        return ClusterSizeRange.fromSize(clusterSize);
    }
    
    /**
     * Gets an unmodifiable view of the payout table.
     * 
     * @return the payout table
     */
    public Map<Symbol, Map<ClusterSizeRange, Double>> getPayoutTable() {
        return Collections.unmodifiableMap(payoutTable);
    }
}

