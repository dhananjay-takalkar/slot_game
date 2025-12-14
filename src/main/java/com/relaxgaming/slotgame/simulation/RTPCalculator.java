package com.relaxgaming.slotgame.simulation;

/**
 * Utility class for RTP (Return to Player) calculations.
 */
public final class RTPCalculator {
    
    private RTPCalculator() {
        throw new UnsupportedOperationException("Utility class");
    }
    
    /**
     * Calculates RTP percentage.
     * RTP = (Total Wins / Total Bets) * 100%
     * 
     * @param totalBets the total amount bet
     * @param totalWins the total amount won
     * @return the RTP as a percentage
     */
    public static double calculateRTP(double totalBets, double totalWins) {
        if (totalBets == 0) {
            return 0.0;
        }
        return (totalWins / totalBets) * 100.0;
    }
    
    /**
     * Calculates the house edge percentage.
     * House Edge = 100% - RTP
     * 
     * @param rtp the RTP percentage
     * @return the house edge percentage
     */
    public static double calculateHouseEdge(double rtp) {
        return 100.0 - rtp;
    }
}

