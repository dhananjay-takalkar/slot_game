package com.relaxgaming.slotgame.avalanche;

import com.relaxgaming.slotgame.generator.GridGenerator;
import com.relaxgaming.slotgame.model.Grid;
import com.relaxgaming.slotgame.model.Position;
import java.util.List;
import java.util.Set;

/**
 * Orchestrates the complete avalanche process:
 * 1. Apply gravity (symbols fall down)
 * 2. Refill empty top positions with new symbols
 * 
 * Returns complete result for frontend animation and next game iteration.
 */
public class AvalancheProcessor {
    private final GridGenerator gridGenerator;
    private final SymbolRefiller refiller;
    private final int gridSize;
    
    /**
     * Creates a new avalanche processor.
     * 
     * @param gridGenerator the grid generator for creating new symbols
     * @param gridSize the size of the grid
     */
    public AvalancheProcessor(GridGenerator gridGenerator, int gridSize) {
        this.gridGenerator = gridGenerator;
        this.refiller = new SymbolRefiller(gridGenerator);
        this.gridSize = gridSize;
    }
    
    /**
     * Processes a complete avalanche after symbols have been destroyed.
     * 
     * The grid should already have destroyed positions set to EMPTY.
     * 
     * Process:
     * 1. Apply gravity - symbols fall to fill empty spaces
     * 2. Fill empty top positions with new symbols
     * 3. Return complete result with moves, placements, and final grid
     * 
     * @param grid the grid with destroyed positions as EMPTY (modified in place)
     * @param destroyedPositions the positions that were destroyed (for reference)
     * @return avalanche result with complete information
     */
    public AvalancheResult processAvalanche(Grid grid, Set<Position> destroyedPositions) {
        // Step 1: Apply gravity (symbols fall down)
        List<SymbolMove> moves = GravityApplier.applyGravity(grid);
        
        // Step 2: Fill empty top positions with new symbols
        List<SymbolPlacement> placements = refiller.fillEmptyPositions(grid);
        
        // Step 3: Create deep copy of grid for result
        // (to preserve state even if original grid is modified later)
        Grid gridCopy = grid.deepCopy();
        
        // Step 4: Return complete result
        return new AvalancheResult(moves, placements, gridCopy);
    }
    
    /**
     * Gets the grid generator used by this processor.
     * 
     * @return the grid generator
     */
    public GridGenerator getGridGenerator() {
        return gridGenerator;
    }
    
    /**
     * Gets the grid size.
     * 
     * @return the grid size
     */
    public int getGridSize() {
        return gridSize;
    }
}

