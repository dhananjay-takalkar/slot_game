package com.relaxgaming.slotgame.simulation;

/**
 * Result of a simulation run.
 */
public class SimulationResult {
    private final int totalRounds;
    private final double totalBets;
    private final double totalWinsBeforeGamble;
    private final double totalWinsAfterGamble;
    private final double rtpBeforeGamble;
    private final double rtpAfterGamble;
    private final SimulationStatistics statistics;
    private final long executionTimeMs;
    
    /**
     * Creates a new simulation result.
     */
    public SimulationResult(int totalRounds,
                           double totalBets,
                           double totalWinsBeforeGamble,
                           double totalWinsAfterGamble,
                           double rtpBeforeGamble,
                           double rtpAfterGamble,
                           SimulationStatistics statistics,
                           long executionTimeMs) {
        this.totalRounds = totalRounds;
        this.totalBets = totalBets;
        this.totalWinsBeforeGamble = totalWinsBeforeGamble;
        this.totalWinsAfterGamble = totalWinsAfterGamble;
        this.rtpBeforeGamble = rtpBeforeGamble;
        this.rtpAfterGamble = rtpAfterGamble;
        this.statistics = statistics;
        this.executionTimeMs = executionTimeMs;
    }
    
    public int getTotalRounds() {
        return totalRounds;
    }
    
    public double getTotalBets() {
        return totalBets;
    }
    
    public double getTotalWinsBeforeGamble() {
        return totalWinsBeforeGamble;
    }
    
    public double getTotalWinsAfterGamble() {
        return totalWinsAfterGamble;
    }
    
    public double getRtpBeforeGamble() {
        return rtpBeforeGamble;
    }
    
    public double getRtpAfterGamble() {
        return rtpAfterGamble;
    }
    
    public SimulationStatistics getStatistics() {
        return statistics;
    }
    
    public long getExecutionTimeMs() {
        return executionTimeMs;
    }
    
    @Override
    public String toString() {
        return String.format(
            "SimulationResult{rounds=%d, totalBets=%.2f, rtpBefore=%.2f%%, rtpAfter=%.2f%%, time=%dms}",
            totalRounds, totalBets, rtpBeforeGamble, rtpAfterGamble, executionTimeMs
        );
    }
}

