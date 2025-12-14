package com.relaxgaming.slotgame.calculator;

import com.relaxgaming.slotgame.model.Payout;
import com.relaxgaming.slotgame.model.Symbol;
import org.junit.jupiter.api.Test;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for PayoutAggregator utility.
 */
class PayoutAggregatorTest {
    
    @Test
    void testCannotInstantiate() {
        assertThrows(InvocationTargetException.class, () -> {
            Constructor<PayoutAggregator> constructor = PayoutAggregator.class.getDeclaredConstructor();
            constructor.setAccessible(true);
            constructor.newInstance();
        });
        
        InvocationTargetException e = assertThrows(InvocationTargetException.class, () -> {
            Constructor<PayoutAggregator> constructor = PayoutAggregator.class.getDeclaredConstructor();
            constructor.setAccessible(true);
            constructor.newInstance();
        });
        assertTrue(e.getCause() instanceof UnsupportedOperationException);
        assertEquals("This is a utility class and cannot be instantiated", e.getCause().getMessage());
    }
    
    @Test
    void testSumPayoutsSinglePayout() {
        List<Payout> payouts = Arrays.asList(
            new Payout(Symbol.H1, 7, 5, 5.0)
        );
        
        double sum = PayoutAggregator.sumPayouts(payouts);
        
        assertEquals(5.0, sum, 0.001);
    }
    
    @Test
    void testSumPayoutsMultiplePayouts() {
        List<Payout> payouts = Arrays.asList(
            new Payout(Symbol.H1, 7, 5, 5.0),
            new Payout(Symbol.H2, 8, 4, 4.0),
            new Payout(Symbol.L5, 10, 2, 2.0)
        );
        
        double sum = PayoutAggregator.sumPayouts(payouts);
        
        assertEquals(11.0, sum, 0.001);
    }
    
    @Test
    void testSumPayoutsEmptyList() {
        List<Payout> payouts = Arrays.asList();
        
        double sum = PayoutAggregator.sumPayouts(payouts);
        
        assertEquals(0.0, sum, 0.001);
    }
    
    @Test
    void testGroupPayoutsBySymbolSingleSymbol() {
        List<Payout> payouts = Arrays.asList(
            new Payout(Symbol.H1, 7, 5, 5.0)
        );
        
        Map<Symbol, Double> grouped = PayoutAggregator.groupPayoutsBySymbol(payouts);
        
        assertEquals(1, grouped.size());
        assertEquals(5.0, grouped.get(Symbol.H1), 0.001);
    }
    
    @Test
    void testGroupPayoutsBySymbolMultipleSymbols() {
        List<Payout> payouts = Arrays.asList(
            new Payout(Symbol.H1, 7, 5, 5.0),
            new Payout(Symbol.H2, 8, 4, 4.0),
            new Payout(Symbol.L5, 10, 2, 2.0)
        );
        
        Map<Symbol, Double> grouped = PayoutAggregator.groupPayoutsBySymbol(payouts);
        
        assertEquals(3, grouped.size());
        assertEquals(5.0, grouped.get(Symbol.H1), 0.001);
        assertEquals(4.0, grouped.get(Symbol.H2), 0.001);
        assertEquals(2.0, grouped.get(Symbol.L5), 0.001);
    }
    
    @Test
    void testGroupPayoutsBySymbolSameSymbolMultipleTimes() {
        List<Payout> payouts = Arrays.asList(
            new Payout(Symbol.H1, 7, 5, 5.0),
            new Payout(Symbol.H1, 10, 6, 6.0),
            new Payout(Symbol.H1, 12, 7, 7.0)
        );
        
        Map<Symbol, Double> grouped = PayoutAggregator.groupPayoutsBySymbol(payouts);
        
        assertEquals(1, grouped.size());
        assertEquals(18.0, grouped.get(Symbol.H1), 0.001); // Sum of all H1 payouts
    }
    
    @Test
    void testGroupPayoutsBySymbolEmptyList() {
        List<Payout> payouts = Arrays.asList();
        
        Map<Symbol, Double> grouped = PayoutAggregator.groupPayoutsBySymbol(payouts);
        
        assertEquals(0, grouped.size());
    }
    
    @Test
    void testCreateSummarySinglePayout() {
        List<Payout> payouts = Arrays.asList(
            new Payout(Symbol.H1, 7, 5, 5.0)
        );
        
        PayoutSummary summary = PayoutAggregator.createSummary(payouts);
        
        assertEquals(5.0, summary.getTotalAmount(), 0.001);
        assertEquals(1, summary.getNumberOfWinningClusters());
        assertEquals(1, summary.getPayoutBySymbol().size());
        assertEquals(5.0, summary.getPayoutBySymbol().get(Symbol.H1), 0.001);
    }
    
    @Test
    void testCreateSummaryMultiplePayouts() {
        List<Payout> payouts = Arrays.asList(
            new Payout(Symbol.H1, 7, 5, 5.0),
            new Payout(Symbol.H2, 8, 4, 4.0),
            new Payout(Symbol.L5, 10, 2, 2.0)
        );
        
        PayoutSummary summary = PayoutAggregator.createSummary(payouts);
        
        assertEquals(11.0, summary.getTotalAmount(), 0.001);
        assertEquals(3, summary.getNumberOfWinningClusters());
        assertEquals(3, summary.getPayoutBySymbol().size());
    }
    
    @Test
    void testCreateSummaryEmptyPayouts() {
        List<Payout> payouts = Arrays.asList();
        
        PayoutSummary summary = PayoutAggregator.createSummary(payouts);
        
        assertEquals(0.0, summary.getTotalAmount(), 0.001);
        assertEquals(0, summary.getNumberOfWinningClusters());
        assertEquals(0, summary.getPayoutBySymbol().size());
    }
    
    @Test
    void testCreateSummaryWithDuplicateSymbols() {
        List<Payout> payouts = Arrays.asList(
            new Payout(Symbol.H1, 7, 5, 5.0),
            new Payout(Symbol.H1, 10, 6, 6.0),
            new Payout(Symbol.L5, 10, 2, 2.0)
        );
        
        PayoutSummary summary = PayoutAggregator.createSummary(payouts);
        
        assertEquals(13.0, summary.getTotalAmount(), 0.001);
        assertEquals(3, summary.getNumberOfWinningClusters());
        assertEquals(2, summary.getPayoutBySymbol().size()); // H1 and L5
        assertEquals(11.0, summary.getPayoutBySymbol().get(Symbol.H1), 0.001); // 5 + 6
        assertEquals(2.0, summary.getPayoutBySymbol().get(Symbol.L5), 0.001);
    }
}

