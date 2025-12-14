package com.relaxgaming.slotgame.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents the game grid containing cells with symbols.
 * The grid is represented as a 2D array where cells[row][column].
 */
public class Grid {
    private final Cell[][] cells;  // [row][column]
    private final int size;
    
    /**
     * Creates a new grid of the given size, initialized with EMPTY cells.
     * 
     * @param size the size of the grid (e.g., 8 for 8x8)
     */
    public Grid(int size) {
        this.size = size;
        this.cells = new Cell[size][size];
        
        // Initialize all cells as EMPTY
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                cells[row][col] = new Cell(Symbol.EMPTY);
            }
        }
    }
    
    /**
     * Gets the grid size.
     * 
     * @return the grid size
     */
    public int getSize() {
        return size;
    }
    
    /**
     * Gets the symbol at the given position.
     * 
     * @param pos the position
     * @return the symbol at that position
     * @throws IndexOutOfBoundsException if position is out of bounds
     */
    public Symbol getSymbol(Position pos) {
        validatePosition(pos);
        return cells[pos.getRow()][pos.getColumn()].getSymbol();
    }
    
    /**
     * Sets the symbol at the given position.
     * 
     * @param pos the position
     * @param symbol the symbol to set
     * @throws IndexOutOfBoundsException if position is out of bounds
     */
    public void setSymbol(Position pos, Symbol symbol) {
        validatePosition(pos);
        cells[pos.getRow()][pos.getColumn()].setSymbol(symbol);
    }
    
    /**
     * Gets the cell at the given position.
     * 
     * @param pos the position
     * @return the cell at that position
     * @throws IndexOutOfBoundsException if position is out of bounds
     */
    public Cell getCell(Position pos) {
        validatePosition(pos);
        return cells[pos.getRow()][pos.getColumn()];
    }
    
    /**
     * Creates a deep copy of this grid.
     * The returned grid is completely independent of this one.
     * 
     * @return a new Grid with the same symbols
     */
    public Grid deepCopy() {
        Grid copy = new Grid(size);
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                Position pos = new Position(row, col);
                copy.setSymbol(pos, this.getSymbol(pos));
                copy.getCell(pos).setMarkedForDestruction(
                    this.getCell(pos).isMarkedForDestruction()
                );
            }
        }
        return copy;
    }
    
    /**
     * Gets all positions in the grid.
     * 
     * @return list of all positions
     */
    public List<Position> getAllPositions() {
        List<Position> positions = new ArrayList<>();
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                positions.add(new Position(row, col));
            }
        }
        return positions;
    }
    
    /**
     * Validates that a position is within grid bounds.
     * 
     * @param pos the position to validate
     * @throws IndexOutOfBoundsException if position is out of bounds
     */
    private void validatePosition(Position pos) {
        if (!pos.isValid(size)) {
            throw new IndexOutOfBoundsException(
                "Position " + pos + " is out of bounds for grid size " + size
            );
        }
    }
    
    /**
     * Returns a string representation of the grid for debugging.
     * 
     * @return string representation of the grid
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Grid ").append(size).append("x").append(size).append(":\n");
        
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                Symbol symbol = cells[row][col].getSymbol();
                sb.append(String.format("%-8s", symbol.toString()));
            }
            sb.append("\n");
        }
        
        return sb.toString();
    }
}

