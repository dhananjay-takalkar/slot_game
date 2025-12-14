package com.relaxgaming.slotgame.calculator;

import com.relaxgaming.slotgame.model.Payout;
import com.relaxgaming.slotgame.model.Symbol;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for PayoutSummary DTO.
 */
class PayoutSummaryTest {
    
    @Test
    void testConstructorAndGetters() {
        Payout payout1 = new Payout(Symbol.H1, 7, 5, 5.0);
        Payout payout2 = new Payout(Symbol.L5, 10, 2, 2.0);
        List<Payout> payouts = Arrays.asList(payout1, payout2);
        
        Map<Symbol, Double> payoutBySymbol = new HashMap<>();
        payoutBySymbol.put(Symbol.H1, 5.0);
        payoutBySymbol.put(Symbol.L5, 2.0);
        
        PayoutSummary summary = new PayoutSummary(7.0, payouts, payoutBySymbol, 2);
        
        assertEquals(7.0, summary.getTotalAmount());
        assertEquals(2, summary.getIndividualPayouts().size());
        assertEquals(2, summary.getPayoutBySymbol().size());
        assertEquals(2, summary.getNumberOfWinningClusters());
    }
    
    @Test
    void testIndividualPayoutsImmutable() {
        List<Payout> payouts = Arrays.asList(new Payout(Symbol.H1, 7, 5, 5.0));
        Map<Symbol, Double> payoutBySymbol = new HashMap<>();
        
        PayoutSummary summary = new PayoutSummary(5.0, payouts, payoutBySymbol, 1);
        
        assertThrows(UnsupportedOperationException.class, () -> {
            summary.getIndividualPayouts().add(new Payout(Symbol.H2, 5, 3, 3.0));
        });
    }
    
    @Test
    void testPayoutBySymbolImmutable() {
        List<Payout> payouts = Arrays.asList(new Payout(Symbol.H1, 7, 5, 5.0));
        Map<Symbol, Double> payoutBySymbol = new HashMap<>();
        payoutBySymbol.put(Symbol.H1, 5.0);
        
        PayoutSummary summary = new PayoutSummary(5.0, payouts, payoutBySymbol, 1);
        
        assertThrows(UnsupportedOperationException.class, () -> {
            summary.getPayoutBySymbol().put(Symbol.H2, 3.0);
        });
    }
    
    @Test
    void testEmptyPayouts() {
        List<Payout> payouts = Arrays.asList();
        Map<Symbol, Double> payoutBySymbol = new HashMap<>();
        
        PayoutSummary summary = new PayoutSummary(0.0, payouts, payoutBySymbol, 0);
        
        assertEquals(0.0, summary.getTotalAmount());
        assertEquals(0, summary.getIndividualPayouts().size());
        assertEquals(0, summary.getPayoutBySymbol().size());
        assertEquals(0, summary.getNumberOfWinningClusters());
    }
    
    @Test
    void testMultiplePayoutsSameSymbol() {
        Payout payout1 = new Payout(Symbol.H1, 7, 5, 5.0);
        Payout payout2 = new Payout(Symbol.H1, 10, 6, 6.0);
        List<Payout> payouts = Arrays.asList(payout1, payout2);
        
        Map<Symbol, Double> payoutBySymbol = new HashMap<>();
        payoutBySymbol.put(Symbol.H1, 11.0); // Sum of both H1 payouts
        
        PayoutSummary summary = new PayoutSummary(11.0, payouts, payoutBySymbol, 2);
        
        assertEquals(11.0, summary.getTotalAmount());
        assertEquals(2, summary.getNumberOfWinningClusters());
        assertEquals(11.0, summary.getPayoutBySymbol().get(Symbol.H1));
    }
    
    @Test
    void testToString() {
        List<Payout> payouts = Arrays.asList(new Payout(Symbol.H1, 7, 5, 5.0));
        Map<Symbol, Double> payoutBySymbol = new HashMap<>();
        payoutBySymbol.put(Symbol.H1, 5.0);
        
        PayoutSummary summary = new PayoutSummary(5.0, payouts, payoutBySymbol, 1);
        
        String toString = summary.toString();
        assertTrue(toString.contains("PayoutSummary"));
        assertTrue(toString.contains("5.0"));
        assertTrue(toString.contains("1"));
    }
    
    @Test
    void testLargeNumberOfPayouts() {
        List<Payout> payouts = Arrays.asList(
            new Payout(Symbol.H1, 7, 5, 5.0),
            new Payout(Symbol.H2, 8, 4, 4.0),
            new Payout(Symbol.H3, 9, 3, 3.0),
            new Payout(Symbol.L5, 10, 2, 2.0),
            new Payout(Symbol.L6, 11, 2, 2.0)
        );
        
        Map<Symbol, Double> payoutBySymbol = new HashMap<>();
        payoutBySymbol.put(Symbol.H1, 5.0);
        payoutBySymbol.put(Symbol.H2, 4.0);
        payoutBySymbol.put(Symbol.H3, 3.0);
        payoutBySymbol.put(Symbol.L5, 2.0);
        payoutBySymbol.put(Symbol.L6, 2.0);
        
        PayoutSummary summary = new PayoutSummary(16.0, payouts, payoutBySymbol, 5);
        
        assertEquals(16.0, summary.getTotalAmount());
        assertEquals(5, summary.getNumberOfWinningClusters());
        assertEquals(5, summary.getPayoutBySymbol().size());
    }
}

