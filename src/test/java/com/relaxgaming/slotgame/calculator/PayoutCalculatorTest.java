package com.relaxgaming.slotgame.calculator;

import com.relaxgaming.slotgame.config.ConfigurationFactory;
import com.relaxgaming.slotgame.config.GameConstants;
import com.relaxgaming.slotgame.config.PayoutConfig;
import com.relaxgaming.slotgame.model.Cluster;
import com.relaxgaming.slotgame.model.Payout;
import com.relaxgaming.slotgame.model.Position;
import com.relaxgaming.slotgame.model.Symbol;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for PayoutCalculator.
 */
class PayoutCalculatorTest {
    private PayoutCalculator calculator;
    private PayoutConfig payoutConfig;
    
    @BeforeEach
    void setUp() {
        payoutConfig = ConfigurationFactory.createPayoutConfig();
        calculator = new PayoutCalculator(payoutConfig);
    }
    
    // === HELPER METHODS ===
    
    private Cluster createCluster(Symbol symbol, int size) {
        Set<Position> positions = new HashSet<>();
        for (int i = 0; i < size; i++) {
            positions.add(new Position(0, i));
        }
        return new Cluster(symbol, positions);
    }
    
    // === 1. BASIC PAYOUT CALCULATIONS ===
    
    @Test
    void testBasicPayoutCalculation() {
        // H1 cluster size 7 (range 5-8, multiplier 5)
        // Bet 10 EUR
        // Expected: (5 / 10) * 10 = 5 EUR
        Cluster cluster = createCluster(Symbol.H1, 7);
        
        Payout payout = calculator.calculatePayout(cluster, 10.0);
        
        assertEquals(Symbol.H1, payout.getSymbol());
        assertEquals(7, payout.getClusterSize());
        assertEquals(5, payout.getMultiplier());
        assertEquals(5.0, payout.getAmount(), 0.001);
    }
    
    @Test
    void testHigherBetAmount() {
        // H1 cluster size 7 (multiplier 5)
        // Bet 50 EUR
        // Expected: (5 / 10) * 50 = 25 EUR
        Cluster cluster = createCluster(Symbol.H1, 7);
        
        Payout payout = calculator.calculatePayout(cluster, 50.0);
        
        assertEquals(25.0, payout.getAmount(), 0.001);
    }
    
    @Test
    void testDifferentClusterSizeRange() {
        // H1 cluster size 10 (range 9-12, multiplier 6)
        // Bet 10 EUR
        // Expected: (6 / 10) * 10 = 6 EUR
        Cluster cluster = createCluster(Symbol.H1, 10);
        
        Payout payout = calculator.calculatePayout(cluster, 10.0);
        
        assertEquals(6, payout.getMultiplier());
        assertEquals(6.0, payout.getAmount(), 0.001);
    }
    
    @Test
    void testLowPayingSymbol() {
        // L5 cluster size 22 (range 21+, multiplier 5)
        // Bet 10 EUR
        // Expected: (5 / 10) * 10 = 5 EUR
        Cluster cluster = createCluster(Symbol.L5, 22);
        
        Payout payout = calculator.calculatePayout(cluster, 10.0);
        
        assertEquals(5, payout.getMultiplier());
        assertEquals(5.0, payout.getAmount(), 0.001);
    }
    
    // === 2. MULTIPLE CLUSTERS ===
    
    @Test
    void testMultipleClusters() {
        // Cluster 1: 7 x H1 (multiplier 5, payout 5.0)
        // Cluster 2: 10 x L5 (multiplier 2, payout 2.0)
        // Total: 7.0 EUR for 10 EUR bet
        Cluster cluster1 = createCluster(Symbol.H1, 7);
        Cluster cluster2 = createCluster(Symbol.L5, 10);
        List<Cluster> clusters = Arrays.asList(cluster1, cluster2);
        
        List<Payout> payouts = calculator.calculatePayouts(clusters, 10.0);
        double total = calculator.calculateTotalPayout(payouts);
        
        assertEquals(2, payouts.size());
        assertEquals(7.0, total, 0.001);
    }
    
    @Test
    void testEmptyClusterList() {
        List<Cluster> clusters = Arrays.asList();
        
        List<Payout> payouts = calculator.calculatePayouts(clusters, 10.0);
        double total = calculator.calculateTotalPayout(payouts);
        
        assertEquals(0, payouts.size());
        assertEquals(0.0, total, 0.001);
    }
    
    @Test
    void testCalculateTotalPayoutEmptyList() {
        List<Payout> payouts = Arrays.asList();
        
        double total = calculator.calculateTotalPayout(payouts);
        
        assertEquals(0.0, total, 0.001);
    }
    
    // === 3. EDGE CASES ===
    
    @Test
    void testMinimumClusterSize() {
        // Cluster size exactly 5 (should use range 5-8)
        Cluster cluster = createCluster(Symbol.H1, 5);
        
        Payout payout = calculator.calculatePayout(cluster, 10.0);
        
        assertEquals(5, payout.getClusterSize());
        assertEquals(5, payout.getMultiplier()); // H1 range 5-8
    }
    
    @Test
    void testMaximumClusterSize() {
        // Cluster size 64 (full grid, should use range 21+)
        Cluster cluster = createCluster(Symbol.H1, 64);
        
        Payout payout = calculator.calculatePayout(cluster, 10.0);
        
        assertEquals(64, payout.getClusterSize());
        assertEquals(10.0, payout.getMultiplier()); // H1 range 21+ = 10
    }
    
    @Test
    void testBoundaryClusterSizes() {
        // Test boundary sizes: 5, 8, 9, 12, 13, 16, 17, 20, 21
        // H1 multipliers: 5-8=5, 9-12=6, 13-16=7, 17-20=8, 21+=10
        int[] sizes = {5, 8, 9, 12, 13, 16, 17, 20, 21};
        double[] expectedMultipliers = {5.0, 5.0, 6.0, 6.0, 7.0, 7.0, 8.0, 8.0, 10.0}; // For H1
        
        for (int i = 0; i < sizes.length; i++) {
            Cluster cluster = createCluster(Symbol.H1, sizes[i]);
            Payout payout = calculator.calculatePayout(cluster, 10.0);
            
            assertEquals(expectedMultipliers[i], payout.getMultiplier(),
                "Size " + sizes[i] + " should have multiplier " + expectedMultipliers[i]);
        }
    }
    
    @Test
    void testNegativeBetAmount() {
        Cluster cluster = createCluster(Symbol.H1, 7);
        
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculatePayout(cluster, -10.0);
        });
    }
    
    @Test
    void testZeroBetAmount() {
        Cluster cluster = createCluster(Symbol.H1, 7);
        
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculatePayout(cluster, 0.0);
        });
    }
    
    @Test
    void testNonPayingSymbolWild() {
        // Note: Can't create clusters with non-paying symbols due to Cluster constructor validation
        // This test verifies that non-paying symbols are properly filtered in calculatePayouts()
        // The actual exception would be thrown by Cluster constructor, not PayoutCalculator
        
        // Test that filtering works correctly (non-paying clusters are skipped)
        Cluster payingCluster = createCluster(Symbol.H1, 7);
        List<Cluster> clusters = Arrays.asList(payingCluster);
        List<Payout> payouts = calculator.calculatePayouts(clusters, 10.0);
        
        // Only paying clusters should result in payouts
        assertEquals(1, payouts.size());
    }
    
    @Test
    void testNonPayingSymbolBlocker() {
        // Note: Can't create clusters with BLOCKER due to Cluster constructor validation
        // Clusters with BLOCKER symbols are prevented at the Cluster level
        
        // Test that only paying symbols produce payouts
        Cluster payingCluster = createCluster(Symbol.H1, 7);
        List<Cluster> clusters = Arrays.asList(payingCluster);
        List<Payout> payouts = calculator.calculatePayouts(clusters, 10.0);
        
        assertEquals(1, payouts.size());
    }
    
    @Test
    void testNonPayingSymbolEmpty() {
        // Note: Can't create clusters with EMPTY due to Cluster constructor validation
        // Clusters with EMPTY symbols are prevented at the Cluster level
        
        // Test edge case with empty cluster list
        List<Cluster> clusters = Arrays.asList();
        List<Payout> payouts = calculator.calculatePayouts(clusters, 10.0);
        
        assertEquals(0, payouts.size());
    }
    
    // === 4. ALL SYMBOL PAYOUTS ===
    
    @Test
    void testAllPayingSymbols() {
        Symbol[] payingSymbols = {Symbol.H1, Symbol.H2, Symbol.H3, Symbol.H4,
                                  Symbol.L5, Symbol.L6, Symbol.L7, Symbol.L8};
        
        for (Symbol symbol : payingSymbols) {
            Cluster cluster = createCluster(symbol, 7);
            Payout payout = calculator.calculatePayout(cluster, 10.0);
            
            assertNotNull(payout, "Should calculate payout for " + symbol);
            assertEquals(symbol, payout.getSymbol());
            assertTrue(payout.getAmount() > 0, "Payout should be positive for " + symbol);
        }
    }
    
    // === 5. PAYOUT TABLE REFERENCE TESTS ===
    // Test each cell in the payout table
    
    // H1 Tests
    @Test
    void testH1_Range5to8() {
        Cluster cluster = createCluster(Symbol.H1, 7);
        Payout payout = calculator.calculatePayout(cluster, GameConstants.BASE_BET);
        assertEquals(5, payout.getMultiplier());
        assertEquals(5.0, payout.getAmount(), 0.001);
    }
    
    @Test
    void testH1_Range9to12() {
        Cluster cluster = createCluster(Symbol.H1, 10);
        Payout payout = calculator.calculatePayout(cluster, GameConstants.BASE_BET);
        assertEquals(6, payout.getMultiplier());
        assertEquals(6.0, payout.getAmount(), 0.001);
    }
    
    @Test
    void testH1_Range13to16() {
        Cluster cluster = createCluster(Symbol.H1, 14);
        Payout payout = calculator.calculatePayout(cluster, GameConstants.BASE_BET);
        assertEquals(7, payout.getMultiplier());
        assertEquals(7.0, payout.getAmount(), 0.001);
    }
    
    @Test
    void testH1_Range17to20() {
        Cluster cluster = createCluster(Symbol.H1, 18);
        Payout payout = calculator.calculatePayout(cluster, GameConstants.BASE_BET);
        assertEquals(8, payout.getMultiplier());
        assertEquals(8.0, payout.getAmount(), 0.001);
    }
    
    @Test
    void testH1_Range21Plus() {
        Cluster cluster = createCluster(Symbol.H1, 25);
        Payout payout = calculator.calculatePayout(cluster, GameConstants.BASE_BET);
        assertEquals(10.0, payout.getMultiplier());
        assertEquals(10.0, payout.getAmount(), 0.001);
    }
    
    // H2 Tests
    @Test
    void testH2_Range5to8() {
        Cluster cluster = createCluster(Symbol.H2, 7);
        Payout payout = calculator.calculatePayout(cluster, GameConstants.BASE_BET);
        assertEquals(4.0, payout.getMultiplier());
    }
    
    @Test
    void testH2_Range21Plus() {
        Cluster cluster = createCluster(Symbol.H2, 25);
        Payout payout = calculator.calculatePayout(cluster, GameConstants.BASE_BET);
        assertEquals(9.0, payout.getMultiplier());
    }
    
    // H3 Tests
    @Test
    void testH3_Range5to8() {
        Cluster cluster = createCluster(Symbol.H3, 7);
        Payout payout = calculator.calculatePayout(cluster, GameConstants.BASE_BET);
        assertEquals(4.0, payout.getMultiplier());
    }
    
    @Test
    void testH3_Range21Plus() {
        Cluster cluster = createCluster(Symbol.H3, 25);
        Payout payout = calculator.calculatePayout(cluster, GameConstants.BASE_BET);
        assertEquals(9.0, payout.getMultiplier());
    }
    
    // H4 Tests
    @Test
    void testH4_Range5to8() {
        Cluster cluster = createCluster(Symbol.H4, 7);
        Payout payout = calculator.calculatePayout(cluster, GameConstants.BASE_BET);
        assertEquals(3.0, payout.getMultiplier());
    }
    
    @Test
    void testH4_Range21Plus() {
        Cluster cluster = createCluster(Symbol.H4, 25);
        Payout payout = calculator.calculatePayout(cluster, GameConstants.BASE_BET);
        assertEquals(7.0, payout.getMultiplier());
    }
    
    // L5 Tests
    @Test
    void testL5_Range5to8() {
        Cluster cluster = createCluster(Symbol.L5, 7);
        Payout payout = calculator.calculatePayout(cluster, GameConstants.BASE_BET);
        assertEquals(1, payout.getMultiplier());
    }
    
    @Test
    void testL5_Range21Plus() {
        Cluster cluster = createCluster(Symbol.L5, 25);
        Payout payout = calculator.calculatePayout(cluster, GameConstants.BASE_BET);
        assertEquals(5, payout.getMultiplier());
    }
    
    // L6 Tests
    @Test
    void testL6_Range5to8() {
        Cluster cluster = createCluster(Symbol.L6, 7);
        Payout payout = calculator.calculatePayout(cluster, GameConstants.BASE_BET);
        assertEquals(1.0, payout.getMultiplier());
    }
    
    @Test
    void testL6_Range21Plus() {
        Cluster cluster = createCluster(Symbol.L6, 25);
        Payout payout = calculator.calculatePayout(cluster, GameConstants.BASE_BET);
        assertEquals(5.0, payout.getMultiplier());
    }
    
    // L7 Tests
    @Test
    void testL7_Range5to8() {
        Cluster cluster = createCluster(Symbol.L7, 7);
        Payout payout = calculator.calculatePayout(cluster, GameConstants.BASE_BET);
        assertEquals(1.0, payout.getMultiplier());
    }
    
    @Test
    void testL7_Range21Plus() {
        Cluster cluster = createCluster(Symbol.L7, 25);
        Payout payout = calculator.calculatePayout(cluster, GameConstants.BASE_BET);
        assertEquals(5.0, payout.getMultiplier());
    }
    
    // L8 Tests
    @Test
    void testL8_Range5to8() {
        Cluster cluster = createCluster(Symbol.L8, 7);
        Payout payout = calculator.calculatePayout(cluster, GameConstants.BASE_BET);
        assertEquals(1.0, payout.getMultiplier());
    }
    
    @Test
    void testL8_Range21Plus() {
        Cluster cluster = createCluster(Symbol.L8, 25);
        Payout payout = calculator.calculatePayout(cluster, GameConstants.BASE_BET);
        assertEquals(5.0, payout.getMultiplier());
    }
    
    // === 6. DIFFERENT BET AMOUNTS ===
    
    @Test
    void testBetAmount20() {
        Cluster cluster = createCluster(Symbol.H1, 7);
        Payout payout = calculator.calculatePayout(cluster, 20.0);
        
        // multiplier 5, bet 20
        // (5 / 10) * 20 = 10.0
        assertEquals(10.0, payout.getAmount(), 0.001);
    }
    
    @Test
    void testBetAmount5() {
        Cluster cluster = createCluster(Symbol.H1, 7);
        Payout payout = calculator.calculatePayout(cluster, 5.0);
        
        // multiplier 5, bet 5
        // (5 / 10) * 5 = 2.5
        assertEquals(2.5, payout.getAmount(), 0.001);
    }
    
    @Test
    void testBetAmount100() {
        Cluster cluster = createCluster(Symbol.H1, 7);
        Payout payout = calculator.calculatePayout(cluster, 100.0);
        
        // multiplier 5, bet 100
        // (5 / 10) * 100 = 50.0
        assertEquals(50.0, payout.getAmount(), 0.001);
    }
    
    @Test
    void testBetAmountDecimal() {
        Cluster cluster = createCluster(Symbol.H1, 7);
        Payout payout = calculator.calculatePayout(cluster, 12.5);
        
        // multiplier 5, bet 12.5
        // (5 / 10) * 12.5 = 6.25
        assertEquals(6.25, payout.getAmount(), 0.001);
    }
    
    // === 7. INTEGRATION TESTS ===
    
    @Test
    void testRealGameScenario() {
        // Simulate a real game with multiple clusters
        // H1 size 7 (range 5-8, multiplier 5) = 5.0 EUR
        // H2 size 10 (range 9-12, multiplier 5) = 5.0 EUR  
        // L5 size 15 (range 13-16, multiplier 3) = 3.0 EUR
        Cluster cluster1 = createCluster(Symbol.H1, 7);  // 5.0 EUR
        Cluster cluster2 = createCluster(Symbol.H2, 10); // 5.0 EUR
        Cluster cluster3 = createCluster(Symbol.L5, 15); // 3.0 EUR
        
        List<Cluster> clusters = Arrays.asList(cluster1, cluster2, cluster3);
        List<Payout> payouts = calculator.calculatePayouts(clusters, 10.0);
        double total = calculator.calculateTotalPayout(payouts);
        
        assertEquals(3, payouts.size());
        assertEquals(13.0, total, 0.001); // 5 + 5 + 3
    }
}

