package com.relaxgaming.slotgame.detector;

import com.relaxgaming.slotgame.model.Cluster;
import com.relaxgaming.slotgame.model.Grid;
import com.relaxgaming.slotgame.model.Position;
import com.relaxgaming.slotgame.model.Symbol;
import java.util.*;

// Cluster detection using flood-fill
public class ClusterDetector {
    private final int gridSize;
    private final int minClusterSize;
    
    public ClusterDetector(int gridSize, int minClusterSize) {
        this.gridSize = gridSize;
        this.minClusterSize = minClusterSize;
    }
    
    // Finds all winning clusters in the grid
    public List<Cluster> detectClusters(Grid grid) {
        List<Cluster> clusters = new ArrayList<>();
        Set<Position> globalVisited = new HashSet<>();
        
        // Visit each position in the grid
        for (int row = 0; row < gridSize; row++) {
            for (int col = 0; col < gridSize; col++) {
                Position pos = new Position(row, col);
                
                // Skip if already visited
                if (globalVisited.contains(pos)) {
                    continue;
                }
                
                Symbol symbol = grid.getSymbol(pos);
                
                // Only start clusters from paying symbols (not WR or BLOCKER)
                if (!WildSymbolHandler.canFormCluster(symbol)) {
                    globalVisited.add(pos);
                    continue;
                }
                
                // Perform flood-fill to find cluster
                Set<Position> clusterPositions = floodFill(grid, pos, symbol, globalVisited);
                
                // Check if cluster is large enough to win
                if (clusterPositions.size() >= minClusterSize) {
                    clusters.add(new Cluster(symbol, clusterPositions));
                }
            }
        }
        
        return clusters;
    }
    
    /**
     * Performs BFS flood-fill to find all connected symbols.
     * Includes wild symbols as part of the cluster.
     * 
     * @param grid the grid
     * @param start the starting position
     * @param targetSymbol the target symbol for the cluster
     * @param globalVisited set of already visited positions (updated by this method)
     * @return set of all positions in the cluster
     */
    private Set<Position> floodFill(Grid grid, Position start, Symbol targetSymbol, Set<Position> globalVisited) {
        Set<Position> cluster = new HashSet<>();
        Queue<Position> queue = new LinkedList<>();
        Set<Position> localVisited = new HashSet<>();
        
        queue.add(start);
        localVisited.add(start);
        
        while (!queue.isEmpty()) {
            Position current = queue.poll();
            Symbol currentSymbol = grid.getSymbol(current);
            
            // Check if current position matches target (or is wild)
            if (WildSymbolHandler.matches(currentSymbol, targetSymbol)) {
                cluster.add(current);
                globalVisited.add(current);
                
                // Check all adjacent positions (horizontal and vertical only)
                List<Position> neighbors = current.getAdjacentPositions(gridSize);
                
                for (Position neighbor : neighbors) {
                    // Skip if already visited locally
                    if (localVisited.contains(neighbor)) {
                        continue;
                    }
                    
                    Symbol neighborSymbol = grid.getSymbol(neighbor);
                    
                    // Add to queue if it matches (same symbol or wild)
                    if (WildSymbolHandler.matches(neighborSymbol, targetSymbol)) {
                        queue.add(neighbor);
                        localVisited.add(neighbor);
                    }
                }
            }
        }
        
        return cluster;
    }
}

