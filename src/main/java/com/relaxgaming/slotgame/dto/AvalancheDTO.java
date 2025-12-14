package com.relaxgaming.slotgame.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * DTO for avalanche details.
 * Shows symbol movements (gravity) and placements (refill).
 */
public class AvalancheDTO {
    @JsonProperty("moves")
    private List<SymbolMoveDTO> moves;
    
    @JsonProperty("placements")
    private List<SymbolPlacementDTO> placements;
    
    /**
     * Default constructor for Jackson.
     */
    public AvalancheDTO() {
    }
    
    /**
     * Creates a new avalanche DTO.
     * 
     * @param moves list of symbol movements during gravity
     * @param placements list of new symbols placed during refill
     */
    public AvalancheDTO(List<SymbolMoveDTO> moves, List<SymbolPlacementDTO> placements) {
        this.moves = moves;
        this.placements = placements;
    }
    
    public List<SymbolMoveDTO> getMoves() {
        return moves;
    }
    
    public void setMoves(List<SymbolMoveDTO> moves) {
        this.moves = moves;
    }
    
    public List<SymbolPlacementDTO> getPlacements() {
        return placements;
    }
    
    public void setPlacements(List<SymbolPlacementDTO> placements) {
        this.placements = placements;
    }
}

