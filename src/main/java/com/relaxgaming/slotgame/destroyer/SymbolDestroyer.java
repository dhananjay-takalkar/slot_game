package com.relaxgaming.slotgame.destroyer;

import com.relaxgaming.slotgame.model.Cluster;
import com.relaxgaming.slotgame.model.Grid;
import com.relaxgaming.slotgame.model.Position;
import com.relaxgaming.slotgame.model.Symbol;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Handles destruction of winning symbols and adjacent blocker symbols.
 * Coordinates the destruction process and tracks results.
 */
public class SymbolDestroyer {
    
    /**
     * Creates a new symbol destroyer.
     * 
     * @param gridSize the size of the grid (for compatibility, not used internally)
     */
    public SymbolDestroyer(int gridSize) {
        // Grid size is not stored as we use grid.getSize() in methods
    }
    
    /**
     * Destroys winning clusters and adjacent blockers, returning detailed results.
     * 
     * Process:
     * 1. Collect all cluster positions
     * 2. Find adjacent blockers
     * 3. Combine all positions
     * 4. Destroy all positions (set to EMPTY)
     * 5. Return destruction result
     * 
     * @param grid the game grid
     * @param winningClusters list of winning clusters
     * @return destruction result with details
     */
    public DestructionResult destroy(Grid grid, List<Cluster> winningClusters) {
        // 1. Collect all cluster positions
        Set<Position> clusterPositions = collectClusterPositions(winningClusters);
        
        // 2. Find adjacent blockers
        Set<Position> blockerPositions = BlockerDestroyer.findBlockersToDestroy(grid, clusterPositions);
        
        // 3. Combine all positions
        Set<Position> allPositions = new HashSet<>();
        allPositions.addAll(clusterPositions);
        allPositions.addAll(blockerPositions);
        
        // 4. Destroy all positions
        destroyPositions(grid, allPositions);
        
        // 5. Return result
        return new DestructionResult(clusterPositions, blockerPositions, allPositions);
    }
    
    /**
     * Determines all positions that should be destroyed.
     * Includes cluster positions and adjacent blockers.
     * 
     * @param grid the game grid
     * @param winningClusters list of winning clusters
     * @return set of all positions to destroy
     */
    public Set<Position> getPositionsToDestroy(Grid grid, List<Cluster> winningClusters) {
        Set<Position> clusterPositions = collectClusterPositions(winningClusters);
        Set<Position> blockerPositions = BlockerDestroyer.findBlockersToDestroy(grid, clusterPositions);
        
        Set<Position> allPositions = new HashSet<>();
        allPositions.addAll(clusterPositions);
        allPositions.addAll(blockerPositions);
        
        return allPositions;
    }
    
    /**
     * Destroys the specified positions by setting them to EMPTY.
     * 
     * @param grid the game grid
     * @param positions positions to destroy
     */
    public void destroyPositions(Grid grid, Set<Position> positions) {
        for (Position position : positions) {
            grid.setSymbol(position, Symbol.EMPTY);
        }
    }
    
    /**
     * Collects all positions from the winning clusters.
     * 
     * @param clusters list of winning clusters
     * @return set of all positions in the clusters
     */
    private Set<Position> collectClusterPositions(List<Cluster> clusters) {
        Set<Position> positions = new HashSet<>();
        
        for (Cluster cluster : clusters) {
            positions.addAll(cluster.getPositions());
        }
        
        return positions;
    }
}

