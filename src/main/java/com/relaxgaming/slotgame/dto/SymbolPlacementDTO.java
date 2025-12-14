package com.relaxgaming.slotgame.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * DTO for a new symbol placed during refill.
 */
public class SymbolPlacementDTO {
    @JsonProperty("position")
    private PositionDTO position;
    
    @JsonProperty("symbol")
    private String symbol;
    
    /**
     * Default constructor for Jackson.
     */
    public SymbolPlacementDTO() {
    }
    
    /**
     * Creates a new symbol placement DTO.
     * 
     * @param position the position where symbol is placed
     * @param symbol the symbol being placed
     */
    public SymbolPlacementDTO(PositionDTO position, String symbol) {
        this.position = position;
        this.symbol = symbol;
    }
    
    public PositionDTO getPosition() {
        return position;
    }
    
    public void setPosition(PositionDTO position) {
        this.position = position;
    }
    
    public String getSymbol() {
        return symbol;
    }
    
    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }
}

