package com.relaxgaming.slotgame.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * DTO for a winning cluster.
 * Contains symbol, size, and all positions in the cluster.
 */
public class ClusterDTO {
    @JsonProperty("symbol")
    private String symbol;
    
    @JsonProperty("size")
    private int size;
    
    @JsonProperty("positions")
    private List<PositionDTO> positions;
    
    /**
     * Default constructor for Jackson.
     */
    public ClusterDTO() {
    }
    
    /**
     * Creates a new cluster DTO.
     * 
     * @param symbol the symbol type
     * @param size the cluster size
     * @param positions list of positions in the cluster
     */
    public ClusterDTO(String symbol, int size, List<PositionDTO> positions) {
        this.symbol = symbol;
        this.size = size;
        this.positions = positions;
    }
    
    public String getSymbol() {
        return symbol;
    }
    
    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }
    
    public int getSize() {
        return size;
    }
    
    public void setSize(int size) {
        this.size = size;
    }
    
    public List<PositionDTO> getPositions() {
        return positions;
    }
    
    public void setPositions(List<PositionDTO> positions) {
        this.positions = positions;
    }
}

