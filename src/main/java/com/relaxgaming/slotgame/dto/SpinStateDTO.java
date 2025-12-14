package com.relaxgaming.slotgame.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * DTO for one spin/iteration state.
 * Contains complete information for frontend animation.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SpinStateDTO {
    @JsonProperty("spinNumber")
    private int spinNumber;
    
    @JsonProperty("gridBefore")
    private GridStateDTO gridBefore;
    
    @JsonProperty("clusters")
    private List<ClusterDTO> clusters;
    
    @JsonProperty("payouts")
    private List<PayoutDTO> payouts;
    
    @JsonProperty("spinWin")
    private double spinWin;
    
    @JsonProperty("destruction")
    private DestructionDTO destruction;
    
    @JsonProperty("avalanche")
    private AvalancheDTO avalanche;
    
    @JsonProperty("gridAfter")
    private GridStateDTO gridAfter;
    
    @JsonProperty("hasWin")
    private boolean hasWin;
    
    /**
     * Default constructor for Jackson.
     */
    public SpinStateDTO() {
    }
    
    public int getSpinNumber() {
        return spinNumber;
    }
    
    public void setSpinNumber(int spinNumber) {
        this.spinNumber = spinNumber;
    }
    
    public GridStateDTO getGridBefore() {
        return gridBefore;
    }
    
    public void setGridBefore(GridStateDTO gridBefore) {
        this.gridBefore = gridBefore;
    }
    
    public List<ClusterDTO> getClusters() {
        return clusters;
    }
    
    public void setClusters(List<ClusterDTO> clusters) {
        this.clusters = clusters;
    }
    
    public List<PayoutDTO> getPayouts() {
        return payouts;
    }
    
    public void setPayouts(List<PayoutDTO> payouts) {
        this.payouts = payouts;
    }
    
    public double getSpinWin() {
        return spinWin;
    }
    
    public void setSpinWin(double spinWin) {
        this.spinWin = spinWin;
    }
    
    public DestructionDTO getDestruction() {
        return destruction;
    }
    
    public void setDestruction(DestructionDTO destruction) {
        this.destruction = destruction;
    }
    
    public AvalancheDTO getAvalanche() {
        return avalanche;
    }
    
    public void setAvalanche(AvalancheDTO avalanche) {
        this.avalanche = avalanche;
    }
    
    public GridStateDTO getGridAfter() {
        return gridAfter;
    }
    
    public void setGridAfter(GridStateDTO gridAfter) {
        this.gridAfter = gridAfter;
    }
    
    public boolean isHasWin() {
        return hasWin;
    }
    
    public void setHasWin(boolean hasWin) {
        this.hasWin = hasWin;
    }
}

