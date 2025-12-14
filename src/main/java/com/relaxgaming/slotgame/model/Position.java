package com.relaxgaming.slotgame.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents a position in the game grid.
 * Positions are 0-indexed with (0,0) being top-left corner.
 * 
 * This class is immutable.
 */
public final class Position {
    private final int row;
    private final int column;
    
    /**
     * Creates a new position.
     * 
     * @param row the row index (0-based)
     * @param column the column index (0-based)
     */
    public Position(int row, int column) {
        this.row = row;
        this.column = column;
    }
    
    /**
     * Gets the row index.
     * 
     * @return the row index
     */
    public int getRow() {
        return row;
    }
    
    /**
     * Gets the column index.
     * 
     * @return the column index
     */
    public int getColumn() {
        return column;
    }
    
    /**
     * Gets all adjacent positions (up, down, left, right).
     * Does NOT include diagonal positions.
     * Only returns positions that are within grid bounds.
     * 
     * @param gridSize the size of the grid (e.g., 8 for 8x8)
     * @return list of valid adjacent positions
     */
    public List<Position> getAdjacentPositions(int gridSize) {
        List<Position> adjacent = new ArrayList<>();
        
        // Up
        if (row > 0) {
            adjacent.add(new Position(row - 1, column));
        }
        
        // Down
        if (row < gridSize - 1) {
            adjacent.add(new Position(row + 1, column));
        }
        
        // Left
        if (column > 0) {
            adjacent.add(new Position(row, column - 1));
        }
        
        // Right
        if (column < gridSize - 1) {
            adjacent.add(new Position(row, column + 1));
        }
        
        return adjacent;
    }
    
    /**
     * Checks if this position is valid within the given grid size.
     * 
     * @param gridSize the size of the grid
     * @return true if position is within bounds, false otherwise
     */
    public boolean isValid(int gridSize) {
        return row >= 0 && row < gridSize && column >= 0 && column < gridSize;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Position position = (Position) o;
        return row == position.row && column == position.column;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(row, column);
    }
    
    @Override
    public String toString() {
        return "(" + row + "," + column + ")";
    }
}

