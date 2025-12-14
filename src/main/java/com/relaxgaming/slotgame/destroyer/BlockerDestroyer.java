package com.relaxgaming.slotgame.destroyer;

import com.relaxgaming.slotgame.model.Grid;
import com.relaxgaming.slotgame.model.Position;
import com.relaxgaming.slotgame.model.Symbol;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Utility class for finding blocker symbols adjacent to winning positions.
 * Only horizontal and vertical adjacency is considered (no diagonal).
 */
public class BlockerDestroyer {
    
    /**
     * Private constructor to prevent instantiation.
     */
    private BlockerDestroyer() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    /**
     * Finds all blocker symbols adjacent to winning positions.
     * Only considers horizontal and vertical adjacency (not diagonal).
     * 
     * @param grid the game grid
     * @param winningPositions positions of winning symbols
     * @return set of blocker positions to destroy
     */
    public static Set<Position> findBlockersToDestroy(Grid grid, Set<Position> winningPositions) {
        Set<Position> blockersToDestroy = new HashSet<>();
        
        // For each winning position, check adjacent cells for blockers
        for (Position winningPos : winningPositions) {
            List<Position> adjacentPositions = winningPos.getAdjacentPositions(grid.getSize());
            
            for (Position adjacentPos : adjacentPositions) {
                Symbol symbol = grid.getSymbol(adjacentPos);
                
                // If adjacent position contains a blocker, mark it for destruction
                if (symbol == Symbol.BLOCKER) {
                    blockersToDestroy.add(adjacentPos);
                }
            }
        }
        
        return blockersToDestroy;
    }
    
    /**
     * Checks if a blocker position is adjacent to any winning position.
     * Only horizontal and vertical adjacency is considered.
     * 
     * @param blockerPos the blocker position to check
     * @param winningPositions set of winning positions
     * @param gridSize the grid size
     * @return true if blocker is adjacent to any winning position
     */
    public static boolean isAdjacentToWinningPosition(Position blockerPos, 
                                                      Set<Position> winningPositions,
                                                      int gridSize) {
        List<Position> adjacentPositions = blockerPos.getAdjacentPositions(gridSize);
        
        for (Position adjacentPos : adjacentPositions) {
            if (winningPositions.contains(adjacentPos)) {
                return true;
            }
        }
        
        return false;
    }
}

