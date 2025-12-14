package com.relaxgaming.slotgame.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * DTO for grid state.
 * Represents the grid as a 2D array of symbol strings.
 */
public class GridStateDTO {
    @JsonProperty("size")
    private int size;
    
    @JsonProperty("symbols")
    private String[][] symbols;  // 2D array: symbols[row][column]
    
    /**
     * Default constructor for Jackson.
     */
    public GridStateDTO() {
    }
    
    /**
     * Creates a new grid state DTO.
     * 
     * @param size the grid size (8x8)
     * @param symbols 2D array of symbol names
     */
    public GridStateDTO(int size, String[][] symbols) {
        this.size = size;
        this.symbols = symbols;
    }
    
    public int getSize() {
        return size;
    }
    
    public void setSize(int size) {
        this.size = size;
    }
    
    public String[][] getSymbols() {
        return symbols;
    }
    
    public void setSymbols(String[][] symbols) {
        this.symbols = symbols;
    }
}

