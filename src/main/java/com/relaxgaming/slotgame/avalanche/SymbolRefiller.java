package com.relaxgaming.slotgame.avalanche;

import com.relaxgaming.slotgame.generator.GridGenerator;
import com.relaxgaming.slotgame.model.Grid;
import com.relaxgaming.slotgame.model.Position;
import com.relaxgaming.slotgame.model.Symbol;
import java.util.ArrayList;
import java.util.List;

/**
 * Fills empty positions in the grid with new symbols.
 * Uses avalanche weights from the grid generator.
 */
public class SymbolRefiller {
    private final GridGenerator gridGenerator;
    
    /**
     * Creates a new symbol refiller.
     * 
     * @param gridGenerator the grid generator for creating new symbols
     */
    public SymbolRefiller(GridGenerator gridGenerator) {
        this.gridGenerator = gridGenerator;
    }
    
    /**
     * Fills all empty positions at the top of columns with new symbols.
     * After gravity, empty positions should only exist at the top of columns.
     * 
     * Algorithm:
     * For each column:
     *   Start from top (row 0)
     *   While position is EMPTY:
     *     Generate new symbol using avalanche weights
     *     Place symbol at position
     *     Record placement
     *     Move to next row
     *   Stop when hitting non-EMPTY symbol
     * 
     * @param grid the grid to fill (modified in place)
     * @return list of symbol placements (for frontend)
     */
    public List<SymbolPlacement> fillEmptyPositions(Grid grid) {
        List<SymbolPlacement> placements = new ArrayList<>();
        int gridSize = grid.getSize();
        
        // Process each column
        for (int col = 0; col < gridSize; col++) {
            // Fill from top until we hit a non-EMPTY symbol
            for (int row = 0; row < gridSize; row++) {
                Position pos = new Position(row, col);
                Symbol currentSymbol = grid.getSymbol(pos);
                
                // If position is EMPTY, fill it
                if (currentSymbol == Symbol.EMPTY) {
                    Symbol newSymbol = gridGenerator.generateAvalancheSymbol();
                    grid.setSymbol(pos, newSymbol);
                    placements.add(new SymbolPlacement(pos, newSymbol));
                } else {
                    // Stop when we hit a non-EMPTY symbol (rest of column is filled)
                    break;
                }
            }
        }
        
        return placements;
    }
}

