package com.relaxgaming.slotgame.generator;

import com.relaxgaming.slotgame.model.Grid;
import com.relaxgaming.slotgame.model.Position;
import com.relaxgaming.slotgame.model.Symbol;

/**
 * Generates grids filled with symbols using weighted random selection.
 * Fills grids column by column, top to bottom as per game specifications.
 */
public class GridGenerator {
    private final SymbolGenerator symbolGenerator;
    private final int gridSize;
    
    /**
     * Creates a new grid generator.
     * 
     * @param symbolGenerator the symbol generator to use
     * @param gridSize the size of the grid (e.g., 8 for 8x8)
     */
    public GridGenerator(SymbolGenerator symbolGenerator, int gridSize) {
        this.symbolGenerator = symbolGenerator;
        this.gridSize = gridSize;
    }
    
    /**
     * Generates a complete initial grid.
     * Fills the grid column by column, top to bottom.
     * 
     * Generation order:
     * Column 0: [0,0] -> [1,0] -> [2,0] -> ... -> [7,0]
     * Column 1: [0,1] -> [1,1] -> [2,1] -> ... -> [7,1]
     * ...
     * Column 7: [0,7] -> [1,7] -> [2,7] -> ... -> [7,7]
     * 
     * @return a fully populated grid
     */
    public Grid generateInitialGrid() {
        Grid grid = new Grid(gridSize);
        
        // Fill column by column, top to bottom
        for (int col = 0; col < gridSize; col++) {
            for (int row = 0; row < gridSize; row++) {
                Position pos = new Position(row, col);
                Symbol symbol = symbolGenerator.generateSymbol(false); // Use initial weights
                grid.setSymbol(pos, symbol);
            }
        }
        
        return grid;
    }
    
    /**
     * Generates a single symbol for avalanche refill.
     * Used to fill empty positions at the top of columns during avalanche.
     * 
     * @return a randomly generated symbol using avalanche weights
     */
    public Symbol generateAvalancheSymbol() {
        return symbolGenerator.generateSymbol(true); // Use avalanche weights
    }
}

