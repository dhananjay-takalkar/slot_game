package com.relaxgaming.slotgame.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * DTO for symbol destruction details.
 * Shows which positions were destroyed (cluster + adjacent blockers).
 */
public class DestructionDTO {
    @JsonProperty("clusterPositions")
    private List<PositionDTO> clusterPositions;
    
    @JsonProperty("blockerPositions")
    private List<PositionDTO> blockerPositions;
    
    @JsonProperty("allDestroyed")
    private List<PositionDTO> allDestroyed;
    
    /**
     * Default constructor for Jackson.
     */
    public DestructionDTO() {
    }
    
    /**
     * Creates a new destruction DTO.
     * 
     * @param clusterPositions positions of winning cluster symbols
     * @param blockerPositions positions of destroyed blockers
     * @param allDestroyed all destroyed positions combined
     */
    public DestructionDTO(List<PositionDTO> clusterPositions, 
                          List<PositionDTO> blockerPositions,
                          List<PositionDTO> allDestroyed) {
        this.clusterPositions = clusterPositions;
        this.blockerPositions = blockerPositions;
        this.allDestroyed = allDestroyed;
    }
    
    public List<PositionDTO> getClusterPositions() {
        return clusterPositions;
    }
    
    public void setClusterPositions(List<PositionDTO> clusterPositions) {
        this.clusterPositions = clusterPositions;
    }
    
    public List<PositionDTO> getBlockerPositions() {
        return blockerPositions;
    }
    
    public void setBlockerPositions(List<PositionDTO> blockerPositions) {
        this.blockerPositions = blockerPositions;
    }
    
    public List<PositionDTO> getAllDestroyed() {
        return allDestroyed;
    }
    
    public void setAllDestroyed(List<PositionDTO> allDestroyed) {
        this.allDestroyed = allDestroyed;
    }
}

