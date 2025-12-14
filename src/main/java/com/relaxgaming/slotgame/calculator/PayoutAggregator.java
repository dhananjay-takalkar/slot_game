package com.relaxgaming.slotgame.calculator;

import com.relaxgaming.slotgame.model.Payout;
import com.relaxgaming.slotgame.model.Symbol;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Utility class for aggregating and summarizing payouts.
 */
public class PayoutAggregator {
    
    /**
     * Private constructor to prevent instantiation.
     */
    private PayoutAggregator() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    /**
     * Sums all payout amounts.
     * 
     * @param payouts list of payouts to sum
     * @return total payout amount
     */
    public static double sumPayouts(List<Payout> payouts) {
        return payouts.stream()
                .mapToDouble(Payout::getAmount)
                .sum();
    }
    
    /**
     * Groups payouts by symbol type and sums the amounts.
     * Useful for statistics and detailed breakdown.
     * 
     * @param payouts list of payouts to group
     * @return map of symbol to total payout amount for that symbol
     */
    public static Map<Symbol, Double> groupPayoutsBySymbol(List<Payout> payouts) {
        Map<Symbol, Double> grouped = new HashMap<>();
        
        for (Payout payout : payouts) {
            Symbol symbol = payout.getSymbol();
            grouped.merge(symbol, payout.getAmount(), Double::sum);
        }
        
        return grouped;
    }
    
    /**
     * Creates a comprehensive payout summary.
     * 
     * @param payouts list of payouts
     * @return payout summary with total and breakdown
     */
    public static PayoutSummary createSummary(List<Payout> payouts) {
        double totalAmount = sumPayouts(payouts);
        Map<Symbol, Double> payoutBySymbol = groupPayoutsBySymbol(payouts);
        int numberOfWinningClusters = payouts.size();
        
        return new PayoutSummary(
            totalAmount,
            new ArrayList<>(payouts),
            payoutBySymbol,
            numberOfWinningClusters
        );
    }
}

