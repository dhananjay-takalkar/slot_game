package com.relaxgaming.slotgame.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * DTO for a grid position.
 * Serializable for JSON responses to frontend.
 */
public class PositionDTO {
    @JsonProperty("row")
    private int row;
    
    @JsonProperty("column")
    private int column;
    
    /**
     * Default constructor for Jackson deserialization.
     */
    public PositionDTO() {
    }
    
    /**
     * Creates a new position DTO.
     * 
     * @param row the row index
     * @param column the column index
     */
    public PositionDTO(int row, int column) {
        this.row = row;
        this.column = column;
    }
    
    public int getRow() {
        return row;
    }
    
    public void setRow(int row) {
        this.row = row;
    }
    
    public int getColumn() {
        return column;
    }
    
    public void setColumn(int column) {
        this.column = column;
    }
    
    @Override
    public String toString() {
        return "PositionDTO{row=" + row + ", column=" + column + '}';
    }
}

