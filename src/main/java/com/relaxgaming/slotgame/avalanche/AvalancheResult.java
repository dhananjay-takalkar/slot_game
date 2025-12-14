package com.relaxgaming.slotgame.avalanche;

import com.relaxgaming.slotgame.model.Grid;
import java.util.Collections;
import java.util.List;

/**
 * Immutable result object containing complete avalanche information.
 * Includes all symbol movements, new placements, and final grid state.
 */
public class AvalancheResult {
    private final List<SymbolMove> moves;
    private final List<SymbolPlacement> placements;
    private final Grid gridAfterAvalanche;
    
    /**
     * Creates a new avalanche result.
     * 
     * @param moves list of symbol movements during gravity
     * @param placements list of new symbols placed during refill
     * @param gridAfterAvalanche the final grid state after avalanche
     */
    public AvalancheResult(List<SymbolMove> moves, 
                          List<SymbolPlacement> placements, 
                          Grid gridAfterAvalanche) {
        this.moves = Collections.unmodifiableList(moves);
        this.placements = Collections.unmodifiableList(placements);
        this.gridAfterAvalanche = gridAfterAvalanche;
    }
    
    /**
     * Gets the list of symbol movements during gravity.
     * 
     * @return unmodifiable list of moves
     */
    public List<SymbolMove> getMoves() {
        return moves;
    }
    
    /**
     * Gets the list of new symbols placed during refill.
     * 
     * @return unmodifiable list of placements
     */
    public List<SymbolPlacement> getPlacements() {
        return placements;
    }
    
    /**
     * Gets the final grid state after avalanche.
     * 
     * @return the grid after avalanche
     */
    public Grid getGridAfterAvalanche() {
        return gridAfterAvalanche;
    }
    
    /**
     * Gets the total number of moves.
     * 
     * @return move count
     */
    public int getMoveCount() {
        return moves.size();
    }
    
    /**
     * Gets the total number of placements.
     * 
     * @return placement count
     */
    public int getPlacementCount() {
        return placements.size();
    }
    
    @Override
    public String toString() {
        return "AvalancheResult{" +
                "moves=" + moves.size() +
                ", placements=" + placements.size() +
                '}';
    }
}

