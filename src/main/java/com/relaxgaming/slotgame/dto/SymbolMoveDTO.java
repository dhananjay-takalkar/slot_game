package com.relaxgaming.slotgame.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * DTO for a symbol moving during gravity.
 */
public class SymbolMoveDTO {
    @JsonProperty("from")
    private PositionDTO from;
    
    @JsonProperty("to")
    private PositionDTO to;
    
    @JsonProperty("symbol")
    private String symbol;
    
    /**
     * Default constructor for Jackson.
     */
    public SymbolMoveDTO() {
    }
    
    /**
     * Creates a new symbol move DTO.
     * 
     * @param from the starting position
     * @param to the destination position
     * @param symbol the symbol being moved
     */
    public SymbolMoveDTO(PositionDTO from, PositionDTO to, String symbol) {
        this.from = from;
        this.to = to;
        this.symbol = symbol;
    }
    
    public PositionDTO getFrom() {
        return from;
    }
    
    public void setFrom(PositionDTO from) {
        this.from = from;
    }
    
    public PositionDTO getTo() {
        return to;
    }
    
    public void setTo(PositionDTO to) {
        this.to = to;
    }
    
    public String getSymbol() {
        return symbol;
    }
    
    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }
}

