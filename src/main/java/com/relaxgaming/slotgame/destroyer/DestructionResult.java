package com.relaxgaming.slotgame.destroyer;

import com.relaxgaming.slotgame.model.Position;
import java.util.Collections;
import java.util.Set;

/**
 * Immutable result object containing information about destroyed symbols.
 * Tracks both cluster positions and blocker positions separately.
 */
public class DestructionResult {
    private final Set<Position> clusterPositions;
    private final Set<Position> blockerPositions;
    private final Set<Position> allDestroyedPositions;
    
    /**
     * Creates a new destruction result.
     * 
     * @param clusterPositions positions from winning clusters
     * @param blockerPositions blocker positions that were destroyed
     * @param allDestroyedPositions union of cluster and blocker positions
     */
    public DestructionResult(Set<Position> clusterPositions, 
                            Set<Position> blockerPositions, 
                            Set<Position> allDestroyedPositions) {
        this.clusterPositions = Collections.unmodifiableSet(clusterPositions);
        this.blockerPositions = Collections.unmodifiableSet(blockerPositions);
        this.allDestroyedPositions = Collections.unmodifiableSet(allDestroyedPositions);
    }
    
    /**
     * Gets the positions from winning clusters.
     * 
     * @return unmodifiable set of cluster positions
     */
    public Set<Position> getClusterPositions() {
        return clusterPositions;
    }
    
    /**
     * Gets the blocker positions that were destroyed.
     * 
     * @return unmodifiable set of blocker positions
     */
    public Set<Position> getBlockerPositions() {
        return blockerPositions;
    }
    
    /**
     * Gets all destroyed positions (clusters + blockers).
     * 
     * @return unmodifiable set of all destroyed positions
     */
    public Set<Position> getAllDestroyedPositions() {
        return allDestroyedPositions;
    }
    
    /**
     * Gets the total number of destroyed positions.
     * 
     * @return total count
     */
    public int getTotalDestroyedCount() {
        return allDestroyedPositions.size();
    }
    
    /**
     * Gets the number of cluster positions destroyed.
     * 
     * @return cluster position count
     */
    public int getClusterPositionCount() {
        return clusterPositions.size();
    }
    
    /**
     * Gets the number of blocker positions destroyed.
     * 
     * @return blocker position count
     */
    public int getBlockerPositionCount() {
        return blockerPositions.size();
    }
    
    @Override
    public String toString() {
        return "DestructionResult{" +
                "clusterPositions=" + clusterPositions.size() +
                ", blockerPositions=" + blockerPositions.size() +
                ", totalDestroyed=" + allDestroyedPositions.size() +
                '}';
    }
}

