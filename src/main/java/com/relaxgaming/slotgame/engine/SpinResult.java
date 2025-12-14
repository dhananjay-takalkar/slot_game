package com.relaxgaming.slotgame.engine;

import com.relaxgaming.slotgame.avalanche.AvalancheResult;
import com.relaxgaming.slotgame.destroyer.DestructionResult;
import com.relaxgaming.slotgame.model.Cluster;
import com.relaxgaming.slotgame.model.Grid;
import com.relaxgaming.slotgame.model.Payout;
import java.util.Collections;
import java.util.List;

/**
 * Immutable result object representing one spin iteration.
 * Can be the initial spin or an avalanche spin.
 */
public class SpinResult {
    private final Grid grid;
    private final List<Cluster> clusters;
    private final List<Payout> payouts;
    private final double totalPayout;
    private final DestructionResult destruction;
    private final AvalancheResult avalanche;
    private final boolean hasWin;
    
    /**
     * Creates a new spin result.
     * 
     * @param grid the grid state for this spin
     * @param clusters the winning clusters detected
     * @param payouts the payouts for this spin
     * @param totalPayout the total payout for this spin
     * @param destruction the destruction result (null if no win)
     * @param avalanche the avalanche result (null if no win)
     * @param hasWin true if this spin has winning clusters
     */
    public SpinResult(Grid grid, 
                     List<Cluster> clusters, 
                     List<Payout> payouts, 
                     double totalPayout,
                     DestructionResult destruction,
                     AvalancheResult avalanche,
                     boolean hasWin) {
        this.grid = grid;
        this.clusters = Collections.unmodifiableList(clusters);
        this.payouts = Collections.unmodifiableList(payouts);
        this.totalPayout = totalPayout;
        this.destruction = destruction;
        this.avalanche = avalanche;
        this.hasWin = hasWin;
    }
    
    /**
     * Gets the grid state for this spin.
     * 
     * @return the grid
     */
    public Grid getGrid() {
        return grid;
    }
    
    /**
     * Gets the winning clusters detected.
     * 
     * @return unmodifiable list of clusters
     */
    public List<Cluster> getClusters() {
        return clusters;
    }
    
    /**
     * Gets the payouts for this spin.
     * 
     * @return unmodifiable list of payouts
     */
    public List<Payout> getPayouts() {
        return payouts;
    }
    
    /**
     * Gets the total payout for this spin.
     * 
     * @return the total payout amount
     */
    public double getTotalPayout() {
        return totalPayout;
    }
    
    /**
     * Gets the destruction result.
     * 
     * @return the destruction result, or null if no win
     */
    public DestructionResult getDestruction() {
        return destruction;
    }
    
    /**
     * Gets the avalanche result.
     * 
     * @return the avalanche result, or null if no win
     */
    public AvalancheResult getAvalanche() {
        return avalanche;
    }
    
    /**
     * Checks if this spin has a win.
     * 
     * @return true if there are winning clusters
     */
    public boolean hasWin() {
        return hasWin;
    }
    
    /**
     * Gets the number of clusters in this spin.
     * 
     * @return cluster count
     */
    public int getClusterCount() {
        return clusters.size();
    }
    
    @Override
    public String toString() {
        return "SpinResult{" +
                "hasWin=" + hasWin +
                ", clusters=" + clusters.size() +
                ", totalPayout=" + totalPayout +
                '}';
    }
}

