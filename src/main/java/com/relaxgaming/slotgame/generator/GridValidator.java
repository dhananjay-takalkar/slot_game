package com.relaxgaming.slotgame.generator;

import com.relaxgaming.slotgame.model.Grid;
import com.relaxgaming.slotgame.model.Position;
import com.relaxgaming.slotgame.model.Symbol;
import java.util.EnumMap;
import java.util.Map;

/**
 * Utility class for validating and analyzing grids.
 * Useful for testing and debugging.
 */
public class GridValidator {
    
    /**
     * Private constructor to prevent instantiation.
     */
    private GridValidator() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    /**
     * Checks if a grid is valid.
     * A valid grid is:
     * - Properly sized
     * - Fully populated (no EMPTY cells)
     * 
     * @param grid the grid to validate
     * @return true if the grid is valid, false otherwise
     */
    public static boolean isValidGrid(Grid grid) {
        if (grid == null) {
            return false;
        }
        
        int size = grid.getSize();
        
        // Check all positions
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                Position pos = new Position(row, col);
                Symbol symbol = grid.getSymbol(pos);
                
                // Grid should not have EMPTY cells in a valid initial grid
                if (symbol == Symbol.EMPTY) {
                    return false;
                }
            }
        }
        
        return true;
    }
    
    /**
     * Gets the distribution of symbols in a grid.
     * Counts how many times each symbol appears.
     * 
     * @param grid the grid to analyze
     * @return a map of symbols to their counts
     */
    public static Map<Symbol, Integer> getSymbolDistribution(Grid grid) {
        Map<Symbol, Integer> distribution = new EnumMap<>(Symbol.class);
        
        int size = grid.getSize();
        
        // Count each symbol
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                Position pos = new Position(row, col);
                Symbol symbol = grid.getSymbol(pos);
                
                distribution.put(symbol, distribution.getOrDefault(symbol, 0) + 1);
            }
        }
        
        return distribution;
    }
}

