package com.relaxgaming.slotgame.model;

/**
 * Represents a single cell in the game grid.
 * Cells are mutable - their symbol can change during avalanche mechanics.
 */
public class Cell {
    private Symbol symbol;
    private boolean markedForDestruction;
    
    /**
     * Creates a new cell with the given symbol.
     * 
     * @param symbol the symbol in this cell
     */
    public Cell(Symbol symbol) {
        this.symbol = symbol;
        this.markedForDestruction = false;
    }
    
    /**
     * Gets the symbol in this cell.
     * 
     * @return the symbol
     */
    public Symbol getSymbol() {
        return symbol;
    }
    
    /**
     * Sets the symbol in this cell.
     * 
     * @param symbol the new symbol
     */
    public void setSymbol(Symbol symbol) {
        this.symbol = symbol;
    }
    
    /**
     * Checks if this cell is marked for destruction.
     * 
     * @return true if marked for destruction, false otherwise
     */
    public boolean isMarkedForDestruction() {
        return markedForDestruction;
    }
    
    /**
     * Marks this cell for destruction.
     * 
     * @param markedForDestruction true to mark, false to unmark
     */
    public void setMarkedForDestruction(boolean markedForDestruction) {
        this.markedForDestruction = markedForDestruction;
    }
    
    /**
     * Destroys this cell by setting it to EMPTY and resetting the destruction flag.
     */
    public void destroy() {
        this.symbol = Symbol.EMPTY;
        this.markedForDestruction = false;
    }
    
    /**
     * Checks if this cell is empty.
     * 
     * @return true if the symbol is EMPTY, false otherwise
     */
    public boolean isEmpty() {
        return symbol == Symbol.EMPTY;
    }
    
    @Override
    public String toString() {
        return symbol.toString() + (markedForDestruction ? "*" : "");
    }
}

