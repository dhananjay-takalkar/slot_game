package com.relaxgaming.slotgame.calculator;

import com.relaxgaming.slotgame.config.GameConstants;
import com.relaxgaming.slotgame.config.PayoutConfig;
import com.relaxgaming.slotgame.model.Cluster;
import com.relaxgaming.slotgame.model.Payout;
import java.util.ArrayList;
import java.util.List;

// Calculates payouts: (Multiplier / BASE_BET) * BetAmount
public class PayoutCalculator {
    private final PayoutConfig payoutConfig;
    
    public PayoutCalculator(PayoutConfig payoutConfig) {
        this.payoutConfig = payoutConfig;
    }
    
    // Calculate payout for a single cluster
    public Payout calculatePayout(Cluster cluster, double betAmount) {
        if (betAmount <= 0) {
            throw new IllegalArgumentException("Bet amount must be positive");
        }
        
        if (!cluster.getSymbol().isPayingSymbol()) {
            throw new IllegalArgumentException("Cannot calculate payout for non-paying symbol: " + cluster.getSymbol());
        }
        
        // Get multiplier from payout table
        double multiplier = payoutConfig.getMultiplier(cluster.getSymbol(), cluster.getSize());
        
        // Apply payout formula
        double amount = (multiplier / GameConstants.BASE_BET) * betAmount;
        
        return new Payout(cluster.getSymbol(), cluster.getSize(), multiplier, amount);
    }
    
    /**
     * Calculates payouts for all clusters.
     * 
     * @param clusters list of winning clusters
     * @param betAmount the bet amount
     * @return list of payout objects
     * @throws IllegalArgumentException if bet amount is not positive
     */
    public List<Payout> calculatePayouts(List<Cluster> clusters, double betAmount) {
        if (betAmount <= 0) {
            throw new IllegalArgumentException("Bet amount must be positive");
        }
        
        List<Payout> payouts = new ArrayList<>();
        
        for (Cluster cluster : clusters) {
            // Only calculate payout for paying symbols
            if (cluster.getSymbol().isPayingSymbol()) {
                payouts.add(calculatePayout(cluster, betAmount));
            }
        }
        
        return payouts;
    }
    
    /**
     * Calculates the total payout from a list of payouts.
     * 
     * @param payouts list of payout objects
     * @return total payout amount
     */
    public double calculateTotalPayout(List<Payout> payouts) {
        return payouts.stream()
                .mapToDouble(Payout::getAmount)
                .sum();
    }
}

