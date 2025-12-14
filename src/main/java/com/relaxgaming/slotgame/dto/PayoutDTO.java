package com.relaxgaming.slotgame.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * DTO for a payout from a winning cluster.
 */
public class PayoutDTO {
    @JsonProperty("symbol")
    private String symbol;
    
    @JsonProperty("clusterSize")
    private int clusterSize;
    
    @JsonProperty("sizeRange")
    private String sizeRange;  // "5-8", "9-12", etc.
    
    @JsonProperty("multiplier")
    private double multiplier;
    
    @JsonProperty("amount")
    private double amount;
    
    /**
     * Default constructor for Jackson.
     */
    public PayoutDTO() {
    }
    
    /**
     * Creates a new payout DTO.
     * 
     * @param symbol the symbol type
     * @param clusterSize the size of the cluster
     * @param sizeRange the size range (e.g., "5-8")
     * @param multiplier the payout multiplier
     * @param amount the payout amount
     */
    public PayoutDTO(String symbol, int clusterSize, String sizeRange, 
                     double multiplier, double amount) {
        this.symbol = symbol;
        this.clusterSize = clusterSize;
        this.sizeRange = sizeRange;
        this.multiplier = multiplier;
        this.amount = amount;
    }
    
    public String getSymbol() {
        return symbol;
    }
    
    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }
    
    public int getClusterSize() {
        return clusterSize;
    }
    
    public void setClusterSize(int clusterSize) {
        this.clusterSize = clusterSize;
    }
    
    public String getSizeRange() {
        return sizeRange;
    }
    
    public void setSizeRange(String sizeRange) {
        this.sizeRange = sizeRange;
    }
    
    public double getMultiplier() {
        return multiplier;
    }
    
    public void setMultiplier(double multiplier) {
        this.multiplier = multiplier;
    }
    
    public double getAmount() {
        return amount;
    }
    
    public void setAmount(double amount) {
        this.amount = amount;
    }
}

