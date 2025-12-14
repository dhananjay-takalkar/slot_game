package com.relaxgaming.slotgame.calculator;

import com.relaxgaming.slotgame.model.Payout;
import com.relaxgaming.slotgame.model.Symbol;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * Immutable summary of all payouts for a round or avalanche.
 * Contains total amount, individual payouts, and breakdown by symbol.
 */
public class PayoutSummary {
    private final double totalAmount;
    private final List<Payout> individualPayouts;
    private final Map<Symbol, Double> payoutBySymbol;
    private final int numberOfWinningClusters;
    
    /**
     * Creates a new payout summary.
     * 
     * @param totalAmount the total payout amount
     * @param individualPayouts list of individual payouts
     * @param payoutBySymbol breakdown of payouts by symbol type
     * @param numberOfWinningClusters number of winning clusters
     */
    public PayoutSummary(double totalAmount, 
                        List<Payout> individualPayouts, 
                        Map<Symbol, Double> payoutBySymbol, 
                        int numberOfWinningClusters) {
        this.totalAmount = totalAmount;
        this.individualPayouts = Collections.unmodifiableList(individualPayouts);
        this.payoutBySymbol = Collections.unmodifiableMap(payoutBySymbol);
        this.numberOfWinningClusters = numberOfWinningClusters;
    }
    
    /**
     * Gets the total payout amount.
     * 
     * @return total amount
     */
    public double getTotalAmount() {
        return totalAmount;
    }
    
    /**
     * Gets the list of individual payouts.
     * 
     * @return unmodifiable list of payouts
     */
    public List<Payout> getIndividualPayouts() {
        return individualPayouts;
    }
    
    /**
     * Gets the payout breakdown by symbol type.
     * 
     * @return unmodifiable map of symbol to payout amount
     */
    public Map<Symbol, Double> getPayoutBySymbol() {
        return payoutBySymbol;
    }
    
    /**
     * Gets the number of winning clusters.
     * 
     * @return number of clusters
     */
    public int getNumberOfWinningClusters() {
        return numberOfWinningClusters;
    }
    
    @Override
    public String toString() {
        return "PayoutSummary{" +
                "totalAmount=" + totalAmount +
                ", numberOfWinningClusters=" + numberOfWinningClusters +
                ", payoutBySymbol=" + payoutBySymbol +
                '}';
    }
}

