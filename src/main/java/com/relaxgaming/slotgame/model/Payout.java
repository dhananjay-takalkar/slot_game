package com.relaxgaming.slotgame.model;

/**
 * Represents a payout for a winning cluster.
 * 
 * This class is immutable.
 */
public final class Payout {
    private final Symbol symbol;
    private final int clusterSize;
    private final double multiplier;
    private final double amount;
    
    /**
     * Creates a new payout.
     * 
     * @param symbol the symbol that won
     * @param clusterSize the size of the winning cluster
     * @param multiplier the payout multiplier from the payout table
     * @param amount the calculated payout amount
     */
    public Payout(Symbol symbol, int clusterSize, double multiplier, double amount) {
        this.symbol = symbol;
        this.clusterSize = clusterSize;
        this.multiplier = multiplier;
        this.amount = amount;
    }
    
    /**
     * Gets the symbol that won.
     * 
     * @return the symbol
     */
    public Symbol getSymbol() {
        return symbol;
    }
    
    /**
     * Gets the cluster size.
     * 
     * @return the cluster size
     */
    public int getClusterSize() {
        return clusterSize;
    }
    
    /**
     * Gets the payout multiplier.
     * 
     * @return the multiplier
     */
    public double getMultiplier() {
        return multiplier;
    }
    
    /**
     * Gets the payout amount.
     * 
     * @return the payout amount
     */
    public double getAmount() {
        return amount;
    }
    
    @Override
    public String toString() {
        return "Payout{symbol=" + symbol + 
               ", clusterSize=" + clusterSize + 
               ", multiplier=" + multiplier + 
               ", amount=" + amount + "}";
    }
}

