package com.relaxgaming.slotgame.simulation;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for RTPCalculator.
 */
class RTPCalculatorTest {
    
    @Test
    void testCalculateRTP() {
        double rtp = RTPCalculator.calculateRTP(1000.0, 950.0);
        assertEquals(95.0, rtp, 0.01);
    }
    
    @Test
    void testCalculateRTPPerfect() {
        double rtp = RTPCalculator.calculateRTP(1000.0, 1000.0);
        assertEquals(100.0, rtp, 0.01);
    }
    
    @Test
    void testCalculateRTPZeroBets() {
        double rtp = RTPCalculator.calculateRTP(0.0, 0.0);
        assertEquals(0.0, rtp);
    }
    
    @Test
    void testCalculateRTPZeroWins() {
        double rtp = RTPCalculator.calculateRTP(1000.0, 0.0);
        assertEquals(0.0, rtp);
    }
    
    @Test
    void testCalculateHouseEdge() {
        double houseEdge = RTPCalculator.calculateHouseEdge(95.0);
        assertEquals(5.0, houseEdge, 0.01);
    }
    
    @Test
    void testCalculateHouseEdgeZero() {
        double houseEdge = RTPCalculator.calculateHouseEdge(100.0);
        assertEquals(0.0, houseEdge, 0.01);
    }
}

