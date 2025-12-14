package com.relaxgaming.slotgame.simulation;

/**
 * Interface for reporting simulation progress.
 */
public interface ProgressReporter {
    /**
     * Reports the current progress of the simulation.
     * 
     * @param completed number of rounds completed
     * @param total total number of rounds
     */
    void reportProgress(int completed, int total);
}

